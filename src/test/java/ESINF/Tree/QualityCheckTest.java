package ESINF.Tree;

import ESINF.domain.QualityCheck;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

public class QualityCheckTest {

    private QualityCheckManager qualityCheckManager;
    private TreeNode root;
    private BinaryTreeNode broot;

    @BeforeEach
    public void setUp() {
        qualityCheckManager = new QualityCheckManager();
        root = new TreeNode("Root", 1);
        broot = new BinaryTreeNode("Root", 1);
    }

    @Test
    public void testAssignQualityChecks() {
        TreeNode operationNode = new TreeNode("Operation 1", 1);
        root.addChild(operationNode);

        qualityCheckManager.assignQualityChecks(root, 0);

        assertNotNull(operationNode.getQualityCheck());
        assertEquals("Operation 1", operationNode.getQualityCheck().getDescription());
        assertEquals(1, operationNode.getQualityCheck().getPriority());
    }

    @Test
    public void testAssignBinaryQualityChecks() {
        BinaryTreeNode operationNode = new BinaryTreeNode("Operation 1", 1);
        broot.setLeft(operationNode);

        qualityCheckManager.assignBinaryQualityChecks(broot, 0);

        assertNotNull(operationNode.getQualityCheck());
        assertEquals("Operation 1", operationNode.getQualityCheck().getDescription());
        assertEquals(1, operationNode.getQualityCheck().getPriority());
    }

    @Test
    public void testAddQualityCheck() {
        QualityCheck qualityCheck = new QualityCheck("Operation 1", 1);
        qualityCheckManager.addQualityCheck(qualityCheck.getDescription(), qualityCheck.getPriority());

        PriorityQueue<QualityCheck> queue = new PriorityQueue<>(qualityCheckManager.qualityCheckQueue);
        assertEquals(1, queue.size());
        assertEquals(qualityCheck, queue.poll());
    }

    @Test
    public void testPerformNextQualityCheck() {
        QualityCheck qualityCheck1 = new QualityCheck("Operation 1", 1);
        QualityCheck qualityCheck2 = new QualityCheck("Operation 2", 2);
        qualityCheckManager.addQualityCheck(qualityCheck1.getDescription(), qualityCheck1.getPriority());
        qualityCheckManager.addQualityCheck(qualityCheck2.getDescription(), qualityCheck2.getPriority());

        QualityCheck nextCheck = qualityCheckManager.performNextQualityCheck();
        assertEquals(qualityCheck1, nextCheck);

        nextCheck = qualityCheckManager.performNextQualityCheck();
        assertEquals(qualityCheck2, nextCheck);
    }

    @Test
    public void testViewQualityChecks() {
        QualityCheck qualityCheck1 = new QualityCheck("Operation 1", 1);
        QualityCheck qualityCheck2 = new QualityCheck("Operation 2", 2);
        qualityCheckManager.addQualityCheck(qualityCheck1.getDescription(), qualityCheck1.getPriority());
        qualityCheckManager.addQualityCheck(qualityCheck2.getDescription(), qualityCheck2.getPriority());

        PriorityQueue<QualityCheck> queue = new PriorityQueue<>(qualityCheckManager.qualityCheckQueue);
        assertEquals(2, queue.size());
        assertEquals(qualityCheck1, queue.poll());
        assertEquals(qualityCheck2, queue.poll());
    }

    @Test
    public void testCheckQualityChecks() {
        TreeNode operationNode = new TreeNode("Operation 1", 1);
        root.addChild(operationNode);
        qualityCheckManager.assignQualityChecks(root, 0);

        assertDoesNotThrow(() -> qualityCheckManager.checkQualityChecks(root));
    }
}