package forelesning.uke12.javafx.javafx_car.model;

import org.junit.jupiter.api.Test;

import forelesning.uke12.javafx.car.model.Plate;

import static org.junit.jupiter.api.Assertions.*;

public class PlateTest {

    @Test
    void validPlateIsAccepted() {
        Plate plate = new Plate("AA12345");

        assertEquals("AA12345", plate.getSign(), "Skilt skal være lagret korrekt");
    }

    @Test
    void anotherValidPlateIsAccepted() {
        Plate plate = new Plate("XY98765");

        assertEquals("XY98765", plate.getSign(), "Skilt skal være lagret korrekt");
    }

    @Test
    void invalidPlateThrowsException() {
        assertThrows(IllegalStateException.class, () -> {
            new Plate("INVALID");
        }, "Ugyldig skilt skal utløse IllegalStateException");
    }

    @Test
    void tooShortPlateThrowsException() {
        assertThrows(IllegalStateException.class, () -> {
            new Plate("AA123");
        }, "For kort skilt skal utløse et unntak");
    }

    @Test
    void tooLongPlateThrowsException() {
        assertThrows(IllegalStateException.class, () -> {
            new Plate("AA123456");
        }, "For langt skilt skal utløse et unntak");
    }

    @Test
    void checkSignValidatesCorrectly() {
        assertTrue(Plate.checkSign("AB12345"), "Gyldig skilt skal returnere true");
        assertFalse(Plate.checkSign("12345AB"), "Feil format skal returnere false");
        assertFalse(Plate.checkSign("A12345"), "For få bokstaver skal returnere false");
        assertFalse(Plate.checkSign("AAA12345"), "For mange bokstaver skal returnere false");
    }

    @Test
    void toStringReturnsSign() {
        Plate plate = new Plate("AA12345");

        assertEquals("AA12345", plate.toString(), "toString skal returnere skiltnummeret");
    }
}
