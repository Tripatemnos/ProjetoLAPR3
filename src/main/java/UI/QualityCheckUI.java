package UI;
import ESINF.controller.QualityCheckController;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QualityCheckUI implements Runnable {
    private QualityCheckController controller;

    public QualityCheckUI(QualityCheckController controller) {
        this.controller = controller;
    }

    @Override
    public void run() {
        try {
            List<String> options = new ArrayList<>();
            options.add("Assign Quality Checks to the Production Tree Operations");
            options.add("View Quality Checks");
            options.add("Perform Quality Checks using Priority Queue");
            options.add("Perform operations one at a time from highest to lowest priority.");
            options.add("Assign Quality Checks to the Binary Tree Operations");
            options.add("Display Critical Path");
            options.add("View Critical Path in Sequence");
            options.add("Exit");

            Scanner scanner = new Scanner(System.in);

            while (true) {
            System.out.println("=====================================");
            System.out.println("         QUALITY CHECK MENU          ");
            System.out.println("=====================================");
            System.out.println("Select an option:");
            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ". " + options.get(i));
            }
            System.out.println("=====================================");
            System.out.print("Enter your choice: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                controller.assignQualityChecks();
            } else if (option == 2) {
                controller.checkQualityChecks();
            } else if (option == 3) {
                controller.viewQualityChecks();
            } else if (option == 4) {
                controller.performNextQualityCheck();
            } else if (option == 5) {
                controller.assignBinaryQualityChecks();
            } else if (option == 6) {
                controller.displayCriticalPath();
            } else if (option == 7) {
                controller.viewCriticalPathInSequence();
            } else if (option == 8) {
                System.out.println("=====================================");
                System.out.println("Exiting.");
                break;
            }
            else {
                System.out.println("=====================================");
                System.out.println("Invalid option. Exiting.");
                break;
            }
        }
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}

