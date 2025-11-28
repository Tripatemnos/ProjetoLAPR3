package ESINF.Tree2;

import ESINF.domain.BOO2;
import ESINF.domain.Item2;
import ESINF.domain.Operation2;

import java.util.*;

public class TreeBuilder {
    private TreeNode2<String> root;
    private Map<Integer, String> itemNames;
    private Map<Integer, String> operationNames;
    private Map<Integer, BOO2> booMap;

    public TreeBuilder(String rootData) {
        this.root = new TreeNode2<>(rootData);
        this.itemNames = new HashMap<>();
        this.operationNames = new HashMap<>();
        this.booMap = new HashMap<>();
    }

    public TreeNode2<String> getRoot() {
        return root;
    }

    public TreeNode2<String> buildTreeFromBOO2(List<BOO2> booList) {
        for (BOO2 boo : booList) {
            booMap.put(boo.getOperation().getOperationId(), boo);
            itemNames.put(boo.getItemID().getItemId(), boo.getItemID().getItemName());
            operationNames.put(boo.getOperation().getOperationId(), boo.getOperation().getOperationName());
        }

        Set<Integer> referencedItems = new HashSet<>();
        for (BOO2 boo : booList) {
            for (Item2 item : boo.getItens()) {
                referencedItems.add(item.getItemId());
            }
        }

        BOO2 firstRootOperation = booList.stream()
                .filter(boo -> !referencedItems.contains(boo.getItemID().getItemId()))
                .findFirst()
                .orElse(null);

        if (firstRootOperation != null) {
            TreeNode2<String> operationNode = new TreeNode2<>(firstRootOperation.getOperation().getOperationName() + " -qt: " + firstRootOperation.getOperation().getQuantity() + " --- " + firstRootOperation.getItemID().getItemName() + " -qt: " + firstRootOperation.getItemID().getQuantity());
            buildSubTree(operationNode, booMap, firstRootOperation);
            root.addChild(operationNode);
        }
        return root;
    }

    private void buildSubTree(TreeNode2<String> parentNode, Map<Integer, BOO2> booMap, BOO2 currentBOO) {
        List<Item2> nextItems = currentBOO.getItens();

        for (Item2 item : nextItems) {
            TreeNode2<String> itemNode = new TreeNode2<>(item.getItemName() + " -qt: " + item.getQuantity());
            parentNode.addChild(itemNode);

            if (booMap.containsKey(item.getItemId())) {
                BOO2 nextOperationBOO = booMap.get(item.getItemId());
                buildSubTree(itemNode, booMap, nextOperationBOO);
            }
        }

        List<Operation2> operations = currentBOO.getOperations();

        for (Operation2 operation : operations) {
            if (booMap.containsKey(operation.getOperationId())) {
                BOO2 dependentBOO = booMap.get(operation.getOperationId());
                TreeNode2<String> operationNode = new TreeNode2<>(operation.getOperationName() + " -qt: " + operation.getQuantity() + " --- " + dependentBOO.getItemID().getItemName() + " -qt: " + dependentBOO.getItemID().getQuantity());
                parentNode.addChild(operationNode);

                buildSubTree(operationNode, booMap, dependentBOO);
            }
        }
    }

    public static void printTree(TreeNode2<String> node, String prefix, boolean isLastChild, Map<Integer, BOO2> booMap, Map<Integer, String> itemNames, Map<Integer, String> operationNames) {
        if (node == null) return;

        String prefixToUse = isLastChild ? "└── " : "├── ";
        String nodeName = node.data;
        String displayName = nodeName;

        if (nodeName.startsWith("Operation")) {
            try {
                String operationIdStr = nodeName.replace("Operation ", "").trim();
                if (!operationIdStr.isEmpty()) {
                    int operationId = Integer.parseInt(operationIdStr);
                    displayName = "Operation " + operationId + " -- " + operationNames.getOrDefault(operationId, "unknown") + " -qt: " + node.data;
                    // Find the associated item
                    BOO2 boo = booMap.get(operationId);
                    if (boo != null) {
                        int itemId = boo.getItemID().getItemId();
                        double itemQuantity = boo.getItemID().getQuantity();
                        displayName += " --- Item " + itemId + " - " + itemNames.getOrDefault(itemId, "unknown") + " -qt: " + itemQuantity;
                    }
                }
            } catch (NumberFormatException e) {
                System.err.println("Error parsing operation ID: " + nodeName);
            }
        } else if (nodeName.startsWith("Item")) {
            try {
                String itemIdStr = nodeName.replace("Item ", "").trim();
                if (!itemIdStr.isEmpty()) {
                    int itemId = Integer.parseInt(itemIdStr);
                    BOO2 boo = booMap.get(itemId);
                    if (boo != null) {
                        displayName = "Item " + itemId + " -- " + itemNames.getOrDefault(itemId, "unknown") + " -qt: " + node.data;
                        for (int i = 0; i < boo.getItens().size(); i++) {
                            int nextItemId = boo.getItens().get(i).getItemId();
                            double nextItemQuantity = boo.getItens().get(i).getQuantity();
                            displayName += " --- Item " + nextItemId + " - " + itemNames.getOrDefault(nextItemId, "unknown") + " -- qt: " + String.format("%.3f", nextItemQuantity);
                        }
                    } else {
                        displayName = "Item " + itemId + " -- " + itemNames.getOrDefault(itemId, "unknown") + " -qt: " + node.data;
                    }
                }
            } catch (NumberFormatException e) {
                System.err.println("Error parsing item ID: " + nodeName);
            }
        }

        System.out.println(prefix + prefixToUse + displayName);

        for (int i = 0; i < node.children.size(); i++) {
            boolean isLast = i == node.children.size() - 1;
            printTree(node.children.get(i), prefix + (isLastChild ? "    " : "│   "), isLast, booMap, itemNames, operationNames);
        }
    }

    public Map<Integer, BOO2> getBooMap() {
        return booMap;
    }

    public Map<Integer, String> getItemNames() {
        return itemNames;
    }

    public Map<Integer, String> getOperationNames() {
        return operationNames;
    }
}