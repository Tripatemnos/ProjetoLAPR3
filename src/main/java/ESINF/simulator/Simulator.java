package ESINF.simulator;

import ESINF.Tree.OperationTreeBuilder;
import ESINF.Tree.TreeNode;
import ESINF.domain.Article;
import ESINF.domain.Workstation;
import ESINF.domain.WorkstationComparator;
import ESINF.tools.Import;

import java.io.FileNotFoundException;
import java.util.*;
import java.util.stream.Collectors;

import ESINF.domain.Time;
import ESINF.tools.PriorityItems;

/**
 * The type Simulator.
 */
public class Simulator {
    public Time totalTime;
    public Map<String, Time> operationWaitTime;
    public Map<String, Integer> operationCounter;
    private Map<String, List<Article>> operationQueues;
    private Map<String, Set<String>> workstationsByOperation;
    public Map<String, Time> executionTimeByOperation;
    private Map<Workstation, Integer> workstationOperationTimes;
    public Map<String, Map<String, Time>> machineExecutionTimeByOperation;
    private Map<String, Integer> waitingTimesByOperation;
    private int totalProductionTime;
    private Map<String, Integer> totalTimesByOperation;
    private Map<String, Integer> countByOperation;
    private Map<String, List<Article>> itemMap;
    private List<Article> items;
    private Map<String, PriorityQueue<Workstation>> workstationMap;
    private Map<Article, List<String>> itemWorkstationFlow;
    public Map<String, Set<String>> machinesByOperation;
    Map<String, PriorityItems> itemPriorityMap;
    private Map<String, List<String>> machineDependencies;


    /**
     * Instantiates a new Simulator.
     */
    public Simulator(String pathItems, String pathWorkstations) throws FileNotFoundException {
        this.items = Import.importArticle(pathItems);
        this.workstationMap = Import.importWorkstations(pathWorkstations);
        operationQueues = new HashMap<>();
        this.executionTimeByOperation = new HashMap<>();
        this.operationCounter = new HashMap<>();
        this.machineExecutionTimeByOperation = new HashMap<>();
        workstationsByOperation = new HashMap<>();
        waitingTimesByOperation = new HashMap<>();
        this.machinesByOperation = new HashMap<>();
        this.itemMap = getItemMap();
        this.itemPriorityMap = getItemPriorityMap();
        this.operationWaitTime = new HashMap<>();
        this.itemWorkstationFlow = new HashMap<>();
        this.totalTime = new Time(0);
        this.workstationOperationTimes = new HashMap<>();
        this.machineDependencies = new HashMap<>();
    }



    /**
     * Add workstation.
     *
     * @param Workstation the workstation
     */
    public void addWorkstation(Workstation Workstation) {
        workstationsByOperation.computeIfAbsent(Workstation.getOperation(), k -> new HashSet<>()).add(Workstation.getId());
        workstationOperationTimes.put(Workstation, 0);
    }

    private Map<String, List<Article>> getItemMap() {
        this.itemMap = new HashMap<>();

        for (Article item : items) {
            populateItemMap(item);
        }
        return itemMap;
    }

    private Map<String, PriorityItems> getItemPriorityMap() {
        this.itemPriorityMap = new HashMap<>();

        for (Article item : items) {
            populateItemPriorityMap(item);
        }
        return itemPriorityMap;
    }

    public void populateItemMap(Article item) {
        if (!this.itemMap.containsKey(item.getOperations().get(item.getCurrentOperation()))) {
            this.itemMap.put(item.getOperations().get(item.getCurrentOperation()), new ArrayList<>());
            this.itemMap.get(item.getOperations().get(item.getCurrentOperation())).add(item);
        } else {
            this.itemMap.get(item.getOperations().get(item.getCurrentOperation())).add(item);
        }
    }

