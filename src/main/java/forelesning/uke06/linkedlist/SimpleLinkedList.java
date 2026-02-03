package forelesning.uke06.linkedlist;


/**
 * Simple singly-linked list implementation keeping references to both head and tail.
 * Supports adding elements to the front and end and removing from the front.
 *
 * @param <T> the type of elements in the list
 */
public class SimpleLinkedList<T> {
    // Private felt
    private ListNode<T> head;
    private ListNode<T> tail;
    private int size;

    /**
     * Creates an empty list.
     */
    public SimpleLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Inserts the specified value at the beginning of the list.
     *
     * @param value the value to add (may be {@code null})
     */
    public void addFirst(T value) {
        ListNode<T> newNode = new ListNode<>(value);
        newNode.setNext(head);
        head = newNode;
        if (tail == null) {
            tail = newNode;
        }
        size++;
    }

    /**
     * Appends the specified value to the end of the list.
     *
     * @param value the value to add (may be {@code null})
     */
    public void addLast(T value) {
        ListNode<T> newNode = new ListNode<>(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    /**
     * Removes and returns the first element of the list.
     *
     * @return the first element, or {@code null} if the list is empty
     */
    public T removeFirst() {
        if (head == null) {
            return null;
        }
        T value = head.getValue();
        head = head.getNext();
        size--;
        if (head == null) {
            tail = null;
        }
        return value;
    }

    /**
     * Returns the number of elements currently in the list.
     *
     * @return the list size (>= 0)
     */
    public int size() {
        return size;
    }
}