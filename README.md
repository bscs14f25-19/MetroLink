
# MetroLink – Smart City Network Planner

## Project Overview
MetroLink is a Java-based Smart City Network Planner developed for the Data Structures and Algorithms Lab.

It represents a city as a graph where locations are vertices and roads are weighted edges. It helps analyze city connectivity, find shortest paths, and plan efficient road networks.

## Technologies Used
- Java
- Eclipse IDE
- Data Structures and Algorithms

## Project Requirements
- Minimum 15 locations
- Minimum 25 roads
- Undirected weighted graph

## Main Features

### 1. Hashing – Location Directory
- Insert locations
- Search locations
- Delete locations
- Handle collisions using separate chaining

### 2. Graph Representation
- Adjacency List
- Adjacency Matrix
- Add and remove roads and locations

### 3. BFS and DFS
- Breadth First Search
- Depth First Search
- Check city connectivity
- Find the route with the fewest roads

### 4. Kruskal's Algorithm
- Find Minimum Spanning Tree
- Uses a custom Disjoint Set
- Uses path compression and union by rank

### 5. Prim's Algorithm
- Find Minimum Spanning Tree
- Uses a custom Min Heap

### 6. Dijkstra's Algorithm
- Find shortest paths
- Find the nearest hospital
- Support road closure

### 7. Floyd-Warshall Algorithm
- Find shortest paths between all pairs of locations
- Identify the best fire station location using minimum eccentricity

## Data Structures Used
- Hash Table
- Linked List
- Graph
- Adjacency List
- Adjacency Matrix
- Disjoint Set
- Min Heap
- Arrays

## Time Complexity

| Algorithm | Time Complexity |
|---|---|
| Hash Table Search | Average O(1) |
| BFS | O(V + E) |
| DFS | O(V + E) |
| Kruskal's Algorithm | O(E log E) |
| Prim's Algorithm | O((V + E) log V) |
| Dijkstra's Algorithm | O((V + E) log V) |
| Floyd-Warshall | O(V³) |

Here, V represents vertices and E represents edges.

## Project Structure

MetroLink/
- src/
  - metrolink/
    - Main.java
    - Location.java
    - Road.java
    - CityGraph.java
    - HashTable.java
    - DisjointSet.java
    - MinHeap.java
    - GraphAlgorithms.java
    - CityFileReader.java
- data/
  - city.txt
- README.md

## How to Run
1. Open the project in Eclipse IDE.
2. Make sure all Java files are inside the metrolink package.
3. Make sure city.txt is inside the data folder.
4. Run Main.java as a Java Application.
5. Follow the menu instructions.

## Conclusion
MetroLink demonstrates how data structures and graph algorithms can be used to solve real-world smart city network planning problems, including connectivity analysis, shortest path finding, emergency dispatch, and network optimization.

## Developed For
CS 216L – Data Structures and Algorithms Lab
