package ESINF.controller;

import ESINF.simulator.Simulator;

import java.io.FileNotFoundException;

/**
 * Controller responsible for managing the operations of the {@link Simulator} class.
 * Provides methods to process items, calculate execution times, and present results based on data from files.
 */
public class SimulatorController {
    /**
     * Instance of {@link Simulator} used to perform simulation operations.
     */
    private Simulator simulator;

    /**
     * Constructs a new SimulatorController.
     */
    public SimulatorController() {
    }

    /**
     * Processes items and workstations based on the data specified in the provided file paths.
     *
     * @param pathItems       the file path for item data.
     * @param pathWorkstations the file path for workstation data.
     * @throws FileNotFoundException if the files specified by {@code pathItems} or {@code pathWorkstations} are not found.
     */
    public void processItems(String pathItems, String pathWorkstations) throws FileNotFoundException {
        this.simulator = new Simulator(pathItems, pathWorkstations);
        simulator.processItems();
    }

    /**
     * Calculates the execution times by operation for the items in the simulation.
     */
    public void calculateExecutionTimesByOperation() {
        simulator.calculateExecutionTimesByOperation();
    }

    /**
     * Processes items with priority levels and associates them with workstations
     * based on the data specified in the provided file paths.
     *
     * @param pathItems       the file path for item data with priority.
     * @param pathWorkstations the file path for workstation data.
     * @throws FileNotFoundException if the files specified by {@code pathItems} or {@code pathWorkstations} are not found.
     */
    public void processItemsWithPriority(String pathItems, String pathWorkstations) throws FileNotFoundException {
        this.simulator = new Simulator(pathItems, pathWorkstations);
        simulator.processItemsWithPriority();
    }

    /**
     * Presents the operation times for each workstation involved in the simulation.
     */
    public void presentWorkstationOperationTimes() {
        simulator.presentWorkstationOperationTimes();
    }

    /**
     * Presents the average times of operations processed in the simulation.
     */
    public void presentAverageTimes() {
        simulator.presentAverageTimes();
    }


    public void displayMachineFlowDependencies() {
        simulator.displayMachineFlowDependencies();
    }
}
