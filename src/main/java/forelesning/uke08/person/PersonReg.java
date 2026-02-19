package forelesning.uke08.person;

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

// Denne klassen skal implementere Iterable<Person>
public class PersonReg {
    
    List<Person> persons = new ArrayList<>();

    // Denne er litt søt. Tar inn så mange argumenter en vil, og legger dem til som en liste.
    public void addPersons(final Person...persons) {
		this.persons.addAll(List.of(persons));
	}

    @Override
    public String toString() {
        return persons.toString();
    }

    public List<Person> getPersons() {
        // Viktig - returnér alltid en kopi av lista!
        return new ArrayList<>(persons); 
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

        System.out.println(pr);

        // pr implementerer Iterable, så vi kan liste opp alle personer med den!


        // Comparator som egen klasse


        // Vi kan lage en Comparatorklasse inni denne klassen!


        // Anonym indre klasse
        

        // Comparator som lambda


        // Predikater:
        

        // Alle over 17 år


        // Finn alle som har navn lenger enn 5 tegn
        

        // Consumer: forEachPerson (til utskrift, logging, manipulering på alle data med mer)
        

        // Function: getPersonProperties
        
        

        // Coll med navnene på alle over 17 med forløkke
        Collection<String> persons = new ArrayList<>();
        for (Person person : pr.getPersons()) { // Eller bare pr
            if (person.getAge() > 17)
                persons.add(person.getName());
        }
        // System.out.println(persons);

        // Neste uke er én av tingene dere skal se på slikt:
        // List med navn på alle over 17 med en strøm av lambdaer

        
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


    }


}
