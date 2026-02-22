package of.of5_2.lf;

import java.util.Iterator;

public class YoungAnimalsIterator implements Iterator<Animal>{

    private Farm farm;

    private int current;

    public YoungAnimalsIterator(Farm farm) {
        this.farm = farm;
        this.current = 0;
    }

    private int getNextIndex() {
        for (int i = this.current; i < this.farm.numberOfAnimals(); i++) {
            if (this.farm.getAnimal(i).getAge() <= 2) {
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
