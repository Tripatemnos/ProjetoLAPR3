package ESINF.Graph;

import ESINF.Graph.map.MapGraph;
import ESINF.Tree.TreeNode;
import ESINF.domain.*;
import ESINF.tools.Import;
import guru.nidi.graphviz.attribute.Label;
import guru.nidi.graphviz.engine.Format;
import guru.nidi.graphviz.engine.Graphviz;
import guru.nidi.graphviz.model.Graph;
import guru.nidi.graphviz.model.Node;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

import static guru.nidi.graphviz.model.Factory.graph;
import static guru.nidi.graphviz.model.Factory.node;
import static guru.nidi.graphviz.model.Link.to;

import guru.nidi.graphviz.attribute.Shape;

public class GraphBuilder {

    public static MapGraph<Integer, Double> buildBOMGraph(List<Item> items, List<BOO> booList) {
        MapGraph<Integer, Double> bomGraph = new MapGraph<>(false);

        for (Item item : items) {
            bomGraph.addVertex(item.getItemId());
        }

        for (BOO boo : booList) {
            int itemId = boo.getItemID();
            List<Integer> nextItemIds = boo.getNextItemID();
            List<Double> nextItemQuantities = boo.getNextItemQuantity();

            for (int i = 0; i < nextItemIds.size(); i++) {
                bomGraph.addEdge(itemId, nextItemIds.get(i), nextItemQuantities.get(i));
            }
        }

        return bomGraph;
    }

    public static MapGraph<Integer, Integer> buildBOOGraph(List<Operation> operations, List<BOO> booList) {
        MapGraph<Integer, Integer> booGraph = new MapGraph<>(true);

        for (Operation operation : operations) {
            booGraph.addVertex(operation.getOperationId());
        }

        for (BOO boo : booList) {
            int operationId = boo.getOperationId();
            List<Integer> nextOperationIds = boo.getOperation();
            List<Integer> operationQuantities = boo.getOperationQuantity();

            for (int i = 0; i < nextOperationIds.size(); i++) {
                booGraph.addEdge(operationId, nextOperationIds.get(i), operationQuantities.get(i));
            }
        }

        return booGraph;
    }

    public static void generateBOMSVGFromTree(TreeNode root, String outputPath) throws IOException {
        Graph g = graph("example").directed();
        g = addNodes(g, root);
        Graphviz.fromGraph(g).width(700).render(Format.SVG).toFile(new File(outputPath));
    }

    public static void generateBOOSVGFromTree(TreeNode root, String outputPath) throws IOException {
        Graph g = graph("example").directed();
        g = addNodes(g, root);
        Graphviz.fromGraph(g).width(700).render(Format.SVG).toFile(new File(outputPath));
    }

    private static Graph addNodes(Graph g, TreeNode node) {
        if (!node.getName().equals("Root")) {
            Node n;
            if (node.getName().startsWith("Item")) {
                n = node(node.getName()).with(Label.of(node.getName()), Shape.HEXAGON);
            } else {
                n = node(node.getName()).with(Label.of(node.getName()), Shape.ELLIPSE);
            }
            for (TreeNode child : node.getChildren()) {
                Node childNode;
                if (child.getName().startsWith("Item")) {
                    childNode = node(child.getName()).with(Label.of(child.getName()), Shape.HEXAGON);
                } else {
                    childNode = node(child.getName()).with(Label.of(child.getName()), Shape.ELLIPSE);
                }
                g = g.with(n.link(to(childNode).with(Label.of(String.valueOf(child.getQuantity())))));
                g = addNodes(g, child);
            }
        } else {
            for (TreeNode child : node.getChildren()) {
                g = addNodes(g, child);
            }
        }
        return g;
    }


    public static MapGraph<String, Integer> buildPERTCPMGraph(List<Task> tasks) {
        MapGraph<String, Integer> pertCPMGraph = new MapGraph<>(true);

        for (Task task : tasks) {
            pertCPMGraph.addVertex(task.getId());
        }

        for (Task task : tasks) {
            for (String dependency : task.getDependencies()) {
                if (pertCPMGraph.validVertex(dependency)) {
                    pertCPMGraph.addEdge(dependency, task.getId(), task.getDuration());
                }
            }
        }

        return pertCPMGraph;
    }

    public static MapGraph<ActivityNode<String, Integer>, Integer> buildPERTGraph(Map<String, ActivityNode<String, Integer>> activityNodeMap) {
        MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = new MapGraph<>(true);

        for (ActivityNode<String, Integer> node : activityNodeMap.values()) {
            pertGraph.addVertex(node);
        }

        for (ActivityNode<String, Integer> node : activityNodeMap.values()) {
            for (String prevNodeID : node.getPredecessors()) {
                if (activityNodeMap.containsKey(prevNodeID)) {
                    ActivityNode<String, Integer> prevNode = activityNodeMap.get(prevNodeID);
                    pertGraph.addEdge(prevNode, node, node.getDuration());
                    prevNode.addOutgoingEdge(node);
                    node.addIncomingEdge(prevNode);
                }
            }
        }

        return pertGraph;
    }

