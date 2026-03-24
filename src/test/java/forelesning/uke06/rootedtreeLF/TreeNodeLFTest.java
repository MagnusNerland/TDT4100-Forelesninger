package forelesning.uke06.rootedtreeLF;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import forelesning.uke06.rootedtreeLF.TreeNode;

class TreeNodeLFTest {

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
        assertSame(child, removed, "removeChild should return the removed node");
        assertNull(root.getChild("child"));
        assertNull(child.getParent(), "Removed child's parent should be cleared");
        assertNull(root.removeChild("child"), "Removing again should return null when no child exists");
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
}