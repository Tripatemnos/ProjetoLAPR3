package ESINF.Tree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TreeUpdaterTest {

    @Test
    void testUpdateItemQuantity() {
        // Build a simple tree for testing
        TreeNode root = new TreeNode("Root", 1);
        TreeNode op20 = new TreeNode("Operation 20", 1);
        TreeNode item1006 = new TreeNode("Item 1006", 1);
        op20.addChild(item1006);
        root.addChild(op20);

        // Update an existing material
        boolean success = TreeUpdater.updateItemQuantity(root, 1006, 10.0);
        assertTrue(success, "Update should be successful");
        assertEquals(10.0, item1006.getQuantity(), 0.001, "Quantity should be updated to 10.0");
    }

    @Test
    void testUpdateNonExistentItem() {
        // Build a simple tree for testing
        TreeNode root = new TreeNode("Root", 1);
        TreeNode op20 = new TreeNode("Operation 20", 1);
        TreeNode item1006 = new TreeNode("Item 1006", 1);
        op20.addChild(item1006);
        root.addChild(op20);

        // Attempt to update a non-existent material
        boolean success = TreeUpdater.updateItemQuantity(root, 9999, 5.0);
        assertFalse(success, "Update should fail for non-existent material");
    }

    @Test
    void testEmptyTree() {
        // Test with an empty tree
        TreeNode root = null;

        boolean success = TreeUpdater.updateItemQuantity(root, 1006, 10.0);
        assertFalse(success, "Update should fail for an empty tree");
    }
}