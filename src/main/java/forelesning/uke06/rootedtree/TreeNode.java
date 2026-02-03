package forelesning.uke06.rootedtree;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


/**
 * Minimal tre-node
 * Viser forelder (parent) og barn (children) og kan skrive ut strukturen rekursivt.
 * Bruker HashMap for å lagre barn med navn som nøkkel.
 * 
 * NB! Ikke god innkapsling for trestrukturen, siden nodene eksponeres
 *
 * @param <T> the type of value stored in the node
 */
public class TreeNode<T> {

    private String name;
    private T value;
    private TreeNode<T> parent;
    private Map<String, TreeNode<T>> children = new HashMap<>();

    /**
     * Create a new node with the given name.
     *
     * @param name the node name (must not be {@code null})
     */
    public TreeNode(String name) {
        //todo
    
    }

    public void setValue(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }

    public String getName() {
        return name;
    }

    /**
     * Add a child node to this node. If a child with the same name already exists,
     * an {@link IllegalArgumentException} is thrown.
     *
     * @param child the child to add (must not be {@code null})
     * @throws IllegalArgumentException if a child with the same name already exists
     */
    public void addChild(TreeNode<T> child) {
        //todo
    
    }

    /**
     * Return the child with the given name, or {@code null} if none exists.
     *
     * @param childName the name of the child to retrieve
     * @return the child node or {@code null}
     */
    public TreeNode<T> getChild(String childName) {
        //todo:
        return null; // dummy for compilation
    }

    /**
     * Returns an unmodifiable view of the children collection.
     *
     * @return unmodifiable collection of children
     */
    public Collection<TreeNode<T>> getChildren() {
        return Collections.unmodifiableCollection(children.values());
    }

    /**
     * Remove the child with the given name from the tree.
     * 
     * If removed, the child's parent reference is cleared (set to null)
     *
     * @param childName the name of the child to remove
     * @return The TreeNode<T> child that was removed
     */
    public TreeNode<T> removeChild(String childName) {
        //todo:
        return null;
    }

    public boolean isRoot() {
        return parent == null;
    }

    public TreeNode<T> getParent() {
        return parent;
    }

    /**
     * Build a path from the root to this node using '/' as separator.
     *
     * @return the path string
     */
    public String getPath() {
        return parent == null ? name : parent.getPath() + "/" + name;
    }

    /**
     * Print this node and its descendants to System.out using the given indentation prefix.
     *
     * @param indent the indentation to use for this node (pass an empty string for root)
     */
    public void print(String indent) {
        System.out.println(indent + name + (value != null ? " = " + value : ""));
        for (TreeNode<T> child : children.values()) {
            child.print(indent + "  ");
        }
    }

    public static void main(String[] args) {
        TreeNode<String> root = new TreeNode<>("root");
        TreeNode<String> child1 = new TreeNode<>("child1");
        TreeNode<String> child2 = new TreeNode<>("child2");
        TreeNode<String> grandchild = new TreeNode<>("grandchild");

        root.addChild(child1);
        root.addChild(child2);
        child1.addChild(grandchild);

        System.out.println(grandchild.getPath());
        
        root.print("");

    }
}
