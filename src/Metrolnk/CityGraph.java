package Metrolnk;

import java.util.*;

public class CityGraph {

    private ArrayList<Location> locations;
    private ArrayList<Road> roads;
    private ArrayList<ArrayList<Road>> adjList;
    private double[][] matrix;

    private static final double INF = Double.POSITIVE_INFINITY;

    public CityGraph() {
        locations = new ArrayList<>();
        roads = new ArrayList<>();
        adjList = new ArrayList<>();
        matrix = new double[0][0];
    }

    public int addLocation(String name, char type) {

        if (getIndex(name) != -1 ||
            (type != 'H' && type != 'N')) {
            return -1;
        }

        locations.add(new Location(name, type));
        rebuildGraph();
        return locations.size() - 1;
    }

    public boolean removeLocation(String name) {

        int index = getIndex(name);

        if (index == -1) return false;

        locations.remove(index);

        ArrayList<Road> updated = new ArrayList<>();

        for (Road r : roads) {
            if (r.getSource() != index &&
                r.getDestination() != index) {

                int s = r.getSource();
                int d = r.getDestination();

                if (s > index) s--;
                if (d > index) d--;

                updated.add(new Road(s, d, r.getDistance()));
            }
        }

        roads = updated;
        rebuildGraph();
        return true;
    }

    public int getIndex(String name) {

        for (int i = 0; i < locations.size(); i++) {
            if (locations.get(i).getName().equalsIgnoreCase(name))
                return i;
        }

        return -1;
    }

    public Location getLocation(int index) {
        return locations.get(index);
    }

    public ArrayList<Location> getLocations() {
        return locations;
    }

    public ArrayList<Road> getRoads() {
        return roads;
    }

    public int size() {
        return locations.size();
    }

    public int roadCount() {
        return roads.size();
    }

    public boolean addRoad(int s, int d, double distance) {

        if (s < 0 || d < 0 || s >= size() ||
            d >= size() || s == d ||
            distance <= 0 || !Double.isFinite(distance))
            return false;

        for (Road r : roads) {
            if ((r.getSource() == s && r.getDestination() == d) ||
                (r.getSource() == d && r.getDestination() == s))
                return false;
        }

        roads.add(new Road(s, d, distance));
        rebuildGraph();
        return true;
    }

    public boolean removeRoad(int s, int d) {

        for (int i = 0; i < roads.size(); i++) {

            Road r = roads.get(i);

            if ((r.getSource() == s && r.getDestination() == d) ||
                (r.getSource() == d && r.getDestination() == s)) {

                roads.remove(i);
                rebuildGraph();
                return true;
            }
        }

        return false;
    }

    private void rebuildGraph() {

        int n = size();

        adjList = new ArrayList<>();

        for (int i = 0; i < n; i++)
            adjList.add(new ArrayList<>());

        matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(matrix[i], INF);
            matrix[i][i] = 0;
        }

        for (Road r : roads) {

            int s = r.getSource();
            int d = r.getDestination();
            double w = r.getDistance();

            adjList.get(s).add(r);
            adjList.get(d).add(new Road(d, s, w));

            matrix[s][d] = w;
            matrix[d][s] = w;
        }
    }

    public ArrayList<Road> getAdj(int index) {
        return adjList.get(index);
    }

    public double[][] getMatrix() {
        return matrix;
    }

    public void displayAdjList() {

        System.out.println("\nADJACENCY LIST");

        for (int i = 0; i < size(); i++) {

            System.out.print(getLocation(i).getName() + " -> ");

            for (Road r : adjList.get(i)) {
                System.out.print(
                    getLocation(r.getDestination()).getName()
                    + "(" + r.getDistance() + " km), ");
            }

            System.out.println();
        }
    }

    public void displayMatrix() {

        System.out.println("\nADJACENCY MATRIX");

        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {

                if (matrix[i][j] == INF)
                    System.out.printf("%10s", "INF");
                else
                    System.out.printf("%10.1f", matrix[i][j]);
            }

            System.out.println();
        }
    }

    public void displayStats() {

        System.out.println("Locations: " + size());
        System.out.println("Roads: " + roadCount());

        int max = -1;
        int busiest = -1;

        for (int i = 0; i < size(); i++) {

            int degree = adjList.get(i).size();

            if (degree > max) {
                max = degree;
                busiest = i;
            }
        }

        if (busiest != -1) {
            System.out.println("Busiest Junction: " +
                getLocation(busiest).getName());
            System.out.println("Connected Roads: " + max);
        }
    }
}
