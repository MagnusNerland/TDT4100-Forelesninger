import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Hovedklasse som demonstrerer bruk av funksjonelle grensesnitt,
 * lambda-uttrykk og streams med Person-objekter.
 */
public class PersonMain {

    List<Person> persons = new ArrayList<Person>();

    public void init() {
        persons.add(new Person("Ola", 10, 'M'));
        persons.add(new Person("Kari", 12, 'F'));
        persons.add(new Person("Per", 22, 'M'));
        persons.add(new Person("Pål", 17, 'M'));
        persons.add(new Person("Espen", 19, 'M'));
    }

    /**
     * Demonstrerer ulike eksempler på bruk av funksjonelle grensesnitt og streams.
     * Kommenter inn/ut de ulike metodene for å teste dem.
     */
    public void run() {
        // Eksempel: Sortere med Comparator
        // sortByNameExample();
        // sortByAgeExample();

        // Eksempel: anyMatch
        // anyMatchExample();

        // Eksempel: filter
        // filterExample();

        // Eksempel: map
        // mapExample();

        // Eksempel: reduce
        // reduceExample();
        // reduceMaxExample();

        // Eksempel: forEach
        // forEachExample();
        // forEachCombinedExample();

        // Eksempel: peek
        // peekExample();

        // Kjør alle eksempler
        runAllExamples();
    }

    /**
     * Kjører alle eksemplene i sekvens.
     */
    public void runAllExamples() {
        System.out.println("=== Opprinnelig liste ===");
        System.out.println(persons);
        System.out.println();

        sortByNameExample();
        sortByAgeExample();
        anyMatchExample();
        filterExample();
        mapExample();
        reduceExample();
        reduceMaxExample();
        forEachExample();
        forEachCombinedExample();
        peekExample();
    }

    /**
     * Eksempel 1: Sortere på navn med Comparator
     */
    public void sortByNameExample() {
        System.out.println("=== Sortere på navn ===");

        // Tradisjonell måte (anonym klasse):
        List<Person> personsCopy = new ArrayList<>(persons);
        personsCopy.sort(new Comparator<Person>() {
            @Override
            public int compare(Person a, Person b) {
                return a.getName().compareTo(b.getName());
            }
        });
        System.out.println("Tradisjonell: " + personsCopy);

        // Med lambda:
        personsCopy = new ArrayList<>(persons);
        personsCopy.sort((a, b) -> a.getName().compareTo(b.getName()));
        System.out.println("Lambda: " + personsCopy);
        System.out.println();
    }

    /**
     * Eksempel 2: Sortere på alder med Comparator
     */
    public void sortByAgeExample() {
        System.out.println("=== Sortere på alder ===");

        // Tradisjonell måte (anonym klasse):
        List<Person> personsCopy = new ArrayList<>(persons);
        personsCopy.sort(new Comparator<Person>() {
            @Override
            public int compare(Person a, Person b) {
                return a.getAge() - b.getAge();
            }
        });
        System.out.println("Tradisjonell: " + personsCopy);

        // Med lambda:
        personsCopy = new ArrayList<>(persons);
        personsCopy.sort((a, b) -> a.getAge() - b.getAge());
        System.out.println("Lambda: " + personsCopy);
        System.out.println();
    }

    /**
     * anyMatch: Finnes det en kvinne i lista?
     */
    public void anyMatchExample() {
        System.out.println("=== anyMatch: Finnes det en kvinne? ===");

        // Tradisjonell måte:
        boolean womanExists = false;
        for (Person p : persons) {
            if (p.getGender() == 'F') {
                womanExists = true;
                break;
            }
        }
        System.out.println("Tradisjonell: " + womanExists);

        // Med stream og lambda:
        System.out.println("Lambda: " + persons.stream().anyMatch(p -> p.getGender() == 'F'));
        System.out.println();
    }

    /**
     * filter: Hvilke personer er over 18 år?
     */
    public void filterExample() {
        System.out.println("=== filter: Personer over 18 år ===");

        // Tradisjonell måte:
        List<Person> overEighteen = new ArrayList<Person>();
        for (Person p : persons) {
            if (p.getAge() >= 18) {
                overEighteen.add(p);
            }
        }
        System.out.println("Tradisjonell: " + overEighteen);

        // Med stream og lambda:
        System.out.println("Lambda: " + persons.stream()
                .filter(p -> p.getAge() >= 18)
                .collect(Collectors.toList()));
        System.out.println();
    }

    /**
     * map: Få en liste over alle aldrene
     */
    public void mapExample() {
        System.out.println("=== map: Liste over alle aldre ===");

        // Tradisjonell måte:
        List<Integer> ages = new ArrayList<Integer>();
        for (Person p : persons) {
            ages.add(p.getAge());
        }
        System.out.println("Tradisjonell: " + ages);

        // Med stream og lambda:
        System.out.println("Lambda: " + persons.stream()
                .map(Person::getAge)
                .collect(Collectors.toList()));
        System.out.println();
    }

    /**
     * reduce: Finne totalalderen
     */
    public void reduceExample() {
        System.out.println("=== reduce: Totalalder ===");

        // Tradisjonell måte:
        int totalAge = 0;
        for (Person p : persons) {
            totalAge += p.getAge();
        }
        System.out.println("Tradisjonell: " + totalAge);

        // Med stream og lambda:
        System.out.println("Lambda: " + persons.stream()
                .map(Person::getAge)
                .reduce((a, b) -> a + b)
                .get());
        System.out.println();
    }

    /**
     * reduce: Finne maksimumsalderen
     */
    public void reduceMaxExample() {
        System.out.println("=== reduce: Maksimumsalder ===");

        // Tradisjonell måte:
        int maxAge = 0;
        for (Person p : persons) {
            if (p.getAge() > maxAge)
                maxAge = p.getAge();
        }
        System.out.println("Tradisjonell: " + maxAge);

        // Med stream og lambda:
        System.out.println("Lambda: " + persons.stream()
                .map(Person::getAge)
                .reduce(Math::max)
                .get());
        System.out.println();
    }

    /**
     * forEach: Legge til et år på alle personenes alder
     */
    public void forEachExample() {
        System.out.println("=== forEach: Legge til et år på alderen ===");

        // Tradisjonell måte:
        List<Person> personsCopy = new ArrayList<>(persons);
        for (Person p : personsCopy) {
            p.setAge(p.getAge() + 1);
        }
        System.out.println("Tradisjonell: " + personsCopy);

        // Med stream og lambda:
        personsCopy = new ArrayList<>(persons);
        personsCopy.stream().forEach(p -> p.setAge(p.getAge() + 1));
        System.out.println("Lambda: " + personsCopy);
        System.out.println();
    }

    /**
     * Kombinere filter og forEach: Legge til et år på alderen til alle gutter under 18
     */
    public void forEachCombinedExample() {
        System.out.println("=== filter + forEach: Gutter under 18 får et år ekstra ===");

        // Tradisjonell måte:
        List<Person> personsCopy = new ArrayList<>(persons);
        for (Person p : personsCopy) {
            if (p.getAge() < 18 && p.getGender() == 'M')
                p.setAge(p.getAge() + 1);
        }
        System.out.println("Tradisjonell: " + personsCopy);

        // Med stream og lambda:
        personsCopy = new ArrayList<>(persons);
        personsCopy.stream()
                .filter(p -> p.getAge() < 18 && p.getGender() == 'M')
                .forEach(p -> p.setAge(p.getAge() + 1));
        System.out.println("Lambda: " + personsCopy);
        System.out.println();
    }

    /**
     * peek: Legge til et år på alle personenes alder og returnere listen
     */
    public void peekExample() {
        System.out.println("=== peek: Legge til et år og returnere listen ===");

        // Tradisjonell måte:
        List<Person> personsCopy = new ArrayList<>(persons);
        List<Person> agedPersons = new ArrayList<Person>();
        for (Person p : personsCopy) {
            p.setAge(p.getAge() + 1);
            agedPersons.add(p);
        }
        System.out.println("Tradisjonell: " + agedPersons);

        // Med stream og lambda:
        System.out.println("Lambda: " + persons.stream()
                .peek(p -> p.setAge(p.getAge() + 1))
                .collect(Collectors.toList()));
        System.out.println();
    }

    public static void main(String[] args) {
        PersonMain program = new PersonMain();
        program.init();
        program.run();
    }
}
