package of.of5_2.lf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class Farm implements Iterable<Animal>{

    private List<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal animal) {
        if (animals.contains(animal)) {
            throw new IllegalArgumentException("Animal already added");

        }
        animals.add(animal);
    }

    public List<Animal> getAnimals() {
        return new ArrayList<>(animals);
    }

    public int numberOfAnimals() {
        return this.animals.size();
    }

    public Animal getAnimal(int index) {
        return animals.get(index);
    }

    public List<String> getAnimalNames() {
        return animals.stream()
            .map(animal -> animal.getName())
            .distinct()
            .toList();
    }

    @Override
    public Iterator<Animal> iterator() {
        return new YoungAnimalsIterator(this);
    }

    public static void main(String[] args) {
        Dog Ludo = new Dog("Ludo", 2);
        Chicken Albert = new Chicken("Albert", 1);
        Dog Ollie = new Dog("Ollie", 6);
        Dog Buddy = new Dog("Buddy", 8);
        Chicken Ringo = new Chicken("Ringo", 6);
        Chicken Kjell = new Chicken("Kjell", 5);

        ArrayList<Animal> animals = new ArrayList<>(List.of(
                Ludo, Albert, Ollie, Buddy, Ringo, Kjell));

        Farm farm = new Farm();
        for (Animal animal : animals) {
            farm.addAnimal(animal);
        }

        // Oppgave 2
        // for (Animal animal : farm) {
        //     System.out.println(animal);
        // }

        // Oppgave 3 og 4
        // Predicate<Animal> youngAnimalPredicate = (animal) -> animal.getAge() <= 2;
        // Predicate<Animal> dogPredicate = (animal) -> animal instanceof Dog;
        // FilterAnimalsIterator iter = new FilterAnimalsIterator(farm, dogPredicate);

        // while (iter.hasNext()) {
        //     Animal animal = iter.next();
        //     System.out.println(animal.makeSound());
        // }

        //Oppgave 5
        // List<Animal> animals2 = farm.getAnimals();
        // List<Animal> sorted = animals2.stream()
        //     .sorted(Comparator.comparing(Animal::getName))
        //     .toList();
        // for (Animal animal : sorted) {
        //     System.err.println(animal.makeSound());
        // }

        // Oppgave 6
        // System.out.println(farm.getAnimalNames());

        //Oppgave 7
        farm.getAnimals().stream()
            .filter(animal -> animal instanceof Dog)
            .forEach(dog -> System.out.println(dog.makeSound()));

    }

}