    public void populateItemPriorityMap(Article item) {
        if (!this.itemPriorityMap.containsKey(item.getOperations().get(item.getCurrentOperation()))) {
            this.itemPriorityMap.put(item.getOperations().get(item.getCurrentOperation()), new PriorityItems());
            this.itemPriorityMap.get(item.getOperations().get(item.getCurrentOperation())).add(item);
        } else {
            this.itemPriorityMap.get(item.getOperations().get(item.getCurrentOperation())).add(item);
        }
    }

    /**
     * Add item.
     *
     * @param item the item
     */
    public void addItem(Article item) {
        String nextOperation = item.getNextOperation();
        if (nextOperation != null) {
            operationQueues.computeIfAbsent(nextOperation, k -> new LinkedList<>()).add(item);
            item.setEntryTime(System.currentTimeMillis());
        }
    }

    public void loadItems(String path) throws FileNotFoundException {

        for (Article item : items) {
            addItem(item);
            System.out.println("Loaded Item: " + item.getId() + " with operations: " + item.getOperations());
        }
    }

    public void loadWorkstations(String path) throws FileNotFoundException {

        for (PriorityQueue<Workstation> workstations : workstationMap.values()) {
            for (Workstation workstation : workstations) {
                addWorkstation(workstation);
                System.out.println("Loaded Workstation: " + workstation.getId() + " for operation: " + workstation.getOperation());
            }
        }
    }


    /**
     * Process items.
     */
    public void processItems() {
        int numItems = items.size();
        int itemsDone = 0;
        PriorityQueue<Workstation> processingQueue = new PriorityQueue<>(WorkstationComparator.compareByProcessingTime());

        while (itemsDone < numItems) {
            processItemMapEntries(processingQueue);
            if (!processingQueue.isEmpty()) {
                Workstation workstation = skipTimer(processingQueue);
                Article item = workstation.getCurrentItem();
                processWorkstationItem(workstation, item);
                if (item.getCurrentOperation() < item.getOperations().size()) {
                    populateItemMap(item);
                    logItemFinished(workstation, item, "finished item");
                } else {
                    itemsDone++;
                    logItemFinished(workstation, item, "finished item 1 and item is done");
                }
                releaseWorkstation(workstation);
            }
        }
    }

    public void processItemsWithPriority() {
        int numItems = items.size();
        int itemsDone = 0;
        PriorityQueue<Workstation> processingQueue = new PriorityQueue<>(WorkstationComparator.compareByProcessingTime());

        while (itemsDone < numItems) {
            processItemPriorityMapEntries(processingQueue);
            if (!processingQueue.isEmpty()) {
                Workstation workstation = skipTimerPriority(processingQueue);
                Article item = workstation.getCurrentItem();
                processWorkstationItem(workstation, item);
                if (item.getCurrentOperation() < item.getOperations().size()) {
                    populateItemPriorityMap(item);
                    logItemFinished(workstation, item, "finished item");
                } else {
                    itemsDone++;
                    logItemFinished(workstation, item, "finished item 1 and item is done");
                }
                releaseWorkstation(workstation);
            }
        }
        calculateExecutionTimesByOperation();

    }


