package of.of5_2.lf;

import java.util.Iterator;
import java.util.function.Predicate;

public class FilterAnimalsIterator implements Iterator<Animal>{
    private Farm farm;
    private Predicate<Animal> predicate;

    private int current;

    public FilterAnimalsIterator(Farm farm, Predicate<Animal> predicate) {
        this.farm = farm;
        this.current = 0;
        this.predicate = predicate;
    }

    private int getNextIndex() {
        for (int i = this.current; i < this.farm.numberOfAnimals(); i++) {
            Animal animal = this.farm.getAnimal(i);

            if (predicate.test(animal)) {
                return i;
            }
        }
        throw new IllegalStateException("Ingen dyr igjen!");
    }

    @Override
    public boolean hasNext() {
        try {
            getNextIndex();
            return true;
        } catch (IllegalStateException e) {
            return false;
        }
    }

    @Override
    public Animal next() {
        int index = getNextIndex();
        this.current = index + 1;
        return this.farm.getAnimal(index);
    }
}
