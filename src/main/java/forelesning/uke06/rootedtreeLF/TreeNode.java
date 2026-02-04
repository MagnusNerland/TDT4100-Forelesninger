package forelesning.uke06.rootedtreeLF;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Minimal tre-node
 * Viser forelder (parent) og barn (children) og kan skrive ut strukturen rekursivt.
 * Bruker HashMap for å lagre barn med navn som nøkkel.
 */
public class TreeNode<T> {
    
    private final String name;
    private T value;
    private TreeNode<T> parent;
    
    // HashMap for effektivt oppslag og automatisk validering av unike navn
    private final Map<String, TreeNode<T>> children = new HashMap<>();
    
    public TreeNode(String name) {
        this.name = name;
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
     * Legger til et barn. Kaster exception hvis et barn med samme navn allerede finnes.
     * 
     * Sjekker også for å unngå sirkulære referanser: Kan ikke legge en node som barn av
     * seg selv eller av en av sine etterkommere.
     * Metoden fungerer som en "flytt" operasjon hvis barnet allerede har en forelder.
     * @param child barnet som skal legges til
     * @throws IllegalArgumentException hvis et barn med samme navn allerede finnes
     */
    public void addChild(TreeNode<T> child) {
        if (children.containsKey(child.getName())) {
            throw new IllegalArgumentException("Et barn med navn '" + child.getName() + "' finnes allerede");
        }
        
        // Sjekk for å unngå sirkulære referanser: Kan ikke legge en node som barn av
        // seg selv eller av en av sine etterkommere 
        TreeNode<T> ancestor = this;
        while (ancestor != null) { // Sjekk oppeover i treet helt til roten
            if (ancestor == child) {
                throw new IllegalArgumentException("Cannot add ancestor as child");
            }
            ancestor = ancestor.getParent();  // fortsett oppover
        }

        if (child.parent != null) {
            child.parent.removeChild(child.getName()); 
        }
        child.parent = this;
        children.put(child.getName(), child);
    }
    
    /**
     * Finner et barn ved navn.
     * @param childName navnet på barnet
     * @return barnet hvis funnet, null ellers
     */
    public TreeNode<T> getChild(String childName) {
        return children.get(childName);
    }
    
    /**
     * @return en uforanderlig samling av alle barn
     */
    public Collection<TreeNode<T>> getChildren() {
        return children.values();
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
        TreeNode<T> removed = children.remove(childName);
        if (removed != null) {
            removed.parent = null;
        }
        return removed;
    }

    public boolean isRoot() {
        return parent == null;
    }
    
    public TreeNode<T> getParent() {
        return parent;
    }
    
    /**
     * Bygger en sti fra rot til denne noden.
     * @return sti representert som "rot/.../denne"
     */
    public String getPath() {
        return parent == null ? name : parent.getPath() + "/" + name;
    }

    /**
     * Skriver ut noden og alle undernoder med innrykk for å vise hierarkiet.
     * @param indent innrykk som brukes for denne noden (send inn "" fra rot)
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
