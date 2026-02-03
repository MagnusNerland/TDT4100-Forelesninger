package forelesning.uke06.linkedlist;

/**
 * A node used by {@link SimpleLinkedList} to store a value and a reference to the next node.
 *
 * @param <T> the type of the value stored in the node
 */
public class ListNode<T> {
    private ListNode<T> next;
    private T value;

    /**
     * Create a new node containing the given value. The next reference is initially null.
     *
     * @param value the value to store in this node
     */
    public ListNode(T value) {
        this.value = value;
        this.next = null;
    }

    /**
     * Returns the value stored in this node.
     *
     * @return the node value
     */
    public T getValue() {
        return value;
    }

    /**
     * Sets the value stored in this node.
     *
     * @param value the new value
     */
    public void setValue(T value) {
        this.value = value;
    }

    /**
     * Returns the next node in the list, or {@code null} if this is the last node.
     *
     * @return the next node or {@code null}
     */
    public ListNode<T> getNext() {
        return next;
    }

    /**
     * Sets the next node reference.
     *
     * @param next the node that should follow this node (may be {@code null})
     */
    public void setNext(ListNode<T> next) {
        this.next = next;
    }
}