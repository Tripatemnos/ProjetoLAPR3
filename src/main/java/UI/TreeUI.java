package UI;

import ESINF.Tree.*;
import ESINF.controller.ProductionController;
import ESINF.controller.QualityCheckController;
import ESINF.controller.TreeController;
import ESINF.Graph.GraphBuilder;
import ESINF.domain.BOO;
import UI.utils.Utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class TreeUI implements Runnable {
    private TreeController treeController;
    private ProductionController productionController;
    private QualityCheckController qualityCheckController;

    public TreeUI() {
        this.treeController = new TreeController();
        this.productionController = new ProductionController();
        this.qualityCheckController = new QualityCheckController();
    }

    @Override
    public void run() {
        try {
            treeController.initializeTree();
            TreeNode root = treeController.getRoot();
            TreeNode rootBOM = treeController.getRootBOM();
            Map<Integer, BOO> booMap = treeController.getBooMap();

            List<MenuItem> options = new ArrayList<>();
            options.add(new MenuItem("View Production Tree", () -> OperationTreeBuilder.printTree(root, "", true, booMap)));
            options.add(new MenuItem("Update Item Quantity", () -> updateItemQuantity(root)));
            options.add(new MenuItem("Calculate Total Quantity and Time", () -> calculateTotalQuantityAndTime(root)));
            options.add(new MenuItem("Simulate Production", () -> simulateProduction(root)));
            options.add(new MenuItem("Generate BOO Image", () -> generateBOOSVGImage(root)));
            options.add(new MenuItem("Generate BOM Image", () -> generateBOMSVGImage(rootBOM)));
            options.add(new MenuItem("Apply Quality Checks", new QualityCheckUI(qualityCheckController)));
            options.add(new MenuItem("Search Node", this::searchNode));
            options.add(new MenuItem("Build Items By Quantity BST", this::buildItemsByQuantity));
            options.add(new MenuItem("Display Items By Quantity", this::displayItemsByQuantity));
            options.add(new MenuItem("Exit", () -> System.out.println("Exiting...")));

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
        } catch (FileNotFoundException e) {
            System.err.println("Error: BOO file not found. Ensure the path is correct.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }


    private void updateItemQuantity(TreeNode root) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter Item ID to Update: ");
        int itemID = scanner.nextInt();
        System.out.print("Enter New Quantity: ");
        double newQuantity = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        boolean success = TreeUpdater.updateItemQuantity(root, itemID, newQuantity);
        if (!success) {
            System.out.println("Item with ID " + itemID + " not found.");
        } else {
            System.out.println("Item updated successfully!");
        }
    }

    private void calculateTotalQuantityAndTime(TreeNode root) {
        ProductionCalculator calculator = new ProductionCalculator();
        calculator.calculate(root);
        displayResults(calculator);
    }

    private void simulateProduction(TreeNode root) {
        try {
            productionController.simulateProduction(root);
            generateGraphs(); // Generate graphs after simulating production
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found. Ensure the paths are correct.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private void displayResults(ProductionCalculator calculator) {
        System.out.println("Total Quantities per Material:");
        for (Map.Entry<String, Double> entry : calculator.getMaterialQuantities().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nTotal Times per Operation:");
        for (Map.Entry<String, Double> entry : calculator.getOperationTimes().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " units");
        }
    }

    private void generateGraphs() {
        try {
            productionController.generateGraphs();
            System.out.println("Graphs generated successfully!");
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found. Ensure the paths are correct.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred while generating graphs: " + e.getMessage());
        }
    }

    private void generateBOMSVGImage(TreeNode root) {
        try {
            String outputPath = "output/BOMtree.svg";
            GraphBuilder.generateBOMSVGFromTree(root, outputPath);
            System.out.println("SVG image generated successfully at " + outputPath);
        } catch (IOException e) {
            System.err.println("An error occurred while generating the SVG image: " + e.getMessage());
        }
    }

    private void generateBOOSVGImage(TreeNode root) {
        try {
            String outputPath = "output/BOOtree.svg";
            GraphBuilder.generateBOOSVGFromTree(root, outputPath);
            System.out.println("SVG image generated successfully at " + outputPath);
        } catch (IOException e) {
            System.err.println("An error occurred while generating the SVG image: " + e.getMessage());
        }
    }

    private void searchNode() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter search query (operation or item): ");
        String searchQuery = scanner.nextLine();
        treeController.searchNode(searchQuery);
    }

    private void buildItemsByQuantity() {
        ItemsByQuantityBSTBuilder.buildBST(OperationTreeBuilder.itemsByName.values());
        System.out.println("Items By Quantify BST Built.");
    }

    private void displayItemsByQuantity() {
        if (ItemsByQuantityBSTBuilder.itemsByQuantityBST == null) {
            System.out.println("Please build the Items By Quantity BST first");
            return;
        }

        String order = (String) Utils.showAndSelectOne(List.of("Ascending", "Descending"), "Select display order");
        if (order == null)
            return;

        ItemsByQuantityBSTBuilder.displayBST(order);
    }
}