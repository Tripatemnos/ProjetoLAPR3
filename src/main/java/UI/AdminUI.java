package UI;

import ESINF.controller.GraphGeneratorController;
import ESINF.controller.SimulatorController;
import ESINF.controller.QualityCheckController;
import UI.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class AdminUI implements Runnable {
    SimulatorController controller;
    GraphGeneratorController graphController;
    QualityCheckController qualityCheckController;

    public AdminUI() {
        controller = new SimulatorController();
        graphController = new GraphGeneratorController();
        qualityCheckController = new QualityCheckController();
    }

    public void run() {
        List<MenuItem> options = new ArrayList<>();

        options.add(new MenuItem("Run Simulator (Without Priority)", new SimulatorUI(controller)));
        options.add(new MenuItem("Run Simulator (With Priority)", new PrioritySimulatorUI(controller)));
        options.add(new MenuItem("Generate the Product Structure", new GraphGeneratorUI(graphController)));
        options.add(new MenuItem("View Data", new ViewDataUI(controller)));
        options.add(new MenuItem("View Tree", new TreeUI()));
        options.add(new MenuItem("View Tree2", new TreeUI2()));
        options.add(new MenuItem("Graph Menu", new GraphUI()));

        int option;
        do {
            System.out.println("\n\n=====================================");
            System.out.println("             ADMIN MENU              ");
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
}