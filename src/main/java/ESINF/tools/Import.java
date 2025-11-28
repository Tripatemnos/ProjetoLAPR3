package ESINF.tools;

import ESINF.Graph.ActivityNode;
import ESINF.domain.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

/**
 * The type Import.
 */
public class Import {

    /**
     * Import items list.
     *
     * @param path the path
     * @return the list
     * @throws FileNotFoundException the file not found exception
     */
    public static List<Article> importArticle(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine();

        List<Article> articles = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                String[] parts = line.split(";");
                int productId = Integer.parseInt(parts[0]);
                Priority priority;

                switch (parts[1].toUpperCase()) {
                    case "LOW":
                        priority = Priority.LOW;
                        break;
                    case "NORMAL":
                        priority = Priority.NORMAL;
                        break;
                    case "HIGH":
                        priority = Priority.HIGH;
                        break;
                    default:
                        priority = null;
                }

                LinkedList<String> operations = new LinkedList<>();
                for (int i = 2; i < parts.length; i++) {
                    operations.add(parts[i]);
                }

                articles.add(new Article(productId, priority, operations));
            }
        }
        sc.close();
        return articles;
    }

    /**
     * Import workstations map.
     *
     * @param path the path
     * @return the map
     * @throws FileNotFoundException the file not found exception
     */
    public static Map<String, PriorityQueue<Workstation>> importWorkstations(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine();

        Map<String, PriorityQueue<Workstation>> workstations = new HashMap<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                String[] parts = line.split(";");
                String workstationId = parts[0];
                String operation = parts[1];
                Time time = new Time(Integer.parseInt(parts[2]));

                Workstation workstation = new Workstation(workstationId, operation, time);

                workstations.computeIfAbsent(operation, k -> new PriorityQueue<>(WorkstationComparator.compareByTime()))
                        .add(workstation);

            }
        }
        sc.close();
        return workstations;
    }

    /**
     * Import items map.
     *
     * @param path the path
     * @return the map
     * @throws FileNotFoundException the file not found exception
     */
    /**
     * Import operations list.
     *
     * @param path the path
     * @return the list
     * @throws FileNotFoundException the file not found exception
     */
    public static List<Operation> importOperations(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine(); // Skip header line

        List<Operation> operations = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                String[] parts = line.split(";");
                int operationId = Integer.parseInt(parts[0]);
                String operationName = parts[1];
                operations.add(new Operation(operationId, operationName));
            }
        }
        sc.close();
        return operations;
    }

    /**
     * Import items list.
     *
     * @param path the path
     * @return the list
     * @throws FileNotFoundException the file not found exception
     */
    public static List<Item> importItems(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine(); // Skip header line

        List<Item> items = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                String[] parts = line.split(";");
                int itemId = Integer.parseInt(parts[0]);
                String itemName = parts[1];
                items.add(new Item(itemId, itemName));
            }
        }
        sc.close();
        return items;
    }

    /**
     * Import boo list. BOO stands for Bill of Operations
     *
     * @param path
     * @return
     * @throws FileNotFoundException
     */
    public static List<BOO> importBOO(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine(); // Skip header line

        List<BOO> booList = new ArrayList<>();

        List<Integer> operation;
        List<Integer> operationQuantity;
        List<Integer> nextItemID;
        List<Double> nextItemQuantity;

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                operation = new ArrayList<>();
                operationQuantity = new ArrayList<>();
                nextItemID = new ArrayList<>();
                nextItemQuantity = new ArrayList<>();

                String[] parts = line.split(";");
                int operationId = Integer.parseInt(parts[0]);
                int itemID = Integer.parseInt(parts[1]);
                int itemQuantity = Integer.parseInt(parts[2]);

                for (int i = 3; i < parts.length; i++) {
                    if (parts[i].equals("(")) {
                        i++;
                        while (!parts[i].equals(")")) {
                            int op = parts[i].isEmpty() ? 0 : Integer.parseInt(parts[i]);
                            int opQT = parts[i + 1].isEmpty() ? 0 : Integer.parseInt(parts[i + 1]);
                            if (op != 0) {
                                operation.add(op);
                                operationQuantity.add(opQT);
                            }
                            i += 2;
                        }
                        i++;
                    }
                    if (parts[i].equals("(")) {
                        i++;
                        while (!parts[i].equals(")")) {
                            int it = parts[i].isEmpty() ? 0 : Integer.parseInt(parts[i]);
                            double itQT = parts[i + 1].isEmpty() ? 0 : Double.parseDouble(parts[i + 1].replace(',', '.'));
                            if (it != 0) {
                                nextItemID.add(it);
                                nextItemQuantity.add(itQT);
                            }
                            i += 2;
                        }
                    }
                }
                BOO boo = new BOO(operationId, itemID, itemQuantity, operation, operationQuantity, nextItemID, nextItemQuantity);
                booList.add(boo);
            }
        }
        sc.close();
        return booList;
    }

    public static List<Task> importTasks(String path) throws FileNotFoundException {
        List<Task> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(new File(path));

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            String id = parts[0];
            String name = parts[1];
            int duration = Integer.parseInt(parts[2]);
            String unit = parts[3];
            int cost = Integer.parseInt(parts[4]);
            List<String> dependencies = Arrays.asList(parts[5].replace("\"", "").split(","));

            Task task = new Task(id, name, duration, unit, cost, dependencies);
            tasks.add(task);
        }

        scanner.close();
        return tasks;
    }

    public static List<BOO2> importBoo2(String booPath, String opPath, String itemPath) throws FileNotFoundException {
        // Import operations and items
        List<Operation2> operations = importOperations2(opPath);
        List<Item2> items = importItems2(itemPath);

        // Create maps for quick lookup
        Map<Integer, Operation2> operationMap = operations.stream()
                .collect(Collectors.toMap(Operation2::getOperationId, op -> op));
        Map<Integer, Item2> itemMap = items.stream()
                .collect(Collectors.toMap(Item2::getItemId, it -> it));

        List<BOO2> booList = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(booPath), StandardCharsets.UTF_8.name())) {
            // Skip header line
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                processLine(line, operationMap, itemMap, booList);
            }
        }
        return booList;
    }

    private static void processLine(String line, Map<Integer, Operation2> operationMap, Map<Integer, Item2> itemMap, List<BOO2> booList) {
        String[] parts = line.split(";");

        // Ensure parts are not empty before parsing
        if (parts[0].isEmpty() || parts[1].isEmpty() || parts[2].isEmpty()) {
            System.err.println("Error: One of the required fields is empty in line: " + line);
            return;
        }

        // Get operation and item details from the maps
        Operation2 operation = operationMap.get(Integer.parseInt(parts[0]));
        Item2 item = itemMap.get(Integer.parseInt(parts[1]));

        // Set the quantities from the booPath
        double quantity = Double.parseDouble(parts[2]);
        operation.setQuantity(quantity);
        item.setQuantity(quantity);

        // Parse dependent operations and items
        List<Operation2> dependentOperations = new ArrayList<>();
        List<Item2> dependentItems = new ArrayList<>();

        int i = 3;
        if (i < parts.length && parts[i].equals("(")) {
            i++;
            while (i < parts.length && !parts[i].equals(")")) {
                if (!parts[i].isEmpty() && !parts[i + 1].isEmpty()) {
                    int depOpId = Integer.parseInt(parts[i]);
                    double depOpQty = Double.parseDouble(parts[i + 1]);
                    Operation2 depOp = operationMap.get(depOpId);
                    depOp.setQuantity(depOpQty);
                    dependentOperations.add(depOp);
                }
                i += 2;
            }
            i++;
        }

        if (i < parts.length && parts[i].equals("(")) {
            i++;
            while (i < parts.length && !parts[i].equals(")")) {
                if (!parts[i].isEmpty() && !parts[i + 1].isEmpty()) {
                    int depItemId = Integer.parseInt(parts[i]);
                    double depItemQty = Double.parseDouble(parts[i + 1].replace(',', '.'));
                    Item2 depItem = itemMap.get(depItemId);
                    depItem.setQuantity(depItemQty);
                    dependentItems.add(depItem);
                }
                i += 2;
            }
        }

        // Create BOO2 object
        BOO2 boo = new BOO2(operation, item, dependentOperations, dependentItems);
        booList.add(boo);
    }

    public static List<Item2> importItems2(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine(); // Skip header line

        List<Item2> items = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                String[] parts = line.split(";");
                int itemId = Integer.parseInt(parts[0]);
                String itemName = parts[1];
                double quantity = 0;
                items.add(new Item2(itemId, itemName, quantity));
            }
        }
        sc.close();
        return items;
    }

    public static List<Operation2> importOperations2(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine(); // Skip header line

        List<Operation2> operations = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                String[] parts = line.split(";");
                int operationId = Integer.parseInt(parts[0]);
                String operationName = parts[1];
                double quantity = 0;
                operations.add(new Operation2(operationId, operationName, quantity));
            }
        }
        sc.close();
        return operations;
    }

    public static List<ActivityNode<String, Integer>> importActivities(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine(); // Skip header line

        List<ActivityNode<String, Integer>> activities = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String activKey = parts[0];
                    String descr = parts[1];
                    int duration = Integer.parseInt(parts[2]);
                    String durationUnit = parts[3];
                    double totCost = Double.parseDouble(parts[4]);
                    // List<String> predecessors = parts.length > 5 ? Arrays.asList(parts[5].split("\\s*,\\s*")) : new ArrayList<>();
                    List<String> predecessors = new ArrayList<>();
                    for(int i=5; i< parts.length; i++){
                        predecessors.add(parts[i].replace("\"", ""));
                    }

                    ActivityNode<String, Integer> activityNode = new ActivityNode<>(activKey, descr, duration, durationUnit, totCost, predecessors);
                    activities.add(activityNode);
                } else {
                    System.err.println("Skipping invalid line: " + line);
                }
            }
        }
        sc.close();
        return activities;
    }


}



