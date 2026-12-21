package Metrolnk;


import java.util.LinkedList;

public class HashTable {

    private static final int SIZE = 20;

    private LinkedList<String>[] table;
    private int totalElements;
    private int collisions;

    @SuppressWarnings("unchecked")
    public HashTable() {
        table = new LinkedList[SIZE];

        for (int i = 0; i < SIZE; i++) {
            table[i] = new LinkedList<>();
        }

        totalElements = 0;
        collisions = 0;
    }

    // Hash function
    private int hashFunction(String key) {
        int hash = 0;

        for (int i = 0; i < key.length(); i++) {
            hash = (hash * 31 + key.charAt(i)) % SIZE;
        }

        return Math.abs(hash);
    }

    // Insert a location
    public void insert(String key) {

        if (key == null || key.isEmpty()) {
            return;
        }

        int index = hashFunction(key);

        // Avoid duplicate entries
        if (table[index].contains(key)) {
            return;
        }

        // Count collision when bucket is already occupied
        if (!table[index].isEmpty()) {
            collisions++;
        }

        table[index].add(key);
        totalElements++;
    }

    // Search for a location
    public boolean search(String key) {

        if (key == null || key.isEmpty()) {
            return false;
        }

        int index = hashFunction(key);

        return table[index].contains(key);
    }

    // Delete a location
    public boolean delete(String key) {

        if (key == null || key.isEmpty()) {
            return false;
        }

        int index = hashFunction(key);

        boolean removed = table[index].remove(key);

        if (removed) {
            totalElements--;
        }

        return removed;
    }

    // Get graph index using HashTable
    public int getGraphIndex(String key, CityGraph graph) {

        if (!search(key)) {
            return -1;
        }

        return graph.getIndex(key);
    }

    // Display hash table
    public void display() {

        System.out.println("\n========== HASH TABLE ==========");

        for (int i = 0; i < SIZE; i++) {

            System.out.print("Index " + i + ": ");

            if (table[i].isEmpty()) {
                System.out.println("Empty");
            } else {
                for (String name : table[i]) {
                    System.out.print(name + " -> ");
                }

                System.out.println("NULL");
            }
        }
    }

    // Display statistics
    public void displayStatistics() {

        System.out.println("\n========== HASH TABLE STATISTICS ==========");

        System.out.println("Total Locations: " + totalElements);
        System.out.println("Table Size: " + SIZE);
        System.out.println("Total Collisions: " + collisions);

        double loadFactor = (double) totalElements / SIZE;

        System.out.println("Load Factor: " + loadFactor);
    }
}