package forelesning.uke12.counter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import forelesning.uke12.junit.counter.Counter;

public class CounterTest {

    Counter counter;

    @BeforeEach
    public void setUp() {
        counter = new Counter(5);
    }

    @Test
    @DisplayName("rett tilstand i konstruktør")
    public void constructorInitializesCounterCorrectly() {
        assertEquals(0, counter.getCount());
    }

    @Test
    public void countIncreasesCounter() {
        assertEquals(0, counter.getCount(), "Feil!");
        counter.count();
        assertEquals(1, counter.getCount());
        counter.count();
        assertEquals(2, counter.getCount());
    }

}
