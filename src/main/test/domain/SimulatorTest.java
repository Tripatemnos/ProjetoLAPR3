package domain;

import ESINF.domain.Time;
import ESINF.domain.Workstation;
import ESINF.simulator.Simulator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import java.io.FileNotFoundException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class SimulatorTest {

    private Simulator simulator;

    @BeforeEach
    void setUp() throws FileNotFoundException {
        simulator = new Simulator("src/main/test/resources/articles_test.csv", "src/main/test/resources/workstations_test.csv");
        simulator.processItems();
    }

//    @Test
//    void testProcessItems() {
//        simulator.processItems();
//        assertEquals(0, simulator.operationQueues.size());
//    }

    @Test
    void testMachineOperation() {
        Assertions.assertFalse(simulator.machinesByOperation.isEmpty());

        Set<String> expectedCutMachines = new HashSet<>(List.of("ws11", "ws12", "ws13"));
        Set<String> expectedPolishMachines = new HashSet<>(List.of("ws41", "ws42", "ws43", "ws44"));
        Set<String> expectedVarnishMachines = new HashSet<>(List.of("ws51", "ws52", "ws53", "ws54", "ws55", "ws56"));
        Set<String> expectedPackMachines = new HashSet<>(List.of("ws61", "ws62"));


        for (Map.Entry<String, Set<String>> entry : simulator.machinesByOperation.entrySet()) {
            switch (entry.getKey()) {
                case "CUT":
                    Assertions.assertEquals(expectedCutMachines, simulator.machinesByOperation.get("CUT"));
                    break;
                case "POLISH":
                    Assertions.assertEquals(expectedPolishMachines, simulator.machinesByOperation.get("POLISH"));
                    break;
                case "VARNISH":
                    Assertions.assertEquals(expectedVarnishMachines, simulator.machinesByOperation.get("VARNISH"));
                    break;
                case "PACK":
                    Assertions.assertEquals(expectedPackMachines, simulator.machinesByOperation.get("PACK"));
                    break;
            }
        }
    }
    @Test
    void testExecutionTimeByOperation() {
        Time expectedCutTime = new Time(75);
        Time expectedPolishTime = new Time(231);
        Time expectedVarnishTime = new Time(948);
        Time expectedPackTime = new Time(390);

        Assertions.assertFalse(simulator.executionTimeByOperation.isEmpty());

        for (Map.Entry<String, Time> entry : simulator.executionTimeByOperation.entrySet()) {
            switch (entry.getKey()) {
                case "CUT":
                    Assertions.assertEquals(expectedCutTime, entry.getValue());
                    break;
                case "POLISH":
                    Assertions.assertEquals(expectedPolishTime, entry.getValue());
                    break;
                case "VARNISH":
                    Assertions.assertEquals(expectedVarnishTime, entry.getValue());
                    break;
                case "PACK":
                    Assertions.assertEquals(expectedPackTime, entry.getValue());
                    break;
            }
        }
    }

    @Test
    void testMachineFlowDependencies() {
        // Assuming the method returns a Map<String, List<String>> representing the dependencies
        Map<String, List<String>> dependencies = simulator.getMachineFlowDependencies();

        // Define expected dependencies
        Map<String, List<String>> expectedDependencies = Map.of(
                "CUT", List.of("POLISH"),
                "POLISH", List.of("VARNISH"),
                "VARNISH", List.of("PACK"),
                "PACK", List.of()
        );

        // Assert that the actual dependencies match the expected ones
        assertEquals(expectedDependencies, dependencies);
    }
}