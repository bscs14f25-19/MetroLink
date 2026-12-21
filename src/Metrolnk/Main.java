
package Metrolnk;


import java.util.*;

public class Main {

    static Scanner input = new Scanner(System.in);

    static CityGraph graph = new CityGraph();

    static HashTable hashTable = new HashTable();

    static GraphAlgorithms algorithms;

    public static void main(String[] args) {

        try {
            CityFileReader.load("data/city.txt", graph, hashTable);
        }
        catch (Exception e) {
            System.out.println("Error loading city file: " + e.getMessage());
            return;
        }

        algorithms = new GraphAlgorithms(graph);

        System.out.println("\n==================================");
        System.out.println("       METROLINK");
        System.out.println("  SMART CITY NETWORK PLANNER");
        System.out.println("==================================");

        int choice;

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Location Directory (Hashing)");
            System.out.println("2. City Map (Graph)");
            System.out.println("3. Network Check (BFS & DFS)");
            System.out.println("4. Fibre Network Planner (MST)");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner (Floyd-Warshall)");
            System.out.println("0. Exit");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    locationDirectory();
                    break;

                case 2:
                    cityMap();
                    break;

                case 3:
                    networkCheck();
                    break;

                case 4:
                    fibrePlanner();
                    break;

                case 5:
                    emergencyDispatch();
                    break;

                case 6:
                    fireStationPlanner();
                    break;

                case 0:
                    System.out.println("Thank you for using MetroLink!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // SAFE INPUT METHODS

    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextInt())
                return input.nextInt();

            System.out.println("Enter a valid integer.");
            input.next();
        }
    }

    static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextDouble()) {

                double value = input.nextDouble();

                if (Double.isFinite(value))
                    return value;
            }

            System.out.println("Enter a valid number.");
            input.nextLine();
        }
    }

    static String readName(String message) {

        System.out.print(message);
        return input.next().trim();
    }

    static int getLocationIndex(String message) {

        String name = readName(message);

        int index = graph.getIndex(name);

        if (index == -1)
            System.out.println("Location not found.");

        return index;
    }

    // MODULE 1: LOCATION DIRECTORY

    static void locationDirectory() {

        int choice;

        do {

            System.out.println("\n===== LOCATION DIRECTORY =====");
            System.out.println("1. Search Location");
            System.out.println("2. Add Location");
            System.out.println("3. Delete Location");
            System.out.println("4. Display Hash Table");
            System.out.println("0. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1: {

                    String name = readName("Location name: ");

                    int index = graph.getIndex(name);

                    if (index == -1 || !hashTable.search(name)) {
                        System.out.println("Location not found.");
                        break;
                    }

                    Location location = graph.getLocation(index);

                    location.display();

                    System.out.println("Connected Roads:");

                    for (Road r : graph.getAdj(index)) {

                        System.out.println(
                            graph.getLocation(r.getDestination()).getName()
                            + " - " + r.getDistance() + " km");
                    }

                    break;
                }

                case 2: {

                    String name = readName("New location name: ");

                    String typeInput = readName("Type (H/N): ");

                    if (typeInput.length() != 1) {
                        System.out.println("Invalid type.");
                        break;
                    }

                    char type = Character.toUpperCase(typeInput.charAt(0));

                    int index = graph.addLocation(name, type);

                    if (index != -1) {
                        hashTable.insert(name);
                        System.out.println("Location added successfully.");
                    } else {
                        System.out.println("Invalid or duplicate location.");
                    }

                    break;
                }

                case 3: {

                    String name = readName("Location to delete: ");

                    if (graph.removeLocation(name)) {
                        hashTable.delete(name);
                        System.out.println("Location deleted.");
                    } else {
                        System.out.println("Location not found.");
                    }

                    break;
                }

                case 4:
                    hashTable.display();
                    hashTable.displayStatistics();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // MODULE 2: CITY MAP

    static void cityMap() {

        int choice;

        do {

            System.out.println("\n========== CITY MAP ==========");
            System.out.println("1. Display Adjacency List");
            System.out.println("2. Display Adjacency Matrix");
            System.out.println("3. Add Road");
            System.out.println("4. Remove Road");
            System.out.println("5. Display City Statistics");
            System.out.println("0. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    graph.displayAdjList();
                    break;

                case 2:
                    graph.displayMatrix();
                    break;

                case 3: {

                    int s = getLocationIndex("From: ");
                    if (s == -1) break;

                    int d = getLocationIndex("To: ");
                    if (d == -1) break;

                    double distance = readDouble("Distance (km): ");

                    if (graph.addRoad(s, d, distance))
                        System.out.println("Road added.");
                    else
                        System.out.println("Invalid or duplicate road.");

                    break;
                }

                case 4: {

                    int s = getLocationIndex("From: ");
                    if (s == -1) break;

                    int d = getLocationIndex("To: ");
                    if (d == -1) break;

                    if (graph.removeRoad(s, d))
                        System.out.println("Road removed.");
                    else
                        System.out.println("Road not found.");

                    break;
                }

                case 5:
                    graph.displayStats();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // MODULE 3: NETWORK CHECK

    static void networkCheck() {

        int choice;

        do {

            System.out.println("\n========== NETWORK CHECK ==========");
            System.out.println("1. BFS");
            System.out.println("2. DFS");
            System.out.println("3. Check Connectivity");
            System.out.println("4. Fewest Roads Between Locations");
            System.out.println("0. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1: {

                    int start = getLocationIndex("Starting location: ");

                    if (start != -1)
                        algorithms.bfs(start);

                    break;
                }

                case 2: {

                    int start = getLocationIndex("Starting location: ");

                    if (start != -1)
                        algorithms.dfs(start);

                    break;
                }

                case 3:
                    algorithms.connectedComponents();
                    break;

                case 4: {

                    int start = getLocationIndex("Starting location: ");
                    if (start == -1) break;

                    int end = getLocationIndex("Destination: ");
                    if (end == -1) break;

                    algorithms.fewestRoads(start, end);

                    break;
                }

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // MODULE 4: FIBRE NETWORK PLANNER

    static void fibrePlanner() {

        int choice;

        do {

            System.out.println("\n===== FIBRE NETWORK PLANNER =====");
            System.out.println("1. Kruskal Algorithm");
            System.out.println("2. Prim Algorithm");
            System.out.println("0. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    algorithms.kruskal();
                    break;

                case 2: {

                    int start = getLocationIndex("Central office: ");

                    if (start != -1)
                        algorithms.prim(start);

                    break;
                }

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // MODULE 5: EMERGENCY DISPATCH

    static void emergencyDispatch() {

        int emergency = getLocationIndex("Emergency location: ");

        if (emergency == -1)
            return;

        System.out.println("\nBEFORE ROAD CLOSURE:");

        GraphAlgorithms.PathResult before =
            nearestHospitalResult(emergency);

        if (before == null) {
            System.out.println("No hospital can reach this location.");
            return;
        }

        displayEmergencyResult(before);

        int s = getLocationIndex("Road closure - From: ");
        if (s == -1) return;

        int d = getLocationIndex("Road closure - To: ");
        if (d == -1) return;

        if (!graph.removeRoad(s, d)) {
            System.out.println("Road not found. No road was closed.");
            return;
        }

        System.out.println("\nROAD CLOSED SUCCESSFULLY.");

        System.out.println("\nAFTER ROAD CLOSURE:");

        GraphAlgorithms.PathResult after =
            nearestHospitalResult(emergency);

        if (after == null) {
            System.out.println("No hospital can reach this location.");
        } else {
            displayEmergencyResult(after);

            double difference = after.distance - before.distance;

            System.out.println("Change in distance: " +
                String.format("%.2f", difference) + " km");
        }
    }

    static GraphAlgorithms.PathResult nearestHospitalResult(int emergency) {

        GraphAlgorithms.PathResult best = null;

        for (int i = 0; i < graph.size(); i++) {

            if (graph.getLocation(i).getType() == 'H') {

                GraphAlgorithms.PathResult result =
                    algorithms.dijkstra(i, emergency);

                if (result != null &&
                    (best == null || result.distance < best.distance)) {
                    best = result;
                }
            }
        }

        return best;
    }

    static void displayEmergencyResult(
        GraphAlgorithms.PathResult result) {

        System.out.print("Route: ");

        for (int i = 0; i < result.path.size(); i++) {

            if (i > 0)
                System.out.print(" -> ");

            System.out.print(
                graph.getLocation(result.path.get(i)).getName());
        }

        System.out.println();
        System.out.println("Distance: " + result.distance + " km");
    }

    // MODULE 6: FIRE STATION PLANNER

    static void fireStationPlanner() {

        GraphAlgorithms.FloydResult result =
            algorithms.floydWarshall();

        int choice;

        do {

            System.out.println("\n===== FIRE STATION PLANNER =====");
            System.out.println("1. Display All-Pairs Distance Table");
            System.out.println("2. Find Shortest Path");
            System.out.println("3. Recommend Fire Station Location");
            System.out.println("0. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    algorithms.displayFloyd(result);
                    break;

                case 2: {

                    int s = getLocationIndex("Starting location: ");
                    if (s == -1) break;

                    int d = getLocationIndex("Destination: ");
                    if (d == -1) break;

                    algorithms.floydPath(result, s, d);

                    break;
                }

                case 3:
                    algorithms.recommendFireStation(result);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }
}
