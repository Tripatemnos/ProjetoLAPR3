package ESINF.Tree;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The type Production calculator.
 */
public class ProductionCalculator {

    private Map<String, Double> materialQuantities;
    private Map<String, Double> operationTimes;

    /**
     * Instantiates a new Production calculator.
     */
    public ProductionCalculator() {
        this.materialQuantities = new HashMap<>();
        this.operationTimes = new HashMap<>();
    }

    /**
     * Calculate.
     *
     * @param root the root
     */
    public void calculate(TreeNode root) {
        traverseTree(root);
    }

    private void traverseTree(TreeNode node) {
        if (node == null) return;

        if (node.getName().startsWith("Item")) {
            materialQuantities.merge(node.getName(), node.getQuantity(), Double::sum);
        } else if (node.getName().startsWith("Operation")) {
            operationTimes.merge(node.getName(), node.getQuantity(), Double::sum);
        }

        for (TreeNode child : node.getChildren()) {
            traverseTree(child);
        }
    }

    /**
     * Display results.
     */

    public Map<String, Double> getMaterialQuantities() {
        return materialQuantities;
    }

    public Map<String, Double> getOperationTimes() {
        return operationTimes;
    }
}