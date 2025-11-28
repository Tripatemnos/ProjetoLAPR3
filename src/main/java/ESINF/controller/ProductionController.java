package ESINF.controller;

import ESINF.Tree.OperationTreeBuilder;
import ESINF.Tree.TreeNode;
import ESINF.simulator.Simulator;
import ESINF.tools.GraphGenerator;

import java.io.FileNotFoundException;

public class ProductionController {
    private static final String pathItems = "src/main/java/resources/ESINF/items.csv";
    private static final String pathBOO = "src/main/java/resources/ESINF/boo_v2.csv";
    private static final String pathWorkstations = "src/main/java/resources/ESINF/workstations.csv";

    public void simulateProduction(TreeNode root) throws FileNotFoundException {
        Simulator simulator = new Simulator(pathItems, pathWorkstations);
        simulator.simulateProduction((root));
    }

    public void generateGraphs() throws FileNotFoundException {
        GraphGenerator graphGenerator = new GraphGenerator(pathItems, pathBOO);
        graphGenerator.getItemsGraphs();
        graphGenerator.getOperationsGraphs();
    }
}