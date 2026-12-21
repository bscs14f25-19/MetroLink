package Metrolnk;




import java.io.*;
import java.util.*;

public class CityFileReader {

    public static void load(
        String filename,
        CityGraph graph,
        HashTable hashTable
    ) throws IOException {

        try (Scanner sc = new Scanner(new File(filename))) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            // Load locations
            for (int i = 0; i < n; i++) {

                String name = sc.next();
                char type = sc.next().charAt(0);

                if (type != 'H' && type != 'N') {
                    throw new IOException("Invalid location type");
                }

                int index = graph.addLocation(name, type);

                if (index == -1) {
                    throw new IOException(
                        "Duplicate or invalid location: " + name
                    );
                }

                hashTable.insert(name);
            }

            // Load roads using HashTable
            for (int i = 0; i < m; i++) {

                String from = sc.next();
                String to = sc.next();
                double distance = sc.nextDouble();

                int source = hashTable.getGraphIndex(from, graph);
                int destination = hashTable.getGraphIndex(to, graph);

                if (source == -1 || destination == -1) {
                    throw new IOException(
                        "Location not found in HashTable"
                    );
                }

                if (!graph.addRoad(source, destination, distance)) {
                    throw new IOException(
                        "Invalid or duplicate road: " + from + " - " + to
                    );
                }
            }

            System.out.println("City data loaded successfully!");
            System.out.println("Total Locations: " + n);
            System.out.println("Total Roads: " + m);
        }
    }
}

