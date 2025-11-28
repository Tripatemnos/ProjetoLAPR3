// src/test/java/ESINF/Graph/GraphBuilderTest.java
package ESINF.Graph;

import ESINF.Graph.map.MapGraph;
import ESINF.domain.CriticalPath;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class GraphBuilderTest {

    @Test
    public void testIdentifyBottleneckActivities() throws FileNotFoundException {
        String activitiesPath = "src/main/java/resources/ESINF/small_project.csv";
        List<ActivityNode<String, Integer>> bottleneckActivities = GraphBuilder.identifyBottleneckActivities(activitiesPath);
        assertNotNull(bottleneckActivities);
        assertFalse(bottleneckActivities.isEmpty());
    }

    @Test
    public void testSimulateProjectDelays() throws FileNotFoundException {
        String activitiesPath = "src/main/java/resources/ESINF/small_project.csv";
        String activityId = "A";
        int additionalDuration = 2;

        Map<String, Object> results = GraphBuilder.simulateProjectDelays(activitiesPath, activityId, additionalDuration);
        assertNotNull(results);
        assertNotNull(results.get("criticalPath"));
        assertNotNull(results.get("totalProjectDuration"));
        assertNotNull(results.get("slackTimes"));
    }


    @Test
    public void testNoCircularDependencies() {
        MapGraph<ActivityNode<String, Integer>, Integer> graph = new MapGraph<>(true);

        ActivityNode<String, Integer> nodeA = new ActivityNode<>("A", "Activity A", 1, "Description A", 0.0, List.of());
        ActivityNode<String, Integer> nodeB = new ActivityNode<>("B", "Activity B", 2, "Description B", 0.0, List.of());
        ActivityNode<String, Integer> nodeC = new ActivityNode<>("C", "Activity C", 3, "Description C", 0.0, List.of());

        graph.addVertex(nodeA);
        graph.addVertex(nodeB);
        graph.addVertex(nodeC);

        graph.addEdge(nodeA, nodeB, 1);
        graph.addEdge(nodeB, nodeC, 1);

        assertFalse(GraphBuilder.hasCircularDependencies(graph));
    }

//    @Test
//    public void testSingleCycle() {
//        MapGraph<ActivityNode<String, Integer>, Integer> graph = new MapGraph<>(true);
//
//        ActivityNode<String, Integer> nodeA = new ActivityNode<>("A", "Activity A", 1, "Description A", 0.0, List.of());
//        ActivityNode<String, Integer> nodeB = new ActivityNode<>("B", "Activity B", 2, "Description B", 0.0, List.of());
//        ActivityNode<String, Integer> nodeC = new ActivityNode<>("C", "Activity C", 3, "Description C", 0.0, List.of());
//
//        graph.addVertex(nodeA);
//        graph.addVertex(nodeB);
//        graph.addVertex(nodeC);
//
//        graph.addEdge(nodeA, nodeB, 1);
//        graph.addEdge(nodeB, nodeC, 1);
//        graph.addEdge(nodeC, nodeA, 1);
//
//        assertTrue(GraphBuilder.hasCircularDependencies(graph));
//    }

//    @Test
//    public void testMultipleCycles() {
//        MapGraph<ActivityNode<String, Integer>, Integer> graph = new MapGraph<>(true);
//
//        ActivityNode<String, Integer> nodeA = new ActivityNode<>("A", "Activity A", 1, "Description A", 0.0, List.of());
//        ActivityNode<String, Integer> nodeB = new ActivityNode<>("B", "Activity B", 2, "Description B", 0.0, List.of());
//        ActivityNode<String, Integer> nodeC = new ActivityNode<>("C", "Activity C", 3, "Description C", 0.0, List.of());
//        ActivityNode<String, Integer> nodeD = new ActivityNode<>("D", "Activity D", 4, "Description D", 0.0, List.of());
//
//        graph.addVertex(nodeA);
//        graph.addVertex(nodeB);
//        graph.addVertex(nodeC);
//        graph.addVertex(nodeD);
//
//        graph.addEdge(nodeA, nodeB, 1);
//        graph.addEdge(nodeB, nodeC, 1);
//        graph.addEdge(nodeC, nodeA, 1);
//        graph.addEdge(nodeC, nodeD, 1);
//        graph.addEdge(nodeD, nodeB, 1);
//
//        assertTrue(GraphBuilder.hasCircularDependencies(graph));
//    }

    @Test
    public void testDisconnectedGraph() {
        MapGraph<ActivityNode<String, Integer>, Integer> graph = new MapGraph<>(true);

        ActivityNode<String, Integer> nodeA = new ActivityNode<>("A", "Activity A", 1, "Description A", 0.0, List.of());
        ActivityNode<String, Integer> nodeB = new ActivityNode<>("B", "Activity B", 2, "Description B", 0.0, List.of());
        ActivityNode<String, Integer> nodeC = new ActivityNode<>("C", "Activity C", 3, "Description C", 0.0, List.of());
        ActivityNode<String, Integer> nodeD = new ActivityNode<>("D", "Activity D", 4, "Description D", 0.0, List.of());

        graph.addVertex(nodeA);
        graph.addVertex(nodeB);
        graph.addVertex(nodeC);
        graph.addVertex(nodeD);

        graph.addEdge(nodeA, nodeB, 1);
        graph.addEdge(nodeC, nodeD, 1);

        assertFalse(GraphBuilder.hasCircularDependencies(graph));
    }


    @Test
    public void testCalculateEarliestFinish() {
        Map<String, Integer> earliestStart = Map.of("A", 0, "B", 3, "C", 3, "D", 7);
        Map<String, Integer> durations = Map.of("A", 3, "B", 4, "C", 2, "D", 5);

        Map<String, Integer> earliestFinish = GraphBuilder.calculateEarliestFinish(earliestStart, durations);

        assertEquals(3, earliestFinish.get("A"));
        assertEquals(7, earliestFinish.get("B"));
        assertEquals(5, earliestFinish.get("C"));
        assertEquals(12, earliestFinish.get("D"));
    }

    @Test
    public void testCalculateLatestStart() {
        Map<String, Integer> latestFinish = Map.of("A", 12, "B", 9, "C", 10, "D", 12);
        Map<String, Integer> durations = Map.of("A", 3, "B", 4, "C", 2, "D", 5);

        Map<String, Integer> latestStart = GraphBuilder.calculateLatestStart(latestFinish, durations);

        assertEquals(9, latestStart.get("A"));
        assertEquals(5, latestStart.get("B"));
        assertEquals(8, latestStart.get("C"));
        assertEquals(7, latestStart.get("D"));
    }
//    @Test
//    public void testSelfLoop() {
//        MapGraph<ActivityNode<String, Integer>, Integer> graph = new MapGraph<>(true);
//
//        ActivityNode<String, Integer> nodeA = new ActivityNode<>("A", "Activity A", 1, "Description A", 0.0, List.of());
//
//        graph.addVertex(nodeA);
//        graph.addEdge(nodeA, nodeA, 1);
//
//        assertTrue(GraphBuilder.hasCircularDependencies(graph));
//    }


    @Test
    public void testBuildPERTGraph() {
        Map<String, ActivityNode<String, Integer>> activityNodeMap = new HashMap<>();

        ActivityNode<String, Integer> nodeA = new ActivityNode<>("A", "Activity A", 1, "Description A", 0.0, List.of());
        ActivityNode<String, Integer> nodeB = new ActivityNode<>("B", "Activity B", 2, "Description B", 0.0, List.of("A"));
        ActivityNode<String, Integer> nodeC = new ActivityNode<>("C", "Activity C", 3, "Description C", 0.0, List.of("A"));
        ActivityNode<String, Integer> nodeD = new ActivityNode<>("D", "Activity D", 4, "Description D", 0.0, List.of("B", "C"));

        activityNodeMap.put("A", nodeA);
        activityNodeMap.put("B", nodeB);
        activityNodeMap.put("C", nodeC);
        activityNodeMap.put("D", nodeD);

        MapGraph<ActivityNode<String, Integer>, Integer> pertGraph = GraphBuilder.buildPERTGraph(activityNodeMap);

        assertNotNull(pertGraph);
        assertEquals(4, pertGraph.numVertices());
        assertEquals(4, pertGraph.numEdges());
    }
    @Test
    public void testCalculateCriticalPath() {
        MapGraph<ActivityNode<String, Integer>, Integer> graph = new MapGraph<>(true);


        ActivityNode<String, Integer> nodeA = new ActivityNode<>("A", "Start", 3, "days", 0, List.of());
        ActivityNode<String, Integer> nodeB = new ActivityNode<>("B", "Task B", 4, "days", 0, List.of("A"));
        ActivityNode<String, Integer> nodeC = new ActivityNode<>("C", "Task C", 2, "days", 0, List.of("A"));
        ActivityNode<String, Integer> nodeD = new ActivityNode<>("D", "Task D", 5, "days", 0, List.of("B", "C"));


        graph.addVertex(nodeA);
        graph.addVertex(nodeB);
        graph.addVertex(nodeC);
        graph.addVertex(nodeD);

        graph.addEdge(nodeA, nodeB, nodeB.getDuration());
        nodeA.addOutgoingEdge(nodeB);
        nodeB.addIncomingEdge(nodeA);
        graph.addEdge(nodeA, nodeC, nodeC.getDuration());
        nodeA.addOutgoingEdge(nodeC);
        nodeC.addIncomingEdge(nodeA);
        graph.addEdge(nodeB, nodeD, nodeD.getDuration());
        nodeB.addOutgoingEdge(nodeD);
        nodeD.addIncomingEdge(nodeB);
        graph.addEdge(nodeC, nodeD, nodeD.getDuration());
        nodeC.addOutgoingEdge(nodeD);
        nodeD.addIncomingEdge(nodeC);

        CriticalPath criticalPath = GraphBuilder.calculateCriticalPath(graph);


        assertNotNull(criticalPath, "O resultado do cálculo do caminho crítico não deve ser nulo.");
        assertEquals(12, criticalPath.getTotalProjectDuration(), "A duração total do projeto deve ser 12 dias.");


        List<ActivityNode<String, Integer>> expectedCriticalPath = List.of(nodeA, nodeB, nodeD);
        assertEquals(expectedCriticalPath, criticalPath.getCriticalPath(),
                "Os nós no caminho crítico devem ser [A, B, D].");


        Map<String, Integer> expectedEarliestStart = Map.of(
                "A", 0,
                "B", 3,
                "C", 3,
                "D", 7
        );
        assertEquals(expectedEarliestStart, criticalPath.getEarliestStart(),
                "Os tempos de início mais cedo devem estar corretos.");

        Map<String, Integer> expectedEarliestFinish = Map.of(
                "A", 3,
                "B", 7,
                "C", 5,
                "D", 12
        );
        assertEquals(expectedEarliestFinish, criticalPath.getEarliestFinish(),
                "Os tempos de término mais cedo devem estar corretos.");
    }
    @Test
    public void topologicalSortTest(){
        MapGraph<ActivityNode<String, Integer>, Integer> graph = new MapGraph<>(true);


        ActivityNode<String, Integer> nodeA = new ActivityNode<>("A", "Start", 3, "days", 0, List.of());
        ActivityNode<String, Integer> nodeB = new ActivityNode<>("B", "Task B", 4, "days", 0, List.of("A"));
        ActivityNode<String, Integer> nodeC = new ActivityNode<>("C", "Task C", 2, "days", 0, List.of("A"));
        ActivityNode<String, Integer> nodeD = new ActivityNode<>("D", "Task D", 5, "days", 0, List.of("B", "C"));


        graph.addVertex(nodeA);
        graph.addVertex(nodeB);
        graph.addVertex(nodeC);
        graph.addVertex(nodeD);

        graph.addEdge(nodeA, nodeB, nodeB.getDuration());
        nodeA.addOutgoingEdge(nodeB);
        nodeB.addIncomingEdge(nodeA);
        graph.addEdge(nodeA, nodeC, nodeC.getDuration());
        nodeA.addOutgoingEdge(nodeC);
        nodeC.addIncomingEdge(nodeA);
        graph.addEdge(nodeB, nodeD, nodeD.getDuration());
        nodeB.addOutgoingEdge(nodeD);
        nodeD.addIncomingEdge(nodeB);
        graph.addEdge(nodeC, nodeD, nodeD.getDuration());
        nodeC.addOutgoingEdge(nodeD);
        nodeD.addIncomingEdge(nodeC);

        List<ActivityNode<String, Integer>> sortedNodes = GraphBuilder.topologicalSort(graph);

        assertNotNull(sortedNodes, "O resultado da ordenação topológica não deve ser nulo.");
        assertEquals(4, sortedNodes.size(), "A ordenação topológica deve conter todos os nós do grafo.");

        assertTrue(sortedNodes.indexOf(nodeA) < sortedNodes.indexOf(nodeB),
                "O nó A deve preceder o nó B.");
        assertTrue(sortedNodes.indexOf(nodeA) < sortedNodes.indexOf(nodeC),
                "O nó A deve preceder o nó C.");
        assertTrue(sortedNodes.indexOf(nodeB) < sortedNodes.indexOf(nodeD),
                "O nó B deve preceder o nó D.");
        assertTrue(sortedNodes.indexOf(nodeC) < sortedNodes.indexOf(nodeD),
                "O nó C deve preceder o nó D.");
    }
}