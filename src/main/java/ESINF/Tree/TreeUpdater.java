package ESINF.Tree;

public class TreeUpdater {

    /**
     * Updates the quantity of a material in the production tree.
     *
     * @param root The root node of the production tree
     * @param itemID The ID of the material to update
     * @param newQuantity The new quantity to set
     * @return True if the update was successful, false otherwise
     */
    public static boolean updateItemQuantity(TreeNode root, int itemID, double newQuantity) {

        // Traverse the tree to find the material node
        TreeNode materialNode = findItemNode(root, itemID);

        if (materialNode != null) {
            // Update the quantity
            System.out.println("Updating Item " + itemID + " to new quantity: " + newQuantity);
            materialNode.setQuantity(newQuantity);

            return true;
        }

        System.out.println("Item with ID " + itemID + " not found in the tree.");
        return false;
    }

    /**
     * Recursively traverses the tree to find the material node with the specified ID.
     *
     * @param node The current node
     * @param itemID The ID of the material to find
     * @return The material node, or null if not found
     */
    private static TreeNode findItemNode(TreeNode node, int itemID) {
        if (node == null) return null;

        if (node.getName().startsWith("Item") && node.getName().contains(String.valueOf(itemID))) {
            return node;
        }

        for (TreeNode child : node.getChildren()) {
            TreeNode found = findItemNode(child, itemID);
            if (found != null) return found;
        }
        return null;
    }

}
