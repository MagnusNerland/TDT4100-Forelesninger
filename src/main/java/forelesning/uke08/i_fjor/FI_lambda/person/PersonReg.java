package forelesning.uke08.i_fjor.FI_lambda.person;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PersonReg implements Iterable<Person> {
    
    List<Person> persons = new ArrayList<>();

    @Override
    public Iterator<Person> iterator() {
        return persons.iterator();
    }

    // Denne er litt søt. Tar inn så mange argumenter en vil, og legger dem til som en liste.
    public void addPersons(final Person...persons) {
		this.persons.addAll(List.of(persons));
	}

    @Override
    public String toString() {
        return persons.toString();
    }

    public List<Person> getPersons() {
        return new ArrayList<>(persons);
    }

    // Comparator
    public void sortPersons(Comparator<Person> comparator) {
        persons.sort(comparator);
    }

    // Predicate
    public Person findFirstPerson(Predicate<Person> pred){
        for (Person p: persons) {
            if (pred.test(p))
                return p;
        }
        return null;
    }
    
    // Predicate
    public Collection<Person> findAllPersons(Predicate<Person> pred){
        final Collection<Person> out = new ArrayList<>();
        for (Person p: persons) {
            if (pred.test(p))
                out.add(p);
        }
        return out;
    }

    // Consumer
    public void forEachPerson(final Consumer<Person> consumer) {
		for (final Person person : persons) {
			consumer.accept(person);
		}
	}

    // Function
    public Collection<String> getPersonProperties(final Function<Person, String> fun) {
		final Collection<String> result = new ArrayList<>();
		for (final Person person : persons) {
			result.add(fun.apply(person));
		}
		return result;
	}


    public static void main(String[] args) {
        Person a = new Person("Ada", 34);
        Person b = new Person("Børge", 46);
        Person c = new Person("Cåre", 76);
        Person d = new Person("Dora", 6);
        Person e = new Person("Espen", 50);
        Person f = new Person("Frida", 1);
        Person g = new Person("Geir Kjetil", 12);
        Person h = new Person("Håvard", 13);
        Person i = new Person("Irma", 112);
		Person j = new Person("Jørn", 15);

        PersonReg pr = new PersonReg();
        pr.addPersons(a,b,c,d,e,f,g,h,i,j); // Enkel måte ja!

        // pr implementerer Iterable, så vi kan liste opp alle personer med den!
        for (Person person : pr) {
            // System.out.println(person);
        }


        // Comparator som egen klasse
        // pr.sortPersons(new NameSorter());
        // pr.sortPersons(new NameLengthSorter());
        // System.out.println(pr);

        // Vi kan lage en Comparatorklasse inni denne klassen!
        Comparator<Person> ageSorter = new Comparator<Person>() {

            @Override
            public int compare(Person o1, Person o2) {
                return o1.getAge() - o2.getAge();
            }
            
        };
        pr.sortPersons(ageSorter);
        // System.out.println(pr);


        // Anonym indre klasse
        pr.sortPersons(new Comparator<Person>() {

            @Override
            public int compare(Person o1, Person o2) {
                return o2.getAge()-o1.getAge();
            }
            
        });
        // System.out.println(pr);
        
        // Comparator som lambda
        pr.sortPersons((p1, p2) -> p1.getName().compareTo(p2.getName()));
        // System.out.println(pr);


        // Predikater:
        // Finn første person med alder over 17 år (husk metoden isAdult)
        // System.out.println(pr.findFirstPerson(p -> p.isAdult()));
        
        // Alle over 17 år
        // pr.findPersons(p -> p.isAdult()).forEach( p->
        //     System.out.println(p)
        // );

        // Finn alle som har navn lenger enn 5 tegn
        // System.out.println(pr.findAllPersons(p -> p.getName().length() > 5));
        
        // Consumer: forEachPerson (til utskrift, logging, manipulering på alle data med mer)
        // System.out.println(pr.getPersons());
        // pr.forEachPerson(p -> p.setAge(p.getAge()+1));
        // System.out.println(pr.getPersons());
        
        // Function: getPersonProperties
        // System.out.println(pr.getPersonProperties(person -> person.getName()));
        // System.out.println(pr.getPersonProperties(person -> String.valueOf(person.getAge())));
        
        // Supplier - Denne vil mekke en 1+ tegn tilfeldig streng hver gang den kalles 
        Supplier<String> randomString = () -> {
            String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
            StringBuilder sb = new StringBuilder();
            Random random = new Random();
            for (int k = 0; k < 10; k++) {
                sb.append(alphabet.charAt(random.nextInt(alphabet.length())));
            }
            return sb.toString();
        };
        
        // System.out.println(randomString.get());
        // System.out.println(randomString.get());
        

        // Coll med navnene på alle over 17 med forløkke
        Collection<String> persons = new ArrayList<>();
        for (Person person : pr.getPersons()) {
            if (person.getAge() > 17)
                persons.add(person.getName());
        }
        // System.out.println(persons);

        // Coll med navn på alle over 17 med lambda stream
        // System.out.println(pr.getPersons().stream()
        //     .filter(p -> p.getAge() > 17)
        //     .map(Person::getName)
        //     .toList());

    }


}
