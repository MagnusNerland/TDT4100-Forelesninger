package forelesning.uke12.Optional.person;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Formålet med denne klassen er å beskrive hva og hvorfor Optional
 * er en lur løsning på et teit problem - metoder som KANSKJE
 * returnerer en null-verdi.
 * 
 * En person kan ha ett eller flere barn, som legges til i en intern
 * liste. Så har den noen metoder for å filtrere barn basert på et
 * predikat.
 */
public class Person {

	List<Person> children = new ArrayList<>();
	
	@Override
	public String toString() {
		return String.format("%s (%d)",name, age);
	}

	String name;
	int age;
	

	int getChildCount() { return children.size();}

	Person getChild(int i) {return children.get(i);}

	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	public void addChild(Person child) {
		children.add(child);
	}	
	

	// Hvilke barn tilfredsstiller filteret, med for-løkke
	public Collection<Person> getFilteredChildrenLoop(Predicate<Person> pred){
		Collection<Person> out = new ArrayList<>();
		for (Person person : this.children) {
			if (pred.test(person))
				out.add(person);
		}
		return out;
	}

	// Hvilke barn tilfredsstiller filteret, med lambda
		public Collection<Person> getFilteredChildrenLambda(Predicate<Person> pred){
		return children.stream().filter(pred).toList();
		// Merk at denne listen kan være tom! Så her er det ikke noe problem...
	}

	// Finn og returner det første barnet som tilfreddstiller et predikat.
	// Dette er en typisk måte å lage en 'filtrering' med en vanlig løkke:
	public Person getFirstFilteredChildLoop(Predicate<Person> pred) {
		for (Person person : children) {
			if (pred.test(person))
				return person;
		}
		return null; // ...men DENNE er litt problematisk, for hva skjer,
		// hvis det ikke finnes en person som tilfredsstiller kravene?
		// Da må metoden som kaller denne sjekke om vi har en nullverdi.
	}

	// Hva skjer hvis vi forsøker å lage den samme med lambda?
	public Person getFirstFilteredChildOptionalWithGet(Predicate<Person> pred) {
		return children.stream().
		filter(pred)
		.findFirst()
		.get(); // Hold musa over denne metoden, ser du at den
		// kan utløse et unntak? Da må vi jo kjøre metoden
		// som kaller getFirstFilteredChild i en try. Det
		// er ikke den beste løsningen. En mye bedre måte er
		// å studere hva .findFirst() returnerer. Hold musa
		// over den!
	}

	/*
	Lambda sin .findFirst returnerer altså en Optional<Person>. Det betyr 
	akkurat det samme som at det kan hende at det IKKE finnes noe barn som
	tilfredsstiller kravene. La oss lage en funksjon som returnerer Optional!
	*/
	public Optional<Person> getFirstFilteredChildOptional(Predicate<Person> pred) {
		return children.stream()
			.filter(pred)
			.findFirst();
	}
	

	public static void main(String[] args) {
		Person b = new Person("Børge", 46);
		Person j = new Person("Jørn", 13);
		Person h = new Person("Håvard", 11);
		Person a = new Person("Andrea", 20);

		
		b.addChild(j);
		b.addChild(h);
		b.addChild(a);
		
		// Alle under med en r i navnet, med løkke:
		System.out.println("Alle med 'r': "+b.getFilteredChildrenLoop(c -> c.getName().contains("r")));
		// Alle over 12 år, med lambda:
		System.out.println("Alle over 12 år: "+b.getFilteredChildrenLambda(c -> c.getAge() > 12));
		
		// Alle over 1000 år. Som dere ser, ingen problemer:
		System.out.println("Alle over 1000 år: "+b.getFilteredChildrenLambda(c -> c.getAge() > 1000));

		// Finn første barn med navn på 6 bokstaver, med løkke:
		System.out.println("Første med navn på 6 bokstaver: "+
			b.getFirstFilteredChildLoop(c -> c.getName().length() == 6));
			
		// Så kommer problemet - den første med alder over 1000 år:
		System.out.println("Første mer enn 1000 år gammel: "+
			b.getFirstFilteredChildLoop(c -> c.getAge() > 1000));

		// Hvis vi faktisk skal bruke resultatet av dette kallet i noe, da
		// må vi altså sjekke om vi har en faktisk Person, eller om det er en null:

		int age = 1000;
		Person svar = b.getFirstFilteredChildLoop(c -> c.getAge() > age);
		if (svar == null)
			System.out.println("Det er ingen barn som er mer enn "+age+" år gamle.");
		else
			System.out.println("Den første personen som er mer enn "+age+" år gammel er "+svar);
			// Endre age til 10 år, så kan du se at den da vil returnere noe.

		// Hvordan løser vi dette med Optional, der metoden vi kaller selv bruker .get():
		int navnelengde = 6;
		Person svar2 = b.getFirstFilteredChildOptionalWithGet(c -> c.getName().length() == navnelengde);
		System.out.println("Første person med navnelengde på "+navnelengde+" bokstaver er "+
			svar2);
		// Endre navnelengde til 100, og se hva som skjer... æsj!

		// Hvis vi skulle ha løst dette, da måtte vi kapslet inn kallet til
		// getFirstFilteredChildOptionalWithGet i en try-catch. Det kan du gjøre selv!

		// En vakrere måte å løse dette er ved å IKKE bruke .get() inni filtreringsmetoden,
		// men i stedet returnere hakket før, altså resultatet av .findFirst(). Da må vi
		// faktisk lage en Optional<Person>, og så teste om den er det:
		Optional<Person> muligensEnPerson = b.getFirstFilteredChildOptional(
			c -> c.getName().length() == 6);
		if (muligensEnPerson.isPresent())
			System.out.println("Optional inneholdt noe: "+muligensEnPerson.get());
		else
			System.out.println("Optional var tom! meep meep.");

	}
}
