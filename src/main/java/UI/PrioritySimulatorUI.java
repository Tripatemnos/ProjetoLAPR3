package UI;

import ESINF.controller.SimulatorController;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrioritySimulatorUI implements Runnable {
    private static final String pathItems = "src/main/java/resources/ESINF/articles.csv";
    private static final String pathWorkstations = "src/main/java/resources/ESINF/workstations.csv";

    private SimulatorController controller;

    public PrioritySimulatorUI(SimulatorController controller) {
        this.controller = controller;
    }

    @Override
    public void run() {
        try {
            List<String> options = new ArrayList<>();
            options.add("Run Simulator without file selection (using defaults)");
            options.add("Run Simulator with file selection (select documents)");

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
                controller.processItemsWithPriority(pathItems, pathWorkstations);
            } else if (option == 2) {
                // Prompt for custom paths
                System.out.println("=====================================");
                System.out.print("Enter the directory path for the items file: ");
                String itemsPath = scanner.nextLine();
                System.out.print("Enter the directory path for the workstations file: ");
                String workstationsPath = scanner.nextLine();
                System.out.println("=====================================");

                File itemsFile = new File(itemsPath);
                File workstationsFile = new File(workstationsPath);

                if (itemsFile.exists() && workstationsFile.exists()) {
                    controller.processItemsWithPriority(itemsPath, workstationsPath);
                } else {
                    System.out.println("=====================================");
                    System.out.println("One or both file paths are invalid. Please check the paths and try again.");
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
