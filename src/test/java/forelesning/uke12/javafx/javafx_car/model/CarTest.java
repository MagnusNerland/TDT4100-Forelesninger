package forelesning.uke12.javafx.javafx_car.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import forelesning.uke12.javafx.car.model.Car;
import forelesning.uke12.javafx.car.model.Person;

import static org.junit.jupiter.api.Assertions.*;

public class CarTest {

    private Car car;

    // Dette er tilstanden i systemet slik den vil *starte* i alle tester. 
    // Vi vil altså ha en bil som er korrekt satt opp.
    @BeforeEach
    void setUp() {
        car = new Car("AA12345", 4);
    }

    @Test
    void newCarHasCorrectPlateAndSeats() {
        assertEquals("AA12345", car.getSign(), "Bilen skal ha riktig skilt");
    }

    @Test
    void newCarIsNotFull() {
        assertFalse(car.isFull(), "Ny bil skal ikke være full");
    }

    @Test
    void addPassengerIncreasesPassengerCount() {
        car.addPassenger(new Person("Ola", 25));
        assertEquals(1, car.getPassengers().size(), "Skal ha én passasjer etter addPassenger");
    }

    @Test
    void addPassengerUntilFull() {
        // 4 seter - 1 sjåfør = 3 passasjerer
        car.addPassenger(new Person("Ola", 25));
        car.addPassenger(new Person("Kari", 30));
        car.addPassenger(new Person("Per", 35));

        assertTrue(car.isFull(), "Bilen skal være full etter 3 passasjerer");
    }

    @Test
    void setDriverOver18Works() {
        Person driver = new Person("Sjåfør", 25);
        car.setDriver(driver);

        assertEquals(25, car.getTotalAge(), "Total alder skal være sjåførens alder");
    }

    @Test
    void setDriverUnder18DoesNotWork() {
        Person youngDriver = new Person("Ung", 16);
        car.setDriver(youngDriver);

        // Sjåføren skal ikke være satt, så total alder er 0
        assertEquals(0, car.getTotalAge(), "Sjåfør under 18 skal ikke kunne kjøre");
    }

    @Test
    void getTotalAgeIncludesDriverAndPassengers() {
        car.setDriver(new Person("Sjåfør", 30));
        car.addPassenger(new Person("Passasjer1", 20));
        car.addPassenger(new Person("Passasjer2", 25));

        assertEquals(75, car.getTotalAge(), "Total alder skal være sum av alle i bilen");
    }

    @Test
    void removePassengerByNameWorks() {
        car.addPassenger(new Person("Ola", 25));
        boolean removed = car.removePassenger("Ola");

        assertTrue(removed, "Skal kunne fjerne passasjer med navn");
        assertEquals(0, car.getPassengers().size(), "Ingen passasjerer igjen etter fjerning");
    }

    @Test
    void removeNonExistentPassengerReturnsFalse() {
        car.addPassenger(new Person("Ola", 25));
        boolean removed = car.removePassenger("Kari");

        assertFalse(removed, "Skal returnere false når passasjer ikke finnes");
    }

    @Test
    void getPassengersReturnsImmutableList() {
        car.addPassenger(new Person("Ola", 25));
        var passengers = car.getPassengers();

        assertThrows(UnsupportedOperationException.class, () -> {
            passengers.add(new Person("Kari", 30));
        }, "Passasjerlisten skal være uforanderlig");
    }
}
