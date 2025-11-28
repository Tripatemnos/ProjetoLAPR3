// src/main/java/UI/GraphUI.java
package UI;

import ESINF.Graph.ActivityNode;
import ESINF.Graph.GraphBuilder;
import ESINF.Graph.map.MapGraph;
import ESINF.controller.GraphGeneratorController;
import ESINF.domain.CriticalPath;
import ESINF.tools.Import;
import UI.utils.Utils;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

import static ESINF.Graph.GraphBuilder.topologicalSort;

public class GraphUI implements Runnable {
    private GraphGeneratorController controller;
    public String activitiesPath = "src/main/java/resources/ESINF/small_project.csv";
    public String activitiesPath2 = "src/main/java/resources/ESINF/large_project.csv";

    public String outputPath = "src/main/java/resources/ESINF/output/pert_graph.dot";

    public GraphUI() {
        this.controller = new GraphGeneratorController();
    }

    @Override
    public void run() {
        List<MenuItem> options = new ArrayList<>();

        options.add(new MenuItem("Create PERT Graph", this::createPERTGraph));
        options.add(new MenuItem("Check for Circular Dependencies", this::circularDependencies));
        options.add(new MenuItem("Identify Bottleneck Activities", this::selectPathForBottleneckActivities));
        options.add(new MenuItem("Simulate Project Delays", this::selectPathForSimulation));
        options.add(new MenuItem("Calculate Topological Sort", this::selectPathForTopologicalSort));
        options.add(new MenuItem("Calculate Earliest and Latest Times", this::calculateEarliestAndLatestTimes));
        options.add(new MenuItem("Export Project Schedule to CSV", this::exportProjectScheduleToCSV));
        options.add(new MenuItem("Identify the Critical Path", this::identifyCriticalPath));


        int option;
        do {
            System.out.println("\n\n=====================================");
            System.out.println("             GRAPH MENU              ");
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

    private void createPERTGraph() {
        try {
            List<ActivityNode<String, Integer>> activities = Import.importActivities(activitiesPath);
            Map<String, ActivityNode<String, Integer>> activityNodeMap = activities.stream()
                    .collect(Collectors.toMap(ActivityNode::getId, activityNode -> activityNode));

            File file = new File(activitiesPath);
            if (!file.exists()) {
                System.err.println("Error: Activities file not found at path: " + file.getAbsolutePath());
                return;
            }
            MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = GraphBuilder.buildPERTGraph(activityNodeMap);

            if (GraphBuilder.hasCircularDependencies(pertGraph)) {
                System.err.println("Error: Circular dependencies detected in the project graph.");
                return;
            }

            GraphBuilder.generateDotFile(pertGraph, outputPath);
            System.out.println("PERT graph .dot file generated successfully at: " + outputPath);
        } catch (IOException e) {
            System.err.println("Error creating PERT graph: " + e.getMessage());
        }
    }

    private void circularDependencies() {
        try {
            List<ActivityNode<String, Integer>> activities = Import.importActivities(activitiesPath);

            Map<String, ActivityNode<String, Integer>> activityMap = activities.stream()
                    .collect(Collectors.toMap(ActivityNode::getId, activity -> activity));

            MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = GraphBuilder.buildPERTGraph(activityMap);

            if (GraphBuilder.hasCircularDependencies(pertGraph)) {
                System.out.println("Circular dependencies detected in the project graph.");
            } else {
                System.out.println("No circular dependencies detected in the project graph.");
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error checking for circular dependencies: " + e.getMessage());
        }
    }

    private void selectPathForBottleneckActivities() {
        List<String> paths = List.of("Small Project", "Large Project");
        int selectedPathIndex = Utils.showAndSelectIndex(paths, "Select the project size:");

        if (selectedPathIndex == -1) {
            System.out.println("No path selected. Returning to menu.");
            return;
        }

        String selectedPath = selectedPathIndex == 0 ? activitiesPath : activitiesPath2;
        identifyBottleneckActivities(selectedPath);
    }

    private void selectPathForSimulation() {
        List<String> paths = List.of("Small Project", "Large Project");
        int selectedPathIndex = Utils.showAndSelectIndex(paths, "Select the project size:");

        if (selectedPathIndex == -1) {
            System.out.println("No path selected. Returning to menu.");
            return;
        }

        String selectedPath = selectedPathIndex == 0 ? activitiesPath : activitiesPath2;
        simulateProjectDelays(selectedPath);
    }

    private void identifyBottleneckActivities(String activitiesPath) {
        try {
            List<ActivityNode<String, Integer>> bottleneckActivities = GraphBuilder.identifyBottleneckActivities(activitiesPath);
            System.out.println("Bottleneck Activities:");
            for (ActivityNode<String, Integer> activity : bottleneckActivities) {
                System.out.println(activity.getDescription() + " (ID: " + activity.getId() + ")");
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found. Ensure the path is correct.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private void simulateProjectDelays(String activitiesPath) {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the ID of the activity to delay: ");
            String activityId = scanner.nextLine();
            System.out.print("Enter the additional duration (in the same unit): ");
            int additionalDuration = scanner.nextInt();

            Map<String, Object> results = GraphBuilder.simulateProjectDelays(activitiesPath, activityId, additionalDuration);

            // Display results
            System.out.println("Critical Path:");
            for (ActivityNode<String, Integer> node : (List<ActivityNode<String, Integer>>) results.get("criticalPath")) {
                System.out.println(node.getDescription() + " (ID: " + node.getId() + ")");
            }
            System.out.println("Total Project Duration: " + results.get("totalProjectDuration"));
            System.out.println("Slack Times:");
            for (Map.Entry<ActivityNode<String, Integer>, Integer> entry : ((Map<ActivityNode<String, Integer>, Integer>) results.get("slackTimes")).entrySet()) {
                System.out.println(entry.getKey().getDescription() + " (ID: " + entry.getKey().getId() + "): " + entry.getValue());
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found. Ensure the path is correct.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }


    private void selectPathForTopologicalSort() {
        List<String> paths = List.of("Small Project", "Large Project");
        int selectedPathIndex = Utils.showAndSelectIndex(paths, "Select the project size:");

        if (selectedPathIndex == -1) {
            System.out.println("No path selected. Returning to menu.");
            return;
        }

        String selectedPath = selectedPathIndex == 0 ? activitiesPath : activitiesPath2;
        calculateTopologicalSort(selectedPath);
    }

    private void calculateTopologicalSort(String activitiesPath) {
        try {
            // Import tasks from a file
            List<ActivityNode<String, Integer>> tasks = Import.importActivities(activitiesPath);

            // Convert list to map
            Map<String, ActivityNode<String, Integer>> taskMap = tasks.stream()
                    .collect(Collectors.toMap(ActivityNode::getId, task -> task));

            // Build the PERT/CPM graph
            MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = GraphBuilder.buildPERTGraph(taskMap);

            List<ActivityNode<String, Integer>> sortedNodes = topologicalSort(pertGraph);

            // Display sorted activities
            System.out.println("Topological Sorted Activities:");
            for (ActivityNode<String, Integer> activity : sortedNodes) {
                System.out.print(activity.getDescription() + " (ID: " + activity.getId() + ") - ");
                if (activity.getIncomingEdges().isEmpty()) {
                    System.out.println(" no predecessors");
                } else {
                    String predecessors = activity.getIncomingEdges().stream().map(ActivityNode::getId).collect(Collectors.joining(", "));
                    System.out.println(predecessors);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found. Ensure the path is correct.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }


    private void identifyCriticalPath() {
        List<ActivityNode<String, Integer>> tasks = null;
        try {
            tasks = Import.importActivities(activitiesPath);

            // Convert list to map
            Map<String, ActivityNode<String, Integer>> taskMap = tasks.stream()
                    .collect(Collectors.toMap(ActivityNode::getId, task -> task));

            // Build the PERT/CPM graph
            MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = GraphBuilder.buildPERTGraph(taskMap);

            CriticalPath criticalPath = GraphBuilder.calculateCriticalPath(pertGraph);

            // display critical path
            System.out.println("Critical Path:");
            for (ActivityNode<String, Integer> activity : criticalPath.getCriticalPath()) {
                System.out.println(activity.getDescription() + " (ID: " + activity.getId() + ")" +
                        " Earliest/Latest Start: " + criticalPath.getEarliestStart().get(activity.getId()) +
                        " Earliest/Latest Finish: " + criticalPath.getEarliestFinish().get(activity.getId())
                );
            }

            System.out.println("Total Project Duration: " + criticalPath.getTotalProjectDuration());
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }

    }

    private void calculateEarliestAndLatestTimes() {
        try {
            List<String> paths = List.of("Small Project", "Large Project");
            int selectedPathIndex = Utils.showAndSelectIndex(paths, "Select the project size:");

            if (selectedPathIndex == -1) {
                System.out.println("No path selected. Returning to menu.");
                return;
            }

            String selectedPath = selectedPathIndex == 0 ? activitiesPath : activitiesPath2;

            List<ActivityNode<String, Integer>> activities = Import.importActivities(selectedPath);

            Map<String, ActivityNode<String, Integer>> activityMap = activities.stream()
                    .collect(Collectors.toMap(ActivityNode::getId, activity -> activity));

            MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = GraphBuilder.buildPERTGraph(activityMap);

            Map<String, Integer> earliestStart = GraphBuilder.calculateEarliestStart(pertGraph);
            int totalProjectDuration = GraphBuilder.calculateTotalProjectDuration(pertGraph);
            Map<String, Integer> latestFinish = GraphBuilder.calculateLatestFinish(pertGraph, totalProjectDuration);

            // Calculate EF and LS
            Map<String, Integer> durations = activities.stream()
                    .collect(Collectors.toMap(ActivityNode::getId, ActivityNode::getDuration));
            Map<String, Integer> earliestFinish = GraphBuilder.calculateEarliestFinish(earliestStart, durations);
            Map<String, Integer> latestStart = GraphBuilder.calculateLatestStart(latestFinish, durations);

            System.out.println("Earliest Start (ES), Earliest Finish (EF), Latest Start (LS), and Latest Finish (LF) Times:");
            activities.sort(Comparator.comparing(ActivityNode::getId));
            for (ActivityNode<String, Integer> activity : activities) {
                String id = activity.getId();
                System.out.println("Activity " + id + ": ES = " + earliestStart.get(id) + ", EF = " + earliestFinish.get(id) +
                        ", LS = " + latestStart.get(id) + ", LF = " + latestFinish.get(id));
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found. Ensure the path is correct.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }

private void exportProjectScheduleToCSV() {
    List<String> paths = List.of("Small Project", "Large Project");
    int selectedPathIndex = Utils.showAndSelectIndex(paths, "Select the project size:");

    if (selectedPathIndex == -1) {
        System.out.println("No path selected. Returning to menu.");
        return;
    }

    String selectedPath = selectedPathIndex == 0 ? activitiesPath : activitiesPath2;
    String outputPath = "schedule.csv";

    try {
        List<ActivityNode<String, Integer>> activities = Import.importActivities(selectedPath);

        Map<String, ActivityNode<String, Integer>> activityMap = activities.stream()
                .collect(Collectors.toMap(ActivityNode::getId, activity -> activity));

        MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = GraphBuilder.buildPERTGraph(activityMap);

        Map<String, Integer> earliestStart = GraphBuilder.calculateEarliestStart(pertGraph);
        int totalProjectDuration = GraphBuilder.calculateTotalProjectDuration(pertGraph);
        Map<String, Integer> latestFinish = GraphBuilder.calculateLatestFinish(pertGraph, totalProjectDuration);

        Map<String, Integer> durations = activities.stream()
                .collect(Collectors.toMap(ActivityNode::getId, ActivityNode::getDuration));
        Map<String, Integer> earliestFinish = GraphBuilder.calculateEarliestFinish(earliestStart, durations);
        Map<String, Integer> latestStart = GraphBuilder.calculateLatestStart(latestFinish, durations);
        Map<String, Integer> slack = GraphBuilder.calculateSlack(earliestStart, latestFinish, durations);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
    writer.write("act_id,cost,duration,es,ls,ef,lf,prev_act_id1,...,prev_act_idN\n");
    for (ActivityNode<String, Integer> activity : activities) {
        String id = activity.getId();
        String prevActivities = String.join(",", activity.getPredecessors());
        writer.write(String.format("%s,%.2f,%d,%d,%d,%d,%d,%s\n",
                id, activity.getCost(), activity.getDuration(),
                earliestStart.get(id), latestStart.get(id),
                earliestFinish.get(id), latestFinish.get(id),
                prevActivities));
    }
}

        System.out.println("Project schedule exported successfully to: " + outputPath);
    } catch (IOException e) {
        System.err.println("Error exporting project schedule: " + e.getMessage());
    }
}}