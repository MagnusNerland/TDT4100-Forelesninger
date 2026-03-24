package forelesning.uke06.rootedtree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import forelesning.uke06.rootedtree.TreeNode;

class TreeNodeTest {

    @Test
    void addChild_setsParent_and_isRetrievable() {
        TreeNode<String> root = new TreeNode<>("root");
        TreeNode<String> child = new TreeNode<>("child");

        root.addChild(child);

        assertSame(root, child.getParent());
        assertSame(child, root.getChild("child"));
        assertFalse(child.isRoot());
        assertTrue(root.isRoot());
        assertEquals(1, root.getChildren().size());
        assertTrue(root.getChildren().contains(child));
    }

    @Test
    void addChild_duplicateName_throws() {
        TreeNode<String> root = new TreeNode<>("root");
        TreeNode<String> child1 = new TreeNode<>("child");
        TreeNode<String> child2 = new TreeNode<>("child");

        root.addChild(child1);

        assertThrows(IllegalArgumentException.class, () -> root.addChild(child2));
    }

    @Test
    void removeChild_returnsNodeAndDetaches() {
        TreeNode<String> root = new TreeNode<>("root");
        TreeNode<String> child = new TreeNode<>("child");

        root.addChild(child);

        TreeNode<String> removed = root.removeChild("child");
        assertSame(child, removed);
        assertNull(root.getChild("child"));
        assertNull(child.getParent());
        assertNull(root.removeChild("child"));
    }

    @Test
    void getPath_buildsFromRoot() {
        TreeNode<String> root = new TreeNode<>("root");
        TreeNode<String> level1 = new TreeNode<>("level1");
        TreeNode<String> level2 = new TreeNode<>("level2");

        root.addChild(level1);
        level1.addChild(level2);

        assertEquals("root", root.getPath());
        assertEquals("root/level1", level1.getPath());
        assertEquals("root/level1/level2", level2.getPath());
    }

    @Test
    void value_canBeSetAndRetrieved() {
        TreeNode<Integer> node = new TreeNode<>("n");

        assertNull(node.getValue());
        node.setValue(42);

        assertEquals(42, node.getValue());
        assertNotNull(node.getValue());
    }

    @Test
    void addChild_toItself_throws() {
        TreeNode<String> node = new TreeNode<>("node");

        assertThrows(IllegalArgumentException.class, () -> node.addChild(node));
    }

    @Test
    void addChild_toDescendant_throws() {
        TreeNode<String> root = new TreeNode<>("root");
        TreeNode<String> child = new TreeNode<>("child");
        TreeNode<String> grandchild = new TreeNode<>("grandchild");

        root.addChild(child);
        child.addChild(grandchild);

        // Trying to add root as a child of its own grandchild should throw
        assertThrows(IllegalArgumentException.class, () -> grandchild.addChild(root));
        
        // Trying to add root as a child of its direct child should also throw
        assertThrows(IllegalArgumentException.class, () -> child.addChild(root));
    }
}
