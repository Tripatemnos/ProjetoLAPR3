package ESINF.Tree;

import ESINF.domain.QualityCheck;

import java.util.PriorityQueue;

public class QualityCheckManager {
    PriorityQueue<QualityCheck> qualityCheckQueue;

    public QualityCheckManager() {
        qualityCheckQueue = new PriorityQueue<>();
    }

    public void assignQualityChecks(TreeNode node, int depth) {
        if (node == null) return;

        if (node.getName().startsWith("Operation")) {
            QualityCheck qualityCheck = new QualityCheck(node.getName(), depth);
            node.setQualityCheck(qualityCheck);
            addQualityCheck(qualityCheck.getDescription(), qualityCheck.getPriority());
        }

        for (TreeNode child : node.getChildren()) {
            assignQualityChecks(child, depth + 1);
        }
    }
    public void assignBinaryQualityChecks(BinaryTreeNode node, int depth) {
        if (node == null) return;

        if (node.getName().startsWith("Operation")) {
            QualityCheck qualityCheck = new QualityCheck(node.getName(), depth);
            node.setQualityCheck(qualityCheck);
            addQualityCheck(qualityCheck.getDescription(), qualityCheck.getPriority());
        }

        assignBinaryQualityChecks(node.getLeft(), depth + 1);
        assignBinaryQualityChecks(node.getRight(), depth + 1);
    }

    public void displayCriticalPath() {
        PriorityQueue<QualityCheck> tempQueue = new PriorityQueue<>(qualityCheckQueue);
        System.out.println("Critical Path Operations:");
        while (!tempQueue.isEmpty()) {
            QualityCheck qc = tempQueue.poll();
            System.out.println("Operation: " + qc.getDescription() + ", Priority: " + qc.getPriority());
        }
    }

    public void viewCriticalPathInSequence(BinaryTreeNode root) {
        viewCriticalPathInSequence(root, "", 0);
    }

    private void viewCriticalPathInSequence(BinaryTreeNode root, String prefix, int depth) {
        if (root == null) return;

        String prefixToUse = depth == 0 ? "" : (depth == 1 ? "└── " : "│   ".repeat(depth - 1) + "└── ");
        System.out.println(prefix + prefixToUse + "Operation: " + root.getName() +
                (root.getQualityCheck() != null ? ", Priority: " + root.getQualityCheck().getPriority() : ""));

        if (root.getLeft() != null) {
            viewCriticalPathInSequence(root.getLeft(), prefix + (depth == 0 ? "" : "│   "), depth + 1);
        }
        if (root.getRight() != null) {
            viewCriticalPathInSequence(root.getRight(), prefix + (depth == 0 ? "" : "│   "), depth + 1);
        }
    }

    public void checkQualityChecks(TreeNode node) {
        if (node == null) return;

        if (node.getQualityCheck() != null) {
            System.out.println("=====================================");
            System.out.println("Node: " + node.getName());
            System.out.println("Quality Check - Priority: " + node.getQualityCheck().getPriority());
            System.out.println("=====================================");
        } else {
            System.out.println("=====================================");
            System.out.println("Node: " + node.getName());
            System.out.println("No Quality Check assigned.");
            System.out.println("=====================================");
        }

        for (TreeNode child : node.getChildren()) {
            checkQualityChecks(child);
        }
    }

    public void addQualityCheck(String description, int priority) {
        QualityCheck qualityCheck = new QualityCheck(description, priority);
        qualityCheckQueue.add(qualityCheck);
    }

    public QualityCheck performNextQualityCheck() {
        QualityCheck qc = qualityCheckQueue.poll();
        System.out.println("Removed Quality Check:");
        System.out.println("Description: " + qc.getDescription());
        System.out.println("Priority: " + qc.getPriority());
        viewQualityChecks();
        return qc;
    }
    public void viewQualityChecks() {
        PriorityQueue<QualityCheck> tempQueue = new PriorityQueue<>(qualityCheckQueue);
        System.out.println("=====================================");
        System.out.println("         QUALITY CHECKS LIST         ");
        System.out.println("=====================================");
        while (!tempQueue.isEmpty()) {
            QualityCheck qc = tempQueue.poll();
            System.out.println("Description: " + qc.getDescription());
            System.out.println("Priority: " + qc.getPriority());
            System.out.println("-------------------------------------");
        }
        System.out.println("=====================================");
    }

}