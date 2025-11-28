package ESINF.Tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Map;



import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductionCalculatorTest {

    private ProductionCalculator calculator;
    private TreeNode root;

    @BeforeEach
    public void setUp() {
        calculator = new ProductionCalculator();
        root = new TreeNode("Operation1", 5);
        TreeNode item1 = new TreeNode("Item1", 10);
        TreeNode item2 = new TreeNode("Item2", 20);
        TreeNode operation2 = new TreeNode("Operation2", 15);
        root.addChild(item1);
        root.addChild(item2);
        root.addChild(operation2);
    }

    @Test
    public void testCalculate() {
        calculator.calculate(root);
        assertEquals(10, calculator.getMaterialQuantities().get("Item1"));
        assertEquals(20, calculator.getMaterialQuantities().get("Item2"));
        assertEquals(5, calculator.getOperationTimes().get("Operation1"));
        assertEquals(15, calculator.getOperationTimes().get("Operation2"));
    }

    @Test
    public void testGetMaterialQuantities() {
        calculator.calculate(root);
        assertEquals(2, calculator.getMaterialQuantities().size());
        assertEquals(10, calculator.getMaterialQuantities().get("Item1"));
        assertEquals(20, calculator.getMaterialQuantities().get("Item2"));
    }

    @Test
    public void testGetOperationTimes() {
        calculator.calculate(root);
        assertEquals(2, calculator.getOperationTimes().size());
        assertEquals(5, calculator.getOperationTimes().get("Operation1"));
        assertEquals(15, calculator.getOperationTimes().get("Operation2"));
    }


    @Test
    public void testDisplayResults() {
        calculator.calculate(root);

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        System.out.println("Total Quantities per Material:");
        for (Map.Entry<String, Double> entry : calculator.getMaterialQuantities().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nTotal Times per Operation:");
        for (Map.Entry<String, Double> entry : calculator.getOperationTimes().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " units");
        }

        System.setOut(originalOut);

        String expectedOutput = "Total Quantities per Material:\n" +
        "Item1: 10.0\n" +
        "Item2: 20.0\n" +
        "\nTotal Times per Operation:\n" +
        "Operation1: 5.0 units\n" +
        "Operation2: 15.0 units\n";

        assertEquals(expectedOutput, outContent.toString());
    }
}