    private void processItemMapEntries(PriorityQueue<Workstation> processingQueue) {
        for (Map.Entry<String, List<Article>> entry : itemMap.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                List<Article> itemsToRemove = new ArrayList<>();
                for (Article item : entry.getValue()) {
                    if (!workstationMap.get(entry.getKey()).isEmpty()) {
                        Workstation workstation = workstationMap.get(entry.getKey()).poll();
                        itemsToRemove.add(item);
                        setupWorkstationForItem(workstation, item, processingQueue);
                    }
                }
                entry.getValue().removeAll(itemsToRemove);
            }
        }
    }

    private void processItemPriorityMapEntries(PriorityQueue<Workstation> processingQueue) {
        for (Map.Entry<String, PriorityItems> entry : itemPriorityMap.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                List<Article> itemsToRemove = new ArrayList<>();
                for (Article item : entry.getValue()) {
                    if (!workstationMap.get(entry.getKey()).isEmpty()) {
                        Workstation workstation = workstationMap.get(entry.getKey()).poll();
                        itemsToRemove.add(item);
                        setupWorkstationForItem(workstation, item, processingQueue);
                    }
                }
                entry.getValue().removeAll(itemsToRemove);
            }
        }
    }

    private void setupWorkstationForItem(Workstation workstation, Article item, PriorityQueue<Workstation> processingQueue) {
        String operation = workstation.getOperation().trim();
        machinesByOperation.putIfAbsent(operation, new HashSet<>());
        machinesByOperation.get(operation).add(workstation.getId());

        itemWorkstationFlow.putIfAbsent(item, new ArrayList<>());
        itemWorkstationFlow.get(item).add(workstation.getId());

        // Record machine dependencies
        if (itemWorkstationFlow.get(item).size() > 1) {
            String previousMachine = itemWorkstationFlow.get(item).get(itemWorkstationFlow.get(item).size() - 2);
            String currentMachine = workstation.getId();
            machineDependencies.putIfAbsent(previousMachine, new ArrayList<>());
            machineDependencies.get(previousMachine).add(currentMachine);
        }

        workstation.setCurrentItem(item);
        increaseExecutionTimeByOperation(workstation);
        workstation.setProcessingTime(workstation.getTime());
        processingQueue.add(workstation);

        String currentOperation = item.getOperations().get(item.getCurrentOperation());
        System.out.printf("Time: %-6d\t%-4s - %-7s started item   %d\n",
                totalTime.getSeconds(),
                workstation.getId(),
                currentOperation,
                item.getId());
    }

    public void displayMachineFlowDependencies() {
        System.out.println("Machine Flow Dependencies:");
        for (Map.Entry<String, List<String>> entry : machineDependencies.entrySet()) {
            String machine = entry.getKey();
            List<String> dependencies = entry.getValue();
            Map<String, Long> dependencyCount = dependencies.stream()
                    .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

            System.out.println("Machine: " + machine);
            for (Map.Entry<String, Long> depEntry : dependencyCount.entrySet()) {
                System.out.println("  -> " + depEntry.getKey() + ": " + depEntry.getValue() + " times");
            }
        }
    }

    private void processWorkstationItem(Workstation workstation, Article item) {
        String currentOperation = item.getOperations().get(item.getCurrentOperation());
        item.nextOperation();
    }

    private void logItemFinished(Workstation workstation, Article item, String message) {
        String currentOperation = item.getOperations().get(item.getCurrentOperation() - 1);
        System.out.printf("Time: %-6d\t%-4s - %-7s %s  %d\n",
                totalTime.getSeconds(),
                workstation.getId(),
                currentOperation,
                message,
                item.getId());
    }

    private void releaseWorkstation(Workstation workstation) {
        workstation.setCurrentItem(null);
        workstationMap.get(workstation.getOperation()).offer(workstation);
    }

    private void increaseExecutionTimeByOperation(Workstation workstation) {
        String operation = workstation.getOperation().trim();
        Time workstationTime = workstation.getTime();
        String workstationID = workstation.getId();

        executionTimeByOperation.computeIfAbsent(operation, k -> new Time(0)).increment(workstationTime.getSeconds());
        operationCounter.merge(operation, 1, Integer::sum);

        machineExecutionTimeByOperation
                .computeIfAbsent(operation, k -> new HashMap<>())
                .computeIfAbsent(workstationID, k -> new Time(0))
                .increment(workstationTime.getSeconds());
        workstationOperationTimes.merge(workstation, workstation.getTime().getSeconds(), Integer::sum);
    }

    private Workstation skipTimer(PriorityQueue<Workstation> timerQueue) {
        Workstation workstationBackUp = timerQueue.poll();
        int skipSeconds = workstationBackUp.getProcessingTime().getSeconds();
        totalTime.increment(skipSeconds);

        itemMap.forEach((key, value) -> {
            if (!value.isEmpty()) {
                operationWaitTime.computeIfAbsent(key, k -> new Time(0)).increment(skipSeconds);
            }
        });

        timerQueue.forEach(workstation -> workstation.decrementTimer(skipSeconds));

        return workstationBackUp;
    }
    public void calculateExecutionTimesByOperation() {
        Map<String, Integer> totalTimesByOperation = new HashMap<>();
        Map<String, Integer> countByOperation = new HashMap<>();

        for (PriorityQueue<Workstation> workstations : workstationMap.values()) {
            for (Workstation workstation : workstations) {
                String operation = workstation.getOperation();
                int time = workstation.getTime().getSeconds();

                totalTimesByOperation.merge(operation, time, Integer::sum);
                countByOperation.merge(operation, 1, Integer::sum);
            }
        }

        System.out.println("Execution Times by Operation:");
        for (String operation : totalTimesByOperation.keySet()) {
            int totalTime = totalTimesByOperation.get(operation);
            int count = countByOperation.get(operation);
            double averageTime = (double) totalTime / count;
            System.out.println("Operation: " + operation + ", Total Time: " + totalTime + " seconds, Average Time: " + averageTime + " seconds");
        }
    }

    private Workstation skipTimerPriority(PriorityQueue<Workstation> timerQueue) {
        Workstation workstationBackUp = timerQueue.poll();
        int skipSeconds = workstationBackUp.getProcessingTime().getSeconds();
        this.totalTime.increment(skipSeconds);

        itemPriorityMap.forEach((key, value) -> {
            if (!value.isEmpty()) {
                operationWaitTime.computeIfAbsent(key, k -> new Time(0)).increment(skipSeconds);
            }
        });

        timerQueue.forEach(workstation -> workstation.decrementTimer(skipSeconds));

        return workstationBackUp;
    }

    public void presentWorkstationOperationTimes() {
        List<Map.Entry<Workstation, Integer>> sortedWorkstations = new ArrayList<>(workstationOperationTimes.entrySet());
        sortedWorkstations.sort(Comparator.comparingDouble(entry -> (double) entry.getValue() / totalTime.getSeconds()));
        System.out.println("Workstation Operation Times and Percentages:");
        for (Map.Entry<Workstation, Integer> entry : sortedWorkstations) {
            Workstation workstation = entry.getKey();
            int operationTime = entry.getValue();
            double percentage = (double) operationTime / totalTime.getSeconds() * 100;
            System.out.printf("Workstation ID: %s, Total Operation Time: %d, Percentage of Total Time: %.2f%%\n",
                    workstation.getId(), operationTime, percentage);
        }
    }

    public void presentAverageTimes() {
        System.out.println("Average Execution and Waiting Times per Operation:");
        for (String operation : executionTimeByOperation.keySet()) {
            Time totalExecutionTime = executionTimeByOperation.get(operation);
            int executionCount = operationCounter.getOrDefault(operation, 1); // Prevent division by zero
            double averageExecutionTime = (double) totalExecutionTime.getSeconds() / executionCount;

            Time totalWaitTime = operationWaitTime.getOrDefault(operation, new Time(0));
            double averageWaitTime = (double) totalWaitTime.getSeconds() / executionCount;

            System.out.printf("Operation: %s, Average Execution Time: %.2f seconds, Average Waiting Time: %.2f seconds\n",
                    operation, averageExecutionTime, averageWaitTime);
        }
    }


    public void simulateProduction(TreeNode root) {
        System.out.println("Simulating production...");
        traverseTree(root);
    }

    private void traverseTree(TreeNode node) {
        if (node == null) return;

        System.out.println("Processing node: " + node.getName() + " with quantity: " + node.getQuantity());

        for (TreeNode child : node.getChildren()) {
            traverseTree(child);
        }
    }
}