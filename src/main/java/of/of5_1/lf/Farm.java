package of.of5_1.lf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Farm implements Iterable<Animal>{

    private List<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal animal) {
        if (animals.contains(animal)) {
            throw new IllegalStateException("Dyret bor allerede på gården!");
        }
        this.animals.add(animal);
    }

    public List<Animal> getAnimals() {
        return new ArrayList<>(animals); //Legg merke til at vi her lager en kopi av listen og returnerer kopien. Dette gjøres på grunn av innkapsling
    }

    @Override
    public Iterator<Animal> iterator() {
        return this.animals.iterator();
    }

    public static void main(String[] args) {

        //Oppgave 2

        Dog Ludo = new Dog("Ludo", 2);
        Chicken Albert = new Chicken("Albert", 1);

        System.out.println(Ludo.makeSound());
        System.out.println(Albert.makeSound());
        


        //Oppgave 3

        Dog Ollie = new Dog("Ollie", 6);
        Dog Buddy = new Dog("Buddy", 8);
        Chicken Ringo = new Chicken("Ringo", 6);
        Chicken Kjell = new Chicken("Kjell", 5);

        List<Animal> animals = new ArrayList<>(List.of(
            Ludo, Albert, Ollie, Buddy, Ringo, Kjell
            ));

        Farm farm = new Farm();
        farm.addAnimal(animals.get(0));
        farm.addAnimal(animals.get(1));
        farm.addAnimal(animals.get(2));
        farm.addAnimal(animals.get(3));
        farm.addAnimal(animals.get(4));
        farm.addAnimal(animals.get(5));

        System.out.println(farm.getAnimals());



        // Oppgave 4

        AnimalAgeComparator animalagecomparator = new AnimalAgeComparator();
        Collections.sort(animals, animalagecomparator);
        System.out.println("\n Oppgave 4: Animals sortert etter alder");
        for (Animal animal : animals) {
            System.out.println(""+animal.getName()+" "+ animal.getAge() + " " + animal.makeSound());
        }



        // Oppgave 5

        AnimalTypeComparator animaltypecomparator = new AnimalTypeComparator();
        Collections.sort(animals, animaltypecomparator);
        System.out.println("\n Oppgave 5: Animals sortert etter type");
        for (Animal animal : animals) {
            System.out.println(""+animal.getName()+" "+ animal.getAge() + " " + animal.makeSound());
        }


        // Oppgave 6
        Collections.sort(animals);
        System.out.println("\n Oppgave 6: Animals sortert etter alder");
        for (Animal animal : animals) {
            System.out.println(""+animal.getName()+" "+ animal.getAge() + " " + animal.makeSound());
        }



        // Oppgave 7

        // System.out.println("\n Oppgave 7: Iterere over farm");
        // for (Animal animal : farm) {
        //     System.out.println(animal.makeSound());
        // }
    }

}
