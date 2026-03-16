package forelesning.uke12.javafx.javafx_car.model;

import org.junit.jupiter.api.Test;

import forelesning.uke12.javafx.car.model.Person;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {

    @Test
    void defaultConstructorCreatesWanda() {
        Person person = new Person();

        assertEquals("Wanda", person.getName(), "Standardkonstruktør skal lage Wanda");
        assertEquals(33, person.getAge(), "Wanda skal være 33 år");
    }

    @Test
    void constructorWithNameSetsAgeTo33() {
        Person person = new Person("Ola");

        assertEquals("Ola", person.getName(), "Navn skal være satt");
        assertEquals(33, person.getAge(), "Alder skal være 33 som standard");
    }

    @Test
    void constructorWithNameAndAgeSetsBoth() {
        Person person = new Person("Kari", 25);

        assertEquals("Kari", person.getName(), "Navn skal være Kari");
        assertEquals(25, person.getAge(), "Alder skal være 25");
    }

    @Test
    void toStringReturnsNameAndAge() {
        Person person = new Person("Ola", 25);

        assertEquals("Ola (25)", person.toString(), "toString skal vise navn og alder");
    }
}
