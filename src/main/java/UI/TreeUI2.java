package UI;

import ESINF.Graph.GraphBuilder2;
import ESINF.Tree2.TreeBuilder;
import ESINF.Tree2.TreeNode2;
import ESINF.controller.TreeController;
import ESINF.domain.BOO2;
import ESINF.tools.Import;
import UI.utils.Utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TreeUI2 implements Runnable {
    private final TreeController treeController;
    private TreeBuilder treeBuilder;
    public static String booPath = "src/main/java/resources/ESINF/boo_v2.csv";
    public static String operationsPath = "src/main/java/resources/ESINF/operations.csv";
    public static String itemsPath = "src/main/java/resources/ESINF/items.csv";

    public TreeUI2() {
        this.treeController = new TreeController();
    }

    @Override
    public void run() {
        try {
            displayMenu();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void displayMenu() throws FileNotFoundException {
        if (!new File(booPath).exists() || !new File(operationsPath).exists() || !new File(itemsPath).exists()) {
            throw new FileNotFoundException("One or more files not found. Please check the paths.");
        }

        List<BOO2> booList = Import.importBoo2(booPath, operationsPath, itemsPath);
        treeBuilder = new TreeBuilder("Root");
        TreeNode2<String> root = treeBuilder.buildTreeFromBOO2(booList);

        List<MenuItem> options = new ArrayList<>();
        options.add(new MenuItem("View Tree", () -> viewTreeStructure(root)));
        options.add(new MenuItem("Generate BOO Graph", () -> generateBOOGraph(root)));
        options.add(new MenuItem("Generate BOM Graph", () -> generateBOMGraph(root)));

        int option;
        do {
            System.out.println("\n\n=====================================");
            System.out.println("        PRODUCTION TREE MENU         ");
            System.out.println("=====================================");
            option = Utils.showAndSelectIndex(options, "Select an option:");

            if ((option >= 0) && (option < options.size())) {
                options.get(option).run();
            }
        } while (option != -1);
        System.out.println("=====================================");
        System.out.println("            EXITING MENU             ");
        System.out.println("=====================================");
    }

    private void viewTreeStructure(TreeNode2<String> root) {
        Map<Integer, BOO2> boo = treeBuilder.getBooMap();
        Map<Integer, String> item = treeBuilder.getItemNames();
        Map<Integer, String> operation = treeBuilder.getOperationNames();

        TreeBuilder.printTree(root, " ", true, boo, item, operation);
    }

    private void generateBOOGraph(TreeNode2<String> root) {
        try {
            String outputPath = "output/BOOtree.svg";
            GraphBuilder2.generateBOOSVGFromTree(root, outputPath, treeBuilder.getOperationNames());
            System.out.println("BOO graph generated successfully at " + outputPath);
        } catch (IOException e) {
            System.err.println("An error occurred while generating the BOO graph: " + e.getMessage());
        }
    }

    private void generateBOMGraph(TreeNode2<String> root) {
        try {
            String outputPath = "output/BOMtree.svg";
            GraphBuilder2.generateBOMSVGFromTree(root, outputPath, treeBuilder.getOperationNames());
            System.out.println("BOM graph generated successfully at " + outputPath);
        } catch (IOException e) {
            System.err.println("An error occurred while generating the BOM graph: " + e.getMessage());
        }
    }
}