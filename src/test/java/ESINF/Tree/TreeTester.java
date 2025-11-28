package ESINF.Tree;

import ESINF.domain.BOO;
import ESINF.tools.Import;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TreeTester {

    private TreeNode root;
    private List<BOO> booList;

    @BeforeEach
    void setUp() throws FileNotFoundException {
        // Path to the CSV file for testing
        String filePath = "src/main/test/resources/boo_test.csv";

        // Import the BOO list
        booList = Import.importBOO(filePath);

        // Build the production tree
        root = OperationTreeBuilder.buildTreeFromOperations(booList);
    }

    @Test
    void testBOOImport() {
        // Assert that the BOO list is not null or empty
        assertNotNull(booList, "BOO list should not be null");
        assertFalse(booList.isEmpty(), "BOO list should not be empty");

        // Check the first BOO object
        BOO firstBOO = booList.get(0);
        assertEquals(20, firstBOO.getOperationId(), "First BOO operation ID should be 20");
        assertEquals(1006, firstBOO.getItemID(), "First BOO item ID should be 1006");
        assertEquals(1, firstBOO.getItemQuantity(), "First BOO item quantity should be 1");
    }

    @Test
    void testTreeBuilding() {
        // Assert that the root node is not null
        assertNotNull(root, "Root node should not be null");

        // Assert that the root node has children
        assertFalse(root.getChildren().isEmpty(), "Root node should have children");

        // Check the first child of the root
        TreeNode firstChild = root.getChildren().get(0);
        assertEquals("Operation 20", firstChild.getName(), "First child name should be 'Operation 20'");
        assertEquals(1, firstChild.getQuantity(), "First child quantity should be 1");

        // Check a child node of the first child
        TreeNode firstChildItem = firstChild.getChildren().get(0);
        assertTrue(firstChildItem.getName().startsWith("Item"), "First child of 'Operation 20' should be an item");
        assertEquals(1006, Integer.parseInt(firstChildItem.getName().replace("Item ", "")), "Item ID should be 1006");
    }

    @Test
    void testTreePrinting() {
        // Print the tree to verify output (manually inspect terminal output)
        System.out.println("Testing Tree Printing:");
      //  OperationTreeBuilder.printTree(root, "", true, booMap);

        // Check that the root has children
        assertFalse(root.getChildren().isEmpty(), "Root should have children");

        // Verify specific nodes exist
        TreeNode firstChild = root.getChildren().get(0);
        assertEquals("Operation 20", firstChild.getName(), "First child of root should be 'Operation 20'");
    }

    @Test
    void testMaterialUpdate() {
        // Update material quantity in the tree
        boolean updateSuccess = TreeUpdater.updateItemQuantity(root, 1006, 10);

        // Assert the update was successful
        assertTrue(updateSuccess, "Material update should be successful");

        // Verify the material quantity was updated
        TreeNode materialNode = findMaterialNode(root, 1006);
        assertNotNull(materialNode, "Material node should exist");
        assertEquals(10, materialNode.getQuantity(), "Material quantity should be updated to 10");
    }

    @Test
    void testUpdateNonExistentMaterial() {
        // Attempt to update a non-existent material
        boolean updateSuccess = TreeUpdater.updateItemQuantity(root, 9999, 5);

        // Assert the update failed
        assertFalse(updateSuccess, "Updating a non-existent material should fail");
    }

    private TreeNode findMaterialNode(TreeNode node, int materialId) {
        if (node == null) return null;

        if (node.getName().startsWith("Item") && node.getName().contains(String.valueOf(materialId))) {
            return node;
        }

        for (TreeNode child : node.getChildren()) {
            TreeNode found = findMaterialNode(child, materialId);
            if (found != null) return found;
        }

        return null;
    }
}