package ESINF.controller;

import ESINF.tools.GraphGenerator;

import java.io.FileNotFoundException;

/**
 * Controller responsible for managing the graph generation process using the {@link GraphGenerator}.
 */
public class GraphGeneratorController {
    /**
     * Instance of {@link GraphGenerator} used to generate graphs.
     */
    private GraphGenerator graphGenerator;

    /**
     * Constructs a new GraphGeneratorController.
     */
    public GraphGeneratorController() {
    }

    /**
     * Generates a graph based on the data specified in the provided file paths.
     *
     * @param pathItems the file path of the items data source used to generate the graph.
     * @param pathBOOs the file path of the BOOs data source used to generate the graph.
     * @throws FileNotFoundException if the file specified by {@code pathItems} or {@code pathBOOs} is not found.
     */
    public void generateGraph(String pathItems, String pathBOOs) throws FileNotFoundException {
        this.graphGenerator = new GraphGenerator(pathItems, pathBOOs);
        graphGenerator.getItemsGraphs();
        graphGenerator.getOperationsGraphs();
    }
}