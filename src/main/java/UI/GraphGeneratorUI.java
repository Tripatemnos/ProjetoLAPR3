package UI;

import ESINF.controller.GraphGeneratorController;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GraphGeneratorUI implements Runnable {
    private static final String pathItems = "src/main/java/resources/ESINF/articles.csv";
    private static final String pathBOOs = "src/main/java/resources/ESINF/boo_v2.csv";

    private GraphGeneratorController controller;

    public GraphGeneratorUI(GraphGeneratorController controller) {
        this.controller = controller;
    }

    @Override
    public void run() {
        try {
            List<String> options = new ArrayList<>();
            options.add("Generate Product Structure without file selection (using default files)");
            options.add("Generate Product Structure with file selection (select documents)");

            Scanner scanner = new Scanner(System.in);
            System.out.println("=====================================");
            System.out.println("          SIMULATOR MENU            ");
            System.out.println("=====================================");
            System.out.println("Select an option:");
            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ". " + options.get(i));
            }
            System.out.println("=====================================");
            System.out.print("Enter your choice: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (option == 1) {
                // Run with default paths
                controller.generateGraph(pathItems, pathBOOs);
            } else if (option == 2) {
                // Prompt for custom paths
                System.out.println("=====================================");
                System.out.print("Enter the directory path for the items file: ");
                String itemsPath = scanner.nextLine();
                System.out.print("Enter the directory path for the BOOs file: ");
                String boosPath = scanner.nextLine();
                System.out.println("=====================================");

                File itemsFile = new File(itemsPath);
                File boosFile = new File(boosPath);

                if (itemsFile.exists() && boosFile.exists()) {
                    controller.generateGraph(itemsPath, boosPath);
                } else {
                    System.out.println("=====================================");
                    System.out.println("File path is invalid. Please check the paths and try again.");
                    System.out.println("=====================================");
                }
            } else {
                System.out.println("=====================================");
                System.out.println("Invalid option. Exiting.");
                System.out.println("=====================================");
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}