    public static void generateDotFile(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph, String outputPath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            writer.write("digraph PERT {\n");

            for (ActivityNode<String, Integer> node : pertGraph.vertices()) {
                writer.write(String.format("  \"%s\" [label=\"%s\\nDuration: %d\"];\n",
                        node.getId(), node.getDescription(), node.getDuration()));
            }

            for (Edge<ActivityNode<String, Integer>, Integer> edge : pertGraph.edges()) {
                writer.write(String.format("  \"%s\" -> \"%s\" [label=\"%d\"];\n",
                        edge.getVOrig().getId(), edge.getVDest().getId(), edge.getWeight()));
            }

            writer.write("}\n");
        }
    }

    public static List<ActivityNode<String, Integer>> identifyBottleneckActivities(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        Map<ActivityNode<String, Integer>, Integer> dependentCount = new HashMap<>();
        Map<ActivityNode<String, Integer>, Integer> appearanceCount = new HashMap<>();

        for (ActivityNode<String, Integer> node : pertGraph.vertices()) {
            dependentCount.put(node, node.countDependentActivities());
            appearanceCount.put(node, node.countAppearancesInPaths(new HashSet<>()));
        }

        List<ActivityNode<String, Integer>> bottleneckActivities = new ArrayList<>();
        int maxDependents = Collections.max(dependentCount.values());
        int maxAppearances = Collections.max(appearanceCount.values());

        for (ActivityNode<String, Integer> node : pertGraph.vertices()) {
            if (dependentCount.get(node) == maxDependents || appearanceCount.get(node) == maxAppearances) {
                bottleneckActivities.add(node);
            }
        }

        return bottleneckActivities;
    }

    public static CriticalPath calculateCriticalPath(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        // create map with activities
        Map<String, ActivityNode<String, Integer>> mapActivities = new HashMap<>();
        for (ActivityNode<String, Integer> activity : pertGraph.vertices()) {
            mapActivities.put(activity.getId(), activity);
        }
        // obtain earliestStartTimes
        Map<String, Integer> earliestStart = calculateEarliestStart2(pertGraph);
        // calculate total project duration
        int totalProjectDuration = 0;
        for (Map.Entry<String, Integer> entry : earliestStart.entrySet()) {
            int finishTime = entry.getValue() + mapActivities.get(entry.getKey()).getDuration();
            if (finishTime > totalProjectDuration) {
                totalProjectDuration = finishTime;
            }
        }
        // latestFinish
        Map<String, Integer> latestFinish = calculateLatestFinish2(pertGraph, totalProjectDuration);
        // Identify critical path, path with slack = 0
        List<ActivityNode<String, Integer>> criticalPath = new ArrayList<>();
        List<ActivityNode<String, Integer>> sortedNodes = topologicalSort(pertGraph);
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int earliestFinish = earliestStart.get(node.getId()) + mapActivities.get(node.getId()).getDuration();
            int slack = latestFinish.get(node.getId()) - earliestFinish;
            if (slack == 0) {
                criticalPath.add(node);
            }
        }
        Map<String, Integer> earliestFinish = new HashMap<>();
        for (Map.Entry<String, Integer> entry : earliestStart.entrySet()) {
            earliestFinish.put(entry.getKey(), entry.getValue() + mapActivities.get(entry.getKey()).getDuration());
        }
        CriticalPath path = new CriticalPath(criticalPath, totalProjectDuration, earliestStart, earliestFinish);
        return path;
    }

    public static int calculateTotalProjectDuration(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        List<ActivityNode<String, Integer>> sortedNodes = topologicalSort(pertGraph);
        Map<ActivityNode<String, Integer>, Integer> earliestStart = new HashMap<>();
        int maxDuration = 0;

        // Initialize earliest start times
        for (ActivityNode<String, Integer> node : sortedNodes) {
            earliestStart.put(node, 0);
        }

        // Calculate earliest start times
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int currentStart = earliestStart.get(node);
            for (ActivityNode<String, Integer> neighbor : node.getOutgoingEdges()) {
                int newStart = currentStart + node.getDuration();
                if (newStart > earliestStart.get(neighbor)) {
                    earliestStart.put(neighbor, newStart);
                }
            }
        }

        // Find the maximum duration
        for (int duration : earliestStart.values()) {
            if (duration > maxDuration) {
                maxDuration = duration;
            }
        }

        return maxDuration;
    }

    public static Map<ActivityNode<String, Integer>, Integer> calculateSlackTimes(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        List<ActivityNode<String, Integer>> sortedNodes = topologicalSort(pertGraph);
        Map<ActivityNode<String, Integer>, Integer> earliestStart = new HashMap<>();
        Map<ActivityNode<String, Integer>, Integer> latestStart = new HashMap<>();
        Map<ActivityNode<String, Integer>, Integer> slackTimes = new HashMap<>();
        int maxDuration = 0;

        // Initialize earliest start times
        for (ActivityNode<String, Integer> node : sortedNodes) {
            earliestStart.put(node, 0);
        }

        // Calculate earliest start times
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int currentStart = earliestStart.get(node);
            for (ActivityNode<String, Integer> neighbor : node.getOutgoingEdges()) {
                int newStart = currentStart + node.getDuration();
                if (newStart > earliestStart.get(neighbor)) {
                    earliestStart.put(neighbor, newStart);
                }
            }
        }

        // Find the maximum duration
        for (int duration : earliestStart.values()) {
            if (duration > maxDuration) {
                maxDuration = duration;
            }
        }

        // Initialize latest start times
        for (ActivityNode<String, Integer> node : sortedNodes) {
            latestStart.put(node, maxDuration);
        }

        // Calculate latest start times
        Collections.reverse(sortedNodes);
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int currentStart = latestStart.get(node);
            for (ActivityNode<String, Integer> neighbor : node.getIncomingEdges()) {
                int newStart = currentStart - neighbor.getDuration();
                if (newStart < latestStart.get(neighbor)) {
                    latestStart.put(neighbor, newStart);
                }
            }
        }

        // Calculate slack times
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int slack = latestStart.get(node) - earliestStart.get(node);
            slackTimes.put(node, slack);
        }

        return slackTimes;
    }

    public static List<ActivityNode<String, Integer>> topologicalSort(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        List<ActivityNode<String, Integer>> sortedNodes = new ArrayList<>();
        Set<ActivityNode<String, Integer>> visited = new HashSet<>();
        Stack<ActivityNode<String, Integer>> stack = new Stack<>();

        for (ActivityNode<String, Integer> node : pertGraph.vertices()) {
            if (!visited.contains(node)) {
                topologicalSortUtil(node, visited, stack);
            }
        }

        while (!stack.isEmpty()) {
            sortedNodes.add(stack.pop());
        }

        return sortedNodes;
    }

    private static void topologicalSortUtil(ActivityNode<String, Integer> node, Set<ActivityNode<String, Integer>> visited, Stack<ActivityNode<String, Integer>> stack) {
        visited.add(node);

        for (ActivityNode<String, Integer> neighbor : node.getOutgoingEdges()) {
            if (!visited.contains(neighbor)) {
                topologicalSortUtil(neighbor, visited, stack);
            }
        }

        stack.push(node);
    }

    public static Map<String, Integer> calculateEarliestStart2(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        List<ActivityNode<String, Integer>> sortedNodes = topologicalSort(pertGraph);
        Map<String, Integer> earliestStart = new HashMap<>();
        for (ActivityNode<String, Integer> node : sortedNodes) {
            earliestStart.put(node.getId(), 0);
        }
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int currentStart = earliestStart.get(node.getId());
            for (ActivityNode<String, Integer> neighbor : node.getOutgoingEdges()) {
                int newStart = currentStart + node.getDuration();
                if (newStart > earliestStart.get(neighbor.getId())) {
                    earliestStart.put(neighbor.getId(), newStart);
                }
            }
        }
        return earliestStart;
    }


    public static Map<String, Integer> calculateLatestFinish2(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph, int totalProjectDuration) {
        List<ActivityNode<String, Integer>> sortedNodes = topologicalSort(pertGraph);
        Collections.reverse(sortedNodes);
        Map<String, Integer> latestFinish = new HashMap<>();

        for (ActivityNode<String, Integer> node : sortedNodes) {
            latestFinish.put(node.getId(), totalProjectDuration);
        }
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int currentFinish = latestFinish.get(node.getId());
            for (ActivityNode<String, Integer> neighbor : node.getIncomingEdges()) {
                int newFinish = currentFinish - node.getDuration();
                if (newFinish < latestFinish.get(neighbor.getId())) {
                    latestFinish.put(neighbor.getId(), newFinish);
                }
            }
        }
        return latestFinish;
    }

    public static Map<String, Integer> calculateSlack(Map<String, Integer> earliestStart, Map<String, Integer> latestFinish, Map<String, Integer> durations) {
        Map<String, Integer> slack = new HashMap<>();
        for (String nodeId : earliestStart.keySet()) {
            int es = earliestStart.get(nodeId);
            int lf = latestFinish.get(nodeId);
            int duration = durations.get(nodeId);
            slack.put(nodeId, lf - es - duration);
        }
        return slack;
    }

    public static List<ActivityNode<String, Integer>> identifyBottleneckActivities(String activitiesPath) throws FileNotFoundException {
        List<ActivityNode<String, Integer>> tasks = Import.importActivities(activitiesPath);

        Map<String, ActivityNode<String, Integer>> taskMap = tasks.stream()
                .collect(Collectors.toMap(ActivityNode::getId, task -> task));

        MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = buildPERTGraph(taskMap);

        return identifyBottleneckActivities(pertGraph);
    }

    public static Map<String, Object> simulateProjectDelays(String activitiesPath, String activityId, int additionalDuration) throws FileNotFoundException {

        List<ActivityNode<String, Integer>> tasks = Import.importActivities(activitiesPath);

        Map<String, ActivityNode<String, Integer>> taskMap = tasks.stream()
                .collect(Collectors.toMap(ActivityNode::getId, task -> task));

        MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = buildPERTGraph(taskMap);

        ActivityNode<String, Integer> activity = taskMap.get(activityId);
        if (activity != null) {
            activity.setDuration(activity.getDuration() + additionalDuration);
        } else {
            throw new IllegalArgumentException("Activity not found.");
        }

        List<ActivityNode<String, Integer>> criticalPath = calculateCriticalPath(pertGraph).getCriticalPath();
        int totalProjectDuration = calculateTotalProjectDuration(pertGraph);
        Map<ActivityNode<String, Integer>, Integer> slackTimes = calculateSlackTimes(pertGraph);

        Map<String, Object> results = new HashMap<>();
        results.put("criticalPath", criticalPath);
        results.put("totalProjectDuration", totalProjectDuration);
        results.put("slackTimes", slackTimes);

        return results;
    }

    public static boolean hasCircularDependencies(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        Map<ActivityNode<String, Integer>, String> color = new HashMap<>();
        for (ActivityNode<String, Integer> node : pertGraph.vertices()) {
            color.put(node, "white");
        }

        for (ActivityNode<String, Integer> node : pertGraph.vertices()) {
            if (color.get(node).equals("white")) {
                if (dfsVisit(node, color, pertGraph)) {
                    return true; // Cycle detected
                }
            }
        }
        return false; // No cycle detected
    }

    private static boolean dfsVisit(ActivityNode<String, Integer> node, Map<ActivityNode<String, Integer>, String> color, MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        color.put(node, "gray");

        for (ActivityNode<String, Integer> neighbor : node.getOutgoingEdges()) {
            if (color.get(neighbor).equals("gray")) {
                return true; // Cycle detected
            }
            if (color.get(neighbor).equals("white") && dfsVisit(neighbor, color, pertGraph)) {
                return true; // Cycle detected
            }
        }

        color.put(node, "black");
        return false; // No cycle detected
    }

    public static Map<String, Integer> calculateEarliestStart(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph) {
        List<ActivityNode<String, Integer>> sortedNodes = topologicalSort(pertGraph);
        Map<String, Integer> earliestStart = new HashMap<>();
        for (ActivityNode<String, Integer> node : sortedNodes) {
            earliestStart.put(node.getId(), 0);
        }
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int currentStart = earliestStart.get(node.getId());
            for (ActivityNode<String, Integer> neighbor : node.getOutgoingEdges()) {
                int newStart = currentStart + node.getDuration();
                if (newStart > earliestStart.get(neighbor.getId())) {
                    earliestStart.put(neighbor.getId(), newStart);
                }
            }
        }
        return earliestStart;
    }

    public static Map<String, Integer> calculateLatestFinish(MapGraph<ActivityNode<String, Integer>, Integer> pertGraph, int totalProjectDuration) {
        List<ActivityNode<String, Integer>> sortedNodes = topologicalSort(pertGraph);
        Collections.reverse(sortedNodes);
        Map<String, Integer> latestFinish = new HashMap<>();

        for (ActivityNode<String, Integer> node : sortedNodes) {
            latestFinish.put(node.getId(), totalProjectDuration);
        }
        for (ActivityNode<String, Integer> node : sortedNodes) {
            int currentFinish = latestFinish.get(node.getId());
            for (ActivityNode<String, Integer> neighbor : node.getIncomingEdges()) {
                int newFinish = currentFinish - neighbor.getDuration();
                if (newFinish < latestFinish.get(neighbor.getId())) {
                    latestFinish.put(neighbor.getId(), newFinish);
                }
            }
        }
        return latestFinish;
    }
    public static Map<String, Integer> calculateEarliestFinish(Map<String, Integer> earliestStart, Map<String, Integer> durations) {
        Map<String, Integer> earliestFinish = new HashMap<>();
        for (String nodeId : earliestStart.keySet()) {
            int es = earliestStart.get(nodeId);
            int duration = durations.get(nodeId);
            earliestFinish.put(nodeId, es + duration);
        }
        return earliestFinish;
    }

    public static Map<String, Integer> calculateLatestStart(Map<String, Integer> latestFinish, Map<String, Integer> durations) {
        Map<String, Integer> latestStart = new HashMap<>();
        for (String nodeId : latestFinish.keySet()) {
            int lf = latestFinish.get(nodeId);
            int duration = durations.get(nodeId);
            latestStart.put(nodeId, lf - duration);
        }
        return latestStart;
    }
}

