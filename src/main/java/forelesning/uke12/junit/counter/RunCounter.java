package forelesning.uke12.junit.counter;

public class RunCounter {
    public static void main(String[] args) {
        Counter c = new Counter(10);
        for (int i = 0; i < 12; i++) {
            c.count();
            System.out.println(c.getCount());
        }


        Counter c2 = new Counter(10);
        while (!c2.isMax()) {
            c2.count();
            System.out.println(c2.getCount());
        }
    }
}
