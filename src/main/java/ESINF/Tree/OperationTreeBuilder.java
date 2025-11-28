package ESINF.Tree;

import ESINF.Graph.map.MapGraph;
import ESINF.domain.*;
import org.apache.commons.lang3.tuple.Pair;

import java.util.*;

public class OperationTreeBuilder {
    public static Map<Integer, String> operationNames = new HashMap<>();
    public static Map<Integer, String> itemNames = new HashMap<>();
    public static Map<List<Double>, Integer> itemQuantities = new HashMap<List<Double>, Integer>();
    public static Map<Integer, ItemDetails> itemsById = new HashMap<>();
    public static Map<String, ItemDetails> itemsByName = new HashMap<>();
    public static Map<Integer, OperationDetails> operationsById = new HashMap<>();
    public static Map<String, OperationDetails> operationsByName = new HashMap<>();


    public static void loadOperationNames(List<Operation> operations) {
        for (Operation operation : operations) {
            operationNames.put(operation.getOperationId(), operation.getOperationName());
        }
    }

    public static void loadItemNames(List<Item> items) {
        for (Item item : items) {
            itemNames.put(item.getItemId(), item.getItemName());
        }
    }

    public static TreeNode buildTreeFromOperations(List<BOO> booList) {
        Map<Integer, BOO> booMap = new HashMap<>();
        for (BOO boo : booList) {
            booMap.put(boo.getOperationId(), boo);
        }

        Set<Integer> referencedItems = new HashSet<>();
        for (BOO boo : booList) {
            referencedItems.addAll(boo.getNextItemID());
        }

        TreeNode root = new TreeNode("Root", 1);

        // Find the first root operation
        BOO firstRootOperation = booList.stream()
                .filter(boo -> !referencedItems.contains(boo.getItemID()))
                .findFirst()
                .orElse(null);

        if (firstRootOperation != null) {
            TreeNode operationNode = new TreeNode("Operation " + firstRootOperation.getOperationId(), firstRootOperation.getItemQuantity());
            buildSubTree(operationNode, booMap, firstRootOperation);
            root.addChild(operationNode);
        }

        return root;
    }

    private static void buildSubTree(TreeNode parentNode, Map<Integer, BOO> booMap, BOO currentBOO) {
        List<Integer> nextItems = currentBOO.getNextItemID();
        List<Double> nextItemQuantities = currentBOO.getNextItemQuantity();

        for (int i = 0; i < nextItems.size(); i++) {
            int nextItemId = nextItems.get(i);
            double nextItemQuantity = nextItemQuantities.get(i);

            TreeNode itemNode = new TreeNode("Item " + nextItemId, nextItemQuantity);
            parentNode.addChild(itemNode);

            if (booMap.containsKey(nextItemId)) {
                BOO nextOperationBOO = booMap.get(nextItemId);
                buildSubTree(itemNode, booMap, nextOperationBOO);
            }
        }

        List<Integer> operations = currentBOO.getOperation();
        List<Integer> operationQuantities = currentBOO.getOperationQuantity();

        for (int i = 0; i < operations.size(); i++) {
            int operationId = operations.get(i);
            int operationQuantity = operationQuantities.get(i);

            if (booMap.containsKey(operationId)) {
                BOO dependentBOO = booMap.get(operationId);
                TreeNode operationNode = new TreeNode("Operation " + operationId, operationQuantity);
                parentNode.addChild(operationNode);

                buildSubTree(operationNode, booMap, dependentBOO);
            }
        }
    }

