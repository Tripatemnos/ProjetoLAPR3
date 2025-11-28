package UI;

import ESINF.controller.GraphGeneratorController;
import ESINF.controller.SimulatorController;
import UI.utils.Utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ViewDataUI implements Runnable {
    private static final String pathItems = "src/main/java/resources/ESINF/articles.csv";
    private static final String pathWorkstations = "src/main/java/resources/ESINF/workstations.csv";
    SimulatorController controller;

    public ViewDataUI(SimulatorController controller) {
        this.controller = controller;
    }

    public void run() {
        try {
            List<String> options = new ArrayList<>();
            options.add(" Calculate execution time By operation");
            options.add(" Present a list of machines with total time of operation");
            options.add(" Present average execution times per operation");
            options.add("Display machine flow dependencies");


            Scanner scanner = new Scanner(System.in);
            System.out.println("=====================================");
            System.out.println("          VIEW DATA MENU            ");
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
                // Initialize simulator and calculate execution times
                controller.processItems(pathItems, pathWorkstations);
                controller.calculateExecutionTimesByOperation();
            } else if (option == 2) {
                controller.processItems(pathItems, pathWorkstations);
                controller.presentWorkstationOperationTimes();
            }else if (option == 3) {
                controller.processItems(pathItems, pathWorkstations);
                controller.presentAverageTimes();
            } else if (option == 4) {
                controller.processItems(pathItems, pathWorkstations);
                controller.displayMachineFlowDependencies();
            }else {
                System.out.println("=====================================");
                System.out.println("Invalid option. Exiting.");
                System.out.println("=====================================");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}