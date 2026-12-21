package Metrolnk;

import java.util.*;

public class GraphAlgorithms {

    private CityGraph graph;

    private static final double INF = Double.POSITIVE_INFINITY;

    public GraphAlgorithms(CityGraph graph) {
        this.graph = graph;
    }

    // MODULE 3: BFS

    public void bfs(int start) {

        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {

            int u = queue.remove();

            System.out.print(graph.getLocation(u).getName() + " ");

            for (Road r : graph.getAdj(u)) {

                int v = r.getDestination();

                if (!visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }

        System.out.println();
    }

    // MODULE 3: DFS

    private void dfsVisit(int u, boolean[] visited) {

        visited[u] = true;

        System.out.print(graph.getLocation(u).getName() + " ");

        for (Road r : graph.getAdj(u)) {

            int v = r.getDestination();

            if (!visited[v])
                dfsVisit(v, visited);
        }
    }

    public void dfs(int start) {

        boolean[] visited = new boolean[graph.size()];

        System.out.print("DFS: ");

        dfsVisit(start, visited);

        System.out.println();
    }

    // MODULE 3: CONNECTED COMPONENTS

    public void connectedComponents() {

        boolean[] visited = new boolean[graph.size()];
        int components = 0;

        for (int i = 0; i < graph.size(); i++) {

            if (!visited[i]) {

                components++;

                System.out.print("Area " + components + ": ");

                componentDFS(i, visited);

                System.out.println();
            }
        }

        if (components == 1)
            System.out.println("The city is connected.");
        else
            System.out.println("The city is NOT connected. Areas: " + components);
    }

    private void componentDFS(int u, boolean[] visited) {

        visited[u] = true;

        System.out.print(graph.getLocation(u).getName() + " ");

        for (Road r : graph.getAdj(u)) {

            int v = r.getDestination();

            if (!visited[v])
                componentDFS(v, visited);
        }
    }

    // MODULE 3: FEWEST ROADS

    public void fewestRoads(int start, int end) {

        int n = graph.size();

        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {

            int u = queue.remove();

            if (u == end)
                break;

            for (Road r : graph.getAdj(u)) {

                int v = r.getDestination();

                if (!visited[v]) {

                    visited[v] = true;
                    parent[v] = u;
                    queue.add(v);
                }
            }
        }

        if (!visited[end]) {
            System.out.println("No route exists.");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();

        for (int v = end; v != -1; v = parent[v])
            path.add(v);

        Collections.reverse(path);

        System.out.println("Fewest roads: " + (path.size() - 1));
        printPath(path);
    }

    private void printPath(List<Integer> path) {

        for (int i = 0; i < path.size(); i++) {

            if (i > 0)
                System.out.print(" -> ");

            System.out.print(graph.getLocation(path.get(i)).getName());
        }

        System.out.println();
    }

    // MODULE 4: KRUSKAL

    public void kruskal() {

        ArrayList<Road> edges = new ArrayList<>(graph.getRoads());

        edges.sort(Comparator.comparingDouble(Road::getDistance));

        DisjointSet ds = new DisjointSet(graph.size());

        double total = 0;
        int accepted = 0;

        System.out.println("\nKRUSKAL ALGORITHM");

        for (Road r : edges) {

            String a = graph.getLocation(r.getSource()).getName();
            String b = graph.getLocation(r.getDestination()).getName();

            if (ds.union(r.getSource(), r.getDestination())) {

                System.out.println("ACCEPTED: " + a + " - " + b +
                    " (" + r.getDistance() + " km) - No cycle");

                total += r.getDistance();
                accepted++;
            }

            else {

                System.out.println("REJECTED: " + a + " - " + b +
                    " (" + r.getDistance() + " km) - Forms cycle");
            }
        }

        if (accepted != graph.size() - 1) {
            System.out.println("City is disconnected. No complete MST.");
            return;
        }

        System.out.println("Total Cable Length: " + total + " km");
    }

    // MODULE 4: PRIM


public void prim(int start) {

    int n = graph.size();

    boolean[] visited = new boolean[n];

    double[] key = new double[n];

    int[] parent = new int[n];

    Arrays.fill(key, INF);
    Arrays.fill(parent, -1);

    MinHeap heap = new MinHeap(n + graph.roadCount() + 1);

    key[start] = 0;
    heap.insert(start, 0);

    double total = 0;
    int accepted = 0;

    System.out.println("\nPRIM ALGORITHM");

    while (!heap.isEmpty()) {

        MinHeap.Item item = heap.removeMin();

        int u = item.vertex;

        if (visited[u] || item.distance != key[u])
            continue;

        visited[u] = true;

        if (parent[u] != -1) {

            System.out.println(
                "ACCEPTED: " +
                graph.getLocation(parent[u]).getName() +
                " - " +
                graph.getLocation(u).getName() +
                " (" + key[u] + " km)"
            );

            total += key[u];
            accepted++;
        }

        for (Road r : graph.getAdj(u)) {

            int v = r.getDestination();

            if (!visited[v] && r.getDistance() < key[v]) {

                key[v] = r.getDistance();
                parent[v] = u;

                heap.insert(v, key[v]);
            }
        }
    }

    if (accepted != n - 1) {
        System.out.println("City is disconnected. No complete MST.");
        return;
    }

    System.out.println("Total Cable Length: " + total + " km");
}

    // MODULE 5: DIJKSTRA

    public static class PathResult {

        public double distance;
        public ArrayList<Integer> path;

        PathResult(double distance, ArrayList<Integer> path) {
            this.distance = distance;
            this.path = path;
        }
    }

    public PathResult dijkstra(int start, int end) {

        int n = graph.size();

        double[] dist = new double[n];

        int[] parent = new int[n];

        boolean[] visited = new boolean[n];

        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);

        MinHeap heap = new MinHeap(n + graph.roadCount() + 1);

        dist[start] = 0;
        heap.insert(start, 0);

        while (!heap.isEmpty()) {

            MinHeap.Item item = heap.removeMin();

            int u = item.vertex;

            if (visited[u])
                continue;

            visited[u] = true;

            if (u == end)
                break;

            for (Road r : graph.getAdj(u)) {

                int v = r.getDestination();

                if (!visited[v] &&
                    dist[u] + r.getDistance() < dist[v]) {

                    dist[v] = dist[u] + r.getDistance();
                    parent[v] = u;

                    heap.insert(v, dist[v]);
                }
            }
        }

        if (dist[end] == INF)
            return null;

        ArrayList<Integer> path = new ArrayList<>();

        for (int v = end; v != -1; v = parent[v])
            path.add(v);

        Collections.reverse(path);

        return new PathResult(dist[end], path);
    }

    public void emergencyDispatch(int emergency) {

        double best = INF;
        int nearestHospital = -1;

        PathResult bestResult = null;

        for (int i = 0; i < graph.size(); i++) {

            if (graph.getLocation(i).getType() == 'H') {

                PathResult result = dijkstra(i, emergency);

                if (result != null && result.distance < best) {

                    best = result.distance;
                    nearestHospital = i;
                    bestResult = result;
                }
            }
        }

        if (nearestHospital == -1) {
            System.out.println("No hospital can reach this location.");
            return;
        }

        System.out.println("Nearest Hospital: " +
            graph.getLocation(nearestHospital).getName());

        System.out.print("Route: ");
        printPath(bestResult.path);

        System.out.println("Distance: " + best + " km");
    }

    // MODULE 6: FLOYD WARSHALL

    public static class FloydResult {

        double[][] dist;
        int[][] next;

        FloydResult(double[][] dist, int[][] next) {
            this.dist = dist;
            this.next = next;
        }
    }

    public FloydResult floydWarshall() {

        int n = graph.size();

        double[][] dist = new double[n][n];

        int[][] next = new int[n][n];

        double[][] matrix = graph.getMatrix();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                dist[i][j] = matrix[i][j];

                next[i][j] = matrix[i][j] == INF ? -1 : j;
            }
        }

        for (int k = 0; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (dist[i][k] != INF &&
                        dist[k][j] != INF &&
                        dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        return new FloydResult(dist, next);
    }

    public void displayFloyd(FloydResult result) {

        System.out.println("\nALL-PAIRS SHORTEST DISTANCES");

        System.out.printf("%20s", "");

        for (int i = 0; i < graph.size(); i++)
            System.out.printf("%12s", graph.getLocation(i).getName());

        System.out.println();

        for (int i = 0; i < graph.size(); i++) {

            System.out.printf("%20s", graph.getLocation(i).getName());

            for (int j = 0; j < graph.size(); j++) {

                if (result.dist[i][j] == INF)
                    System.out.printf("%12s", "INF");
                else
                    System.out.printf("%12.1f", result.dist[i][j]);
            }

            System.out.println();
        }
    }

    public void floydPath(FloydResult result, int start, int end) {

        if (result.next[start][end] == -1) {
            System.out.println("No path exists.");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();

        int current = start;

        path.add(current);

        while (current != end) {

            current = result.next[current][end];

            if (current == -1) {
                System.out.println("No path exists.");
                return;
            }

            path.add(current);
        }

        System.out.print("Shortest Path: ");
        printPath(path);

        System.out.println("Distance: " +
            result.dist[start][end] + " km");
    }

    public void recommendFireStation(FloydResult result) {

        int bestLocation = -1;
        double bestEccentricity = INF;

        for (int i = 0; i < graph.size(); i++) {

            double farthest = 0;
            boolean reachable = true;

            for (int j = 0; j < graph.size(); j++) {

                if (result.dist[i][j] == INF) {
                    reachable = false;
                    break;
                }

                farthest = Math.max(farthest, result.dist[i][j]);
            }

            if (reachable && farthest < bestEccentricity) {

                bestEccentricity = farthest;
                bestLocation = i;
            }
        }

        if (bestLocation == -1) {
            System.out.println(
                "Cannot recommend a single station: city is disconnected.");
        } else {
            System.out.println("\nRECOMMENDED FIRE STATION LOCATION");
            System.out.println("Location: " +
                graph.getLocation(bestLocation).getName());
            System.out.println("Farthest Distance: " +
                bestEccentricity + " km");
        }
    }
}
