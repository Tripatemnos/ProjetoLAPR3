package ESINF.controller;

import ESINF.Tree.OperationTreeBuilder;
import ESINF.Tree.TreeNode;
import ESINF.Tree2.TreeBuilder;
import ESINF.domain.BOO;
import ESINF.domain.BOO2;
import ESINF.domain.Item;
import ESINF.domain.Operation;
import ESINF.tools.Import;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TreeController {
    private static final String pathBOO = "src/main/java/resources/ESINF/boo_v2.csv";
    private static final String pathItems = "src/main/java/resources/ESINF/items.csv";
    private static final String pathOperations = "src/main/java/resources/ESINF/operations.csv";
    private TreeNode root;
    private TreeNode rootBOM;
    private Map<Integer, BOO> booMap;

    public void initializeTree() throws FileNotFoundException {
        List<Operation> operations = Import.importOperations(pathOperations);
        OperationTreeBuilder.loadOperationNames(operations);

        List<Item> items = Import.importItems(pathItems);
        OperationTreeBuilder.loadItemNames(items);

        List<BOO> booList = Import.importBOO(pathBOO);
        booMap = new HashMap<>();
        for (BOO boo : booList) {
            booMap.put(boo.getOperationId(), boo);
        }
        root = OperationTreeBuilder.buildTreeFromOperations(booList);
        rootBOM = OperationTreeBuilder.buildTreeFromOperations(booList); // Assuming similar method for BOM

        OperationTreeBuilder.buildSearchMaps(root, booMap);
    }

    public TreeNode getRoot() {
        return root;
    }

    public TreeNode getRootBOM() {
        return rootBOM;
    }

    public Map<Integer, BOO> getBooMap() {
        return booMap;
    }


    public void searchNode(String searchQuery) {
        if (root == null) {
            System.out.println("Error: The production tree is not initialized.");
            return;
        }
        OperationTreeBuilder.searchNode(searchQuery);
    }
}

