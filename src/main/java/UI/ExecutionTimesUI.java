package UI;

import ESINF.controller.SimulatorController;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class ExecutionTimesUI implements Runnable {
    private SimulatorController controller;

    public ExecutionTimesUI(SimulatorController controller) {
        this.controller = controller;
    }

    @Override
    public void run() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("=====================================");
            System.out.println("     EXECUTION TIMES CALCULATOR      ");
            System.out.println("=====================================");
            System.out.print("Enter the path for the items file: ");
            String itemsPath = scanner.nextLine();
            System.out.print("Enter the path for the workstations file: ");
            String workstationsPath = scanner.nextLine();
            System.out.println("=====================================");

            controller.processItems(itemsPath, workstationsPath);
            controller. calculateExecutionTimesByOperation();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}