    public static void printTree(TreeNode node, String prefix, boolean isLastChild, Map<Integer, BOO> booMap) {
        if (node == null) return;

        String prefixToUse = isLastChild ? "└── " : "├── ";
        String nodeName = node.getName();
        String displayName = nodeName;

        if (nodeName.startsWith("Operation")) {
            try {
                int operationId = Integer.parseInt(nodeName.replace("Operation ", ""));
                displayName = "Operation " + operationId + " -- " + operationNames.getOrDefault(operationId, "unknown") + " -qt: " + node.getQuantity();
                // Find the associated item
                BOO boo = booMap.get(operationId);
                if (boo != null) {
                    int itemId = boo.getItemID();
                    int itemQuantity = boo.getItemQuantity();
                    displayName += " --- Item " + itemId + " - " + itemNames.getOrDefault(itemId, "unknown") + " -qt: " + itemQuantity;
                }
            } catch (NumberFormatException e) {
                System.err.println("Error parsing operation ID: " + nodeName);
            }
        } else if (nodeName.startsWith("Item")) {
            try {
                int itemId = Integer.parseInt(nodeName.replace("Item ", ""));
                BOO boo = booMap.get(itemId);
                if (boo != null) {
                    displayName = "Item " + itemId + " -- " + itemNames.getOrDefault(itemId, "unknown") + " -qt: " + node.getQuantity();
                    for (int i = 0; i < boo.getNextItemID().size(); i++) {
                        int nextItemId = boo.getNextItemID().get(i);
                        double nextItemQuantity = boo.getNextItemQuantity().get(i);
                        displayName += " --- Item " + nextItemId + " - " + itemNames.getOrDefault(nextItemId, "unknown") + " -- qt: " + String.format("%.3f", nextItemQuantity);
                    }
                } else {
                    displayName = "Item " + itemId + " -- " + itemNames.getOrDefault(itemId, "unknown") + " -qt: " + node.getQuantity();
                }
            } catch (NumberFormatException e) {
                System.err.println("Error parsing item ID: " + nodeName);
            }
        }

        System.out.println(prefix + prefixToUse + displayName);

        for (int i = 0; i < node.getChildren().size(); i++) {
            boolean isLast = i == node.getChildren().size() - 1;
            printTree(node.getChildren().get(i), prefix + (isLastChild ? "    " : "│   "), isLast, booMap);
        }
    }


    public static void buildSearchMaps(TreeNode root, Map<Integer, BOO> booMap) {
        itemsById = new HashMap<>();
        itemsByName = new HashMap<>();
        operationsById = new HashMap<>();
        operationsByName =new HashMap<>();

        if (root == null){
            System.out.println("Invalid input. Root node is null/empty.");
            return;
        }

        Queue<SearchNode> queue = new LinkedList<>();
        queue.add(new SearchNode(root, null));

        boolean found = false;

        while (!queue.isEmpty()) {
            SearchNode searchNode = queue.poll();
            TreeNode currentNode = searchNode.getNode();
            String nodeName = currentNode.getName();
            Operation parentOperation = null;
            if (nodeName.startsWith("Operation")) {
                try {
                    int operationId = Integer.parseInt(nodeName.replace("Operation", "").trim());
                    String operationName = operationNames.getOrDefault(operationId, "Unknown Operation").trim();
                    Operation operation = new Operation(operationId, operationName);
                    OperationDetails operationDetails = new OperationDetails(operation, currentNode.getQuantity(), searchNode.getParent());

                    operationsById.put(operationId, operationDetails);
                    operationsByName.put(operationName, operationDetails);
                    parentOperation = operation;

                    // Find the associated item
                    BOO boo = booMap.get(operationId);
                    if (boo != null) {
                        int itemId = boo.getItemID();
                        int itemQuantity = boo.getItemQuantity();
                        String itemName = itemNames.getOrDefault(itemId, "unknown");

                        Item item = new Item(itemId, itemName);
                        ItemDetails itemDetails = new ItemDetails(item, itemQuantity, parentOperation);
                        itemsById.put(itemId, itemDetails);
                        itemsByName.put(itemName, itemDetails);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Error parsing operation ID from node name: " + nodeName);
                }
            } else if (nodeName.startsWith("Item")) {
                try {
                    int itemId = Integer.parseInt(nodeName.replace("Item", "").trim());
                    String itemName = itemNames.getOrDefault(itemId, "Unknown Item").trim();

                    Item item = new Item(itemId, itemName);
                    ItemDetails itemDetails = new ItemDetails(item, currentNode.getQuantity(), searchNode.getParent());

                    itemsById.put(itemId, itemDetails);
                    itemsByName.put(itemName, itemDetails);
                } catch (NumberFormatException e) {
                    System.err.println("Error parsing item ID from node name: " + nodeName);
                }
            } else {
                System.out.println(nodeName);
            }
            for (TreeNode node : currentNode.getChildren()){
                queue.add(new SearchNode(node, parentOperation));
            }
        }
    }

    public static void searchNode(String searchQuery) {
        if (searchQuery == null || searchQuery.isEmpty()) {
            System.out.println("Invalid input. search query is null/empty.");
            return;
        }

        // searchQuery    Operation 33     or Operation fix bolt
        if (searchQuery.startsWith("Operation")) {
            int operationId = -1;
            String search = searchQuery.replace("Operation", "").trim();
            try {
                operationId = Integer.parseInt(search);
            } catch (NumberFormatException e) {
            }
            OperationDetails operationDetails;
            if (operationId >= 0) {
                operationDetails = operationsById.get(operationId);
            } else {
                operationDetails = operationsByName.get(search);
            }

            if (operationDetails != null) {
                System.out.println("Operation ID: " + operationDetails.getOperation().getOperationId());
                System.out.println("Operation Name: " + operationDetails.getOperation().getOperationName());
                System.out.println("Operation Quantity: " + operationDetails.getQuantity());
                if (operationDetails.getParent() != null) {
                    System.out.println("Parent Operation: " + operationDetails.getParent().getOperationName());
                }
            }else {
                System.out.println("No nodes found matching the search query: " + searchQuery);
            }
        } else if (searchQuery.startsWith("Item")) {
            int itemId = -1;
            String search = searchQuery.replace("Item", "").trim();
            try {
                itemId = Integer.parseInt(search);
            } catch (NumberFormatException e) {
            }
            ItemDetails itemDetails;
            if (itemId >= 0) {
                itemDetails = itemsById.get(itemId);
            } else {
                itemDetails = itemsByName.get(search);
            }
            if (itemDetails!=null) {
                System.out.println("Item ID: " + itemDetails.getItem().getItemId());
                System.out.println("Item Name: " + itemDetails.getItem().getItemName());
                System.out.println("Item Quantity: " + itemDetails.getQuantity());
                if (itemDetails.getParent() != null) {
                    System.out.println("Parent Operation: " + itemDetails.getParent().getOperationName());
                }
            }else {
                System.out.println("No nodes found matching the search query: " + searchQuery);
            }
        }

        System.out.println("--------------------------");
    }


    public static BinaryTreeNode convertToBinaryTree(TreeNode root) {
        if (root == null) return null;

        BinaryTreeNode binaryRoot = new BinaryTreeNode(root.getName(), root.getQuantity());
        Queue<Pair<TreeNode, BinaryTreeNode>> queue = new LinkedList<>();
        queue.add(Pair.of(root, binaryRoot));

        while (!queue.isEmpty()) {
            Pair<TreeNode, BinaryTreeNode> pair = queue.poll();
            TreeNode treeNode = pair.getLeft();
            BinaryTreeNode binaryNode = pair.getRight();

            if (!treeNode.getChildren().isEmpty()) {
                TreeNode firstChild = treeNode.getChildren().get(0);
                BinaryTreeNode leftChild = new BinaryTreeNode(firstChild.getName(), firstChild.getQuantity());
                binaryNode.setLeft(leftChild);
                queue.add(Pair.of(firstChild, leftChild));

                BinaryTreeNode current = leftChild;
                for (int i = 1; i < treeNode.getChildren().size(); i++) {
                    TreeNode sibling = treeNode.getChildren().get(i);
                    BinaryTreeNode rightSibling = new BinaryTreeNode(sibling.getName(), sibling.getQuantity());
                    current.setRight(rightSibling);
                    current = rightSibling;
                    queue.add(Pair.of(sibling, rightSibling));
                }
            }
        }

        return binaryRoot;
    }

    public static void printBinaryTree(BinaryTreeNode node, String prefix, boolean isLastChild) {
        if (node == null) return;

        String prefixToUse = isLastChild ? "└── " : "├── ";
        System.out.println(prefix + prefixToUse + node.getName() + " -qt: " + node.getQuantity());

        if (node.getLeft() != null) {
            printBinaryTree(node.getLeft(), prefix + (isLastChild ? "    " : "│   "), node.getRight() == null);
        }
        if (node.getRight() != null) {
            printBinaryTree(node.getRight(), prefix + (isLastChild ? "    " : "│   "), true);
        }
    }


}