package ESINF.Tree;

import ESINF.domain.BOO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class OperationTreeBuilderTest {

    private TreeNode root;
    Map<Integer, BOO> booMap;

    @BeforeEach
    void setup(){
        root = new TreeNode("Operation 1", 5);
        TreeNode item1 = new TreeNode("Item 1", 10);
        TreeNode item2 = new TreeNode("Item 2", 20);
        TreeNode operation2 = new TreeNode("Operation 2", 15);
        root.addChild(item1);
        root.addChild(item2);
        root.addChild(operation2);
        booMap = new HashMap<>();
        OperationTreeBuilder.operationNames = new HashMap<>();
        OperationTreeBuilder.operationNames.put(1, "Op One");
        OperationTreeBuilder.operationNames.put(2, "Op Two");
        OperationTreeBuilder.itemNames = new HashMap<>();
        OperationTreeBuilder.itemNames.put(1, "Item One");
        OperationTreeBuilder.itemNames.put(2, "Item Two");

    }

    @Test
    void testBuildSearchMaps() {
        OperationTreeBuilder.buildSearchMaps(root, booMap);
        assertEquals("Op One", OperationTreeBuilder.operationsById.get(1).getOperation().operationName);
        assertEquals(5, OperationTreeBuilder.operationsById.get(1).getQuantity());

        assertEquals("Item One", OperationTreeBuilder.itemsById.get(1).getItem().itemName);
        assertEquals(10, OperationTreeBuilder.itemsById.get(1).getQuantity());
    }

    @Test
    void testConvertToBinaryTree() {
        BinaryTreeNode binaryRoot = OperationTreeBuilder.convertToBinaryTree(root);
        assertNotNull(binaryRoot);
        assertEquals("Operation 1", binaryRoot.getName());
        assertEquals(5, binaryRoot.getQuantity());

        BinaryTreeNode leftChild = binaryRoot.getLeft();
        assertNotNull(leftChild);
        assertEquals("Item 1", leftChild.getName());
        assertEquals(10, leftChild.getQuantity());

        BinaryTreeNode rightSibling = leftChild.getRight();
        assertNotNull(rightSibling);
        assertEquals("Item 2", rightSibling.getName());
        assertEquals(20, rightSibling.getQuantity());

        BinaryTreeNode nextRightSibling = rightSibling.getRight();
        assertNotNull(nextRightSibling);
        assertEquals("Operation 2", nextRightSibling.getName());
        assertEquals(15, nextRightSibling.getQuantity());
    }
}
