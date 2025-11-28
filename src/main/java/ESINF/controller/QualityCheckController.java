package ESINF.controller;

import ESINF.Tree.BinaryTreeNode;
import ESINF.Tree.OperationTreeBuilder;
import ESINF.Tree.QualityCheckManager;
import ESINF.Tree.TreeNode;
import ESINF.domain.BOO;
import ESINF.tools.Import;

import java.io.FileNotFoundException;
import java.util.List;

public class QualityCheckController {

    private String pathBOO = "src/main/java/resources/ESINF/boo_v2.csv";
    private TreeNode root;
    private BinaryTreeNode binaryRoot;
    private QualityCheckManager qualityCheckManager;

    public QualityCheckController() {
        qualityCheckManager = new QualityCheckManager();
    }

    public void assignQualityChecks() throws FileNotFoundException {
        List<BOO> booList = Import.importBOO(pathBOO);
        root = OperationTreeBuilder.buildTreeFromOperations(booList);
        qualityCheckManager.assignQualityChecks(root, 0);
    }

    public void checkQualityChecks() {
        qualityCheckManager.checkQualityChecks(root);
    }

    public void viewQualityChecks() {
        qualityCheckManager.viewQualityChecks();
    }

    public void performNextQualityCheck() {
        qualityCheckManager.performNextQualityCheck();
    }

    public void assignBinaryQualityChecks() throws FileNotFoundException {
        List<BOO> booList = Import.importBOO(pathBOO);
        root = OperationTreeBuilder.buildTreeFromOperations(booList);
        binaryRoot = OperationTreeBuilder.convertToBinaryTree(root);
        qualityCheckManager.assignBinaryQualityChecks(binaryRoot, 0);
        OperationTreeBuilder.printBinaryTree(binaryRoot, "", true);
    }

    public void displayCriticalPath() {
        qualityCheckManager.displayCriticalPath();
    }

    public void viewCriticalPathInSequence() {
        qualityCheckManager.viewCriticalPathInSequence(binaryRoot);
    }
}