package forelesning.uke06.linkedlist;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import forelesning.uke06.linkedlist.SimpleLinkedList;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleLinkedListTest {

    private SimpleLinkedList<String> list;

    @BeforeEach
    void setUp() {
        list = new SimpleLinkedList<>();
    }

    @Test
    void newListHasSizeZero() {
        assertEquals(0, list.size(), "Ny liste skal ha størrelse 0");
    }

    @Test
    void addFirstIncreasesSizeAndRemovesInCorrectOrder() {
        list.addFirst("B");
        list.addFirst("A");
        assertEquals(2, list.size(), "Størrelse etter to addFirst");

        assertEquals("A", list.removeFirst(), "Første removeFirst bør returnere A");
        assertEquals("B", list.removeFirst(), "Andre removeFirst bør returnere B");
        assertEquals(0, list.size(), "Listen skal være tom etter å ha fjernet alle elementer");
    }

    @Test
    void addLastIncreasesSizeAndPreservesOrder() {
        list.addLast("A");
        list.addLast("B");
        assertEquals(2, list.size(), "Størrelse etter to addLast");

        assertEquals("A", list.removeFirst(), "Første removeFirst bør returnere A");
        assertEquals("B", list.removeFirst(), "Andre removeFirst bør returnere B");
    }

    @Test
    void mixedOperationsPreserveOrder() {
        list.addLast("1");
        list.addFirst("0");
        list.addLast("2");

        assertEquals(3, list.size(), "Størrelse etter blandede operasjoner");
        assertEquals("0", list.removeFirst());
        assertEquals("1", list.removeFirst());
        assertEquals("2", list.removeFirst());
        assertEquals(0, list.size(), "Listen skal være tom til slutt");
    }

    @Test
    void removeFirstOnEmptyReturnsNull() {
        assertNull(list.removeFirst(), "removeFirst på tom liste skal returnere null");
        list.addFirst("A");
        assertEquals("A", list.removeFirst());
        assertNull(list.removeFirst(), "removeFirst på tom liste etter fjerning skal fortsatt returnere null");
    }

    @Test
    void tailResetsWhenListEmptiedAndCanBeReused() {
        list.addLast("X");
        assertEquals("X", list.removeFirst(), "removeFirst bør returnere X");
        assertNull(list.removeFirst(), "Tom liste gir null");
        assertEquals(0, list.size());

        // Bruk listen igjen etter å ha tømt den
        list.addLast("Y");
        assertEquals(1, list.size(), "Listen kan brukes på ny etter å ha blitt tømt");
        assertEquals("Y", list.removeFirst());
    }
}
