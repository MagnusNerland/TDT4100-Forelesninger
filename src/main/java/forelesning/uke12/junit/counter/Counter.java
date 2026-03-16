package forelesning.uke12.junit.counter;

public class Counter {
    private int count;
    private int max;

    public Counter(int max) {
        this.max = max;
    }

    public int getCount() {
        return count;
    }

    public void count() {
        if (count < max) {
            count++;
        }
    }

    public boolean isMax() {
        return count == max;
    }
    
}
