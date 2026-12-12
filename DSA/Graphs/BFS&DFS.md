# Graph DSA – BFS & DFS Complete Guide (Java)

**Level:** Interview Preparation  
**Language:** Java  
**Graph Type:** Undirected and Unweighted (unless specified otherwise)

---

# Table of Contents

1. [Graph Fundamentals](#1-graph-fundamentals)
2. [Understanding Our Graph](#2-understanding-our-graph)
3. [Graph Representations](#3-graph-representations)
   - Edge List
   - Adjacency List
   - Adjacency Matrix
4. [Graph Implementation in Java](#4-graph-implementation-in-java)
5. [Breadth First Search (BFS)](#5-breadth-first-search-bfs)
6. [BFS Using Queue](#6-bfs-using-queue)
7. [BFS Dry Run](#7-bfs-dry-run)
8. [BFS Variations](#8-bfs-variations)
9. [BFS Shortest Path and Distance](#9-bfs-shortest-path-and-distance)
10. [Multi-Source BFS](#10-multi-source-bfs)
11. [BFS for Disconnected Graphs](#11-bfs-for-disconnected-graphs)
12. [Depth First Search (DFS)](#12-depth-first-search-dfs)
13. [DFS Using Recursion](#13-dfs-using-recursion)
14. [DFS Dry Run](#14-dfs-dry-run)
15. [Understanding the Recursive Call Stack](#15-understanding-the-recursive-call-stack)
16. [DFS Using Iterative Stack](#16-dfs-using-iterative-stack)
17. [DFS Using Adjacency Matrix](#17-dfs-using-adjacency-matrix)
18. [DFS for Disconnected Graphs](#18-dfs-for-disconnected-graphs)
19. [DFS Variations](#19-dfs-variations)
20. [Cycle Detection](#20-cycle-detection)
21. [Directed and Weighted Graphs](#21-directed-and-weighted-graphs)
22. [Graph Traversal on a 2D Grid](#22-graph-traversal-on-a-2d-grid)
23. [BFS vs DFS](#23-bfs-vs-dfs)
24. [Time and Space Complexity](#24-time-and-space-complexity)
25. [Interview Problem Roadmap](#25-interview-problem-roadmap)
26. [Revision Checklist](#26-revision-checklist)

---

# 1. Graph Fundamentals

A **Graph** is a non-linear data structure consisting of:

- Vertices (Nodes)
- Edges (Connections)

A graph is represented as:

\[
G = (V,E)
\]

Where:

- `V` = Set of vertices.
- `E` = Set of edges.

Example:

```text
Vertices = {0, 1, 2, 3, 4, 5}

Edges = {
    (0,1),
    (0,5),
    (1,3),
    (1,4),
    (2,3),
    (2,5),
    (3,4)
}
```

## 1.1 Important Graph Terminology

| Term | Meaning |
|---|---|
| Vertex | A node in a graph |
| Edge | Connection between two vertices |
| Degree | Number of edges connected to a vertex in an undirected graph |
| In-degree | Number of incoming edges in a directed graph |
| Out-degree | Number of outgoing edges in a directed graph |
| Path | Sequence of connected vertices |
| Cycle | Path that starts and ends at the same vertex |
| Connected graph | Every vertex is reachable from every other vertex |
| Connected component | A maximal connected part of an undirected graph |
| Directed graph | Edges have directions |
| Undirected graph | Edges have no directions |
| Weighted graph | Edges have associated weights |
| Unweighted graph | Edges have no associated weights |

## 1.2 Types of Graphs

### Undirected Graph

An edge works in both directions.

```text
0 -------- 1
```

If `0` is connected to `1`, then `1` is also connected to `0`.

### Directed Graph

An edge has a direction.

```text
0 --------> 1
```

This means `0` can reach `1`, but `1` cannot necessarily reach `0`.

### Weighted Graph

Edges contain weights or costs.

```text
0 ----10---- 1
```

### Unweighted Graph

Edges do not have weights.

```text
0 -------- 1
```

---

# 2. Understanding Our Graph

Throughout this guide, we use the same graph for both BFS and DFS.

It is an undirected and unweighted graph.

## 2.1 Vertices

```java
int vertices = 6;
```

```text
V = {0, 1, 2, 3, 4, 5}
```

## 2.2 Edges

```java
int[][] edges = {
    {0, 1},
    {0, 5},
    {1, 3},
    {1, 4},
    {2, 3},
    {2, 5},
    {3, 4}
};
```

## 2.3 Graph connections

```text
0 -> 1, 5
1 -> 0, 3, 4
2 -> 3, 5
3 -> 1, 2, 4
4 -> 1, 3
5 -> 0, 2
```

**Important:** Vertex `0` is connected to `1` and `5`, not `2`.

## 2.4 Graph structure

```text
             0
           /   \
          1     5
         / \   /
        3---4 2
         \   /
          ---
```

The edge list and adjacency list are the authoritative representation of the graph.

---

# 3. Graph Representations

There are three common ways to represent a graph:

1. Edge List
2. Adjacency List
3. Adjacency Matrix

## 3.1 Edge List

An edge list stores every connection as a pair of vertices.

```java
int[][] edges = {
    {0, 1},
    {0, 5},
    {1, 3},
    {1, 4},
    {2, 3},
    {2, 5},
    {3, 4}
};
```

Each row represents one edge.

For example:

```java
{0, 1}
```

Means vertex `0` is connected to vertex `1`.

For an undirected graph, this connection also exists from `1` to `0`.

**When to use:**

- Input representation of graphs.
- Sorting edges.
- Kruskal's Minimum Spanning Tree algorithm.
- Processing edge-based graph problems.

## 3.2 Adjacency List

An adjacency list stores all neighboring vertices for each vertex.

### Representation

```text
0 -> [1, 5]
1 -> [0, 3, 4]
2 -> [3, 5]
3 -> [1, 2, 4]
4 -> [1, 3]
5 -> [0, 2]
```

### Java implementation

```java
import java.util.*;

public class Graph {

    public static ArrayList<ArrayList<Integer>> createGraph(
            int vertices, int[][] edges) {

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        // Initialize adjacency list
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            // Undirected graph
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return graph;
    }
}
```

### How data is stored

Consider:

```java
graph.get(0).add(1);
```

It means:

- Access the adjacency list of vertex `0`.
- Add vertex `1` as its neighbor.

Similarly:

```java
graph.get(0).add(5);
```

Now:

```text
graph.get(0) = [1, 5]
```

Since the graph is undirected, add the reverse connections too:

```java
graph.get(1).add(0);
graph.get(5).add(0);
```

### Important rule

For an undirected graph:

```java
graph.get(u).add(v);
graph.get(v).add(u);
```

For a directed graph:

```java
graph.get(u).add(v);
```

Do not add the reverse connection unless it exists in the input.

## 3.3 Adjacency Matrix

An adjacency matrix uses a two-dimensional array.

Rules:

- `1` means an edge exists.
- `0` means no edge exists.
- For an undirected graph, the matrix is symmetric.

### Matrix representation

| Vertex | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---:|---:|---:|---:|---:|---:|
| **0** | 0 | 1 | 0 | 0 | 0 | 1 |
| **1** | 1 | 0 | 0 | 1 | 1 | 0 |
| **2** | 0 | 0 | 0 | 1 | 0 | 1 |
| **3** | 0 | 1 | 1 | 0 | 1 | 0 |
| **4** | 0 | 1 | 0 | 1 | 0 | 0 |
| **5** | 1 | 0 | 1 | 0 | 0 | 0 |

Rows represent source vertices and columns represent destination vertices.

### Java implementation

```java
public static int[][] createMatrix(int vertices, int[][] edges) {

    int[][] matrix = new int[vertices][vertices];

    for (int[] edge : edges) {

        int u = edge[0];
        int v = edge[1];

        matrix[u][v] = 1;
        matrix[v][u] = 1;
    }

    return matrix;
}
```

### Example

For edge `{0, 5}`:

```java
matrix[0][5] = 1;
matrix[5][0] = 1;
```

For edge `{1, 3}`:

```java
matrix[1][3] = 1;
matrix[3][1] = 1;
```

---

# 4. Graph Implementation in Java

This is the reusable graph-building template for the examples in this guide.

```java
import java.util.*;

public class GraphTraversal {

    public static ArrayList<ArrayList<Integer>> createGraph(
            int vertices, int[][] edges) {

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        // Step 1: Create an empty list for every vertex
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Step 2: Add edges
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            // Undirected graph
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return graph;
    }

    public static void main(String[] args) {

        int vertices = 6;

        int[][] edges = {
            {0, 1},
            {0, 5},
            {1, 3},
            {1, 4},
            {2, 3},
            {2, 5},
            {3, 4}
        };

        ArrayList<ArrayList<Integer>> graph =
                createGraph(vertices, edges);

        for (int i = 0; i < vertices; i++) {
            System.out.println(i + " -> " + graph.get(i));
        }
    }
}
```

### Output

```text
0 -> [1, 5]
1 -> [0, 3, 4]
2 -> [3, 5]
3 -> [1, 2, 4]
4 -> [1, 3]
5 -> [0, 2]
```

---

# 5. Breadth First Search (BFS)

**BFS = Breadth First Search**

BFS is a graph traversal algorithm that explores vertices level by level.

It visits all immediate neighbors before moving to the next level.

### BFS uses

**Queue (FIFO – First In, First Out)**

### How BFS works

1. Start from a source vertex.
2. Mark it as visited.
3. Insert it into the queue.
4. Remove a vertex from the queue.
5. Process the removed vertex.
6. Visit all its unvisited neighbors.
7. Mark those neighbors as visited and insert them into the queue.
8. Continue until the queue becomes empty.

### BFS algorithm

```text
BFS(start):

    Create a Queue

    Mark start as visited

    Add start to Queue

    While Queue is not empty:

        Remove front element

        Process current vertex

        For each adjacent vertex:

            If not visited:

                Mark as visited

                Add to Queue
```

### Why use a visited array?

Graphs may contain cycles.

Without a visited array, BFS can keep adding already visited vertices to the queue.

```java
boolean[] visited = new boolean[vertices];
```

---

# 6. BFS Using Queue

### Java implementation

```java
import java.util.*;

public class GraphBFS {

    public static void bfs(
            int start,
            ArrayList<ArrayList<Integer>> graph,
            boolean[] visited) {

        Queue<Integer> queue = new LinkedList<>();

        // Mark starting vertex as visited
        visited[start] = true;

        // Add starting vertex
        queue.add(start);

        while (!queue.isEmpty()) {

            // Remove front element
            int node = queue.poll();

            // Process current vertex
            System.out.print(node + " ");

            // Explore adjacent vertices
            for (int neighbor : graph.get(node)) {

                if (!visited[neighbor]) {

                    // Mark visited before adding to queue
                    visited[neighbor] = true;

                    queue.add(neighbor);
                }
            }
        }
    }
}
```

### Important interview point

Mark a vertex as visited when adding it to the queue, not when removing it.

Why?

A vertex may be reachable from multiple vertices. Marking it when enqueued prevents duplicate insertions.

### Main method

```java
public static void main(String[] args) {

    int vertices = 6;

    int[][] edges = {
        {0, 1},
        {0, 5},
        {1, 3},
        {1, 4},
        {2, 3},
        {2, 5},
        {3, 4}
    };

    ArrayList<ArrayList<Integer>> graph =
            createGraph(vertices, edges);

    boolean[] visited = new boolean[vertices];

    bfs(0, graph, visited);
}
```

### Output

```text
0 1 5 3 4 2
```

This output follows the adjacency-list neighbor order created from the edge list.

---

# 7. BFS Dry Run

Starting vertex:

```text
0
```

Adjacency list:

```text
0 -> [1, 5]
1 -> [0, 3, 4]
2 -> [3, 5]
3 -> [1, 2, 4]
4 -> [1, 3]
5 -> [0, 2]
```

### Initial state

```text
Queue   = []
Visited = [false, false, false, false, false, false]
```

Mark `0` visited and add it to the queue.

```text
Queue   = [0]
Visited = [true, false, false, false, false, false]
```

### Step-by-step traversal

| Step | Removed | Newly added | Queue after processing | Traversal |
|---|---:|---|---|---|
| 1 | 0 | 1, 5 | [1, 5] | 0 |
| 2 | 1 | 3, 4 | [5, 3, 4] | 0, 1 |
| 3 | 5 | 2 | [3, 4, 2] | 0, 1, 5 |
| 4 | 3 | None | [4, 2] | 0, 1, 5, 3 |
| 5 | 4 | None | [2] | 0, 1, 5, 3, 4 |
| 6 | 2 | None | [] | 0, 1, 5, 3, 4, 2 |

### Final BFS traversal

```text
0 1 5 3 4 2
```

### Level-wise traversal

```text
Level 0: 0

Level 1: 1, 5

Level 2: 3, 4, 2
```

**Important:** BFS explores all vertices at the current distance before moving to vertices at the next distance.

---

# 8. BFS Variations

## 8.1 BFS Using Adjacency Matrix

The algorithm remains the same.

Only neighbor discovery changes.

### Adjacency list

```java
for (int neighbor : graph.get(node)) {
    // Process neighbor
}
```

### Adjacency matrix

```java
for (int neighbor = 0; neighbor < matrix.length; neighbor++) {
    // Check matrix[node][neighbor]
}
```

### Java implementation

```java
public static void bfsMatrix(
        int start,
        int[][] matrix,
        boolean[] visited) {

    Queue<Integer> queue = new LinkedList<>();

    visited[start] = true;
    queue.add(start);

    while (!queue.isEmpty()) {

        int node = queue.poll();

        System.out.print(node + " ");

        for (int neighbor = 0; neighbor < matrix.length; neighbor++) {

            if (matrix[node][neighbor] == 1 &&
                !visited[neighbor]) {

                visited[neighbor] = true;

                queue.add(neighbor);
            }
        }
    }
}
```

## 8.2 Level Order BFS

Sometimes we need to process one complete level at a time.

For this, capture the queue size before processing the current level.

```java
public static void bfsLevelOrder(
        int start,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited) {

    Queue<Integer> queue = new LinkedList<>();

    visited[start] = true;
    queue.add(start);

    while (!queue.isEmpty()) {

        int size = queue.size();

        for (int i = 0; i < size; i++) {

            int node = queue.poll();

            System.out.print(node + " ");

            for (int neighbor : graph.get(node)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }
}
```

Output for our graph:

```text
0
1 5
3 4 2
```

### Why capture queue size?

The queue may grow while processing a level.

Capturing the initial size ensures we process only the vertices belonging to the current level.

## 8.3 BFS for Disconnected Graphs

A disconnected graph contains multiple components.

Example:

```text
Component 1:

0 -- 1 -- 2


Component 2:

3 -- 4


Component 3:

5
```

Calling BFS only from `0` visits the first component.

To visit every vertex:

```java
public static void bfsAll(
        int vertices,
        ArrayList<ArrayList<Integer>> graph) {

    boolean[] visited = new boolean[vertices];

    for (int i = 0; i < vertices; i++) {

        if (!visited[i]) {

            bfs(i, graph, visited);
        }
    }
}
```

This pattern is useful for counting connected components.

---

# 9. BFS Shortest Path and Distance

One of the most important applications of BFS is finding the shortest path in an unweighted graph.

### Why BFS?

BFS explores vertices level by level.

Therefore, the first time we reach a vertex, we have found a path with the minimum number of edges from the source.

### Distance array

`distance[v]` stores the minimum number of edges from the source to vertex `v`.

### Java implementation

```java
public static int[] shortestDistance(
        int source,
        ArrayList<ArrayList<Integer>> graph) {

    int vertices = graph.size();

    int[] distance = new int[vertices];

    Arrays.fill(distance, -1);

    Queue<Integer> queue = new LinkedList<>();

    distance[source] = 0;

    queue.add(source);

    while (!queue.isEmpty()) {

        int node = queue.poll();

        for (int neighbor : graph.get(node)) {

            if (distance[neighbor] == -1) {

                distance[neighbor] = distance[node] + 1;

                queue.add(neighbor);
            }
        }
    }

    return distance;
}
```

### Example

Starting vertex:

```text
Source = 0
```

Result:

| Vertex | Minimum distance from 0 |
|---|---:|
| 0 | 0 |
| 1 | 1 |
| 2 | 2 |
| 3 | 2 |
| 4 | 2 |
| 5 | 1 |

Output:

```text
[0, 1, 2, 2, 2, 1]
```

An unreachable vertex retains distance `-1`.

## 9.1 BFS Parent Array

The parent array stores the previous vertex used to reach each vertex in the BFS tree.

```java
public static int[] bfsParent(
        int source,
        ArrayList<ArrayList<Integer>> graph) {

    int vertices = graph.size();

    int[] parent = new int[vertices];

    Arrays.fill(parent, -1);

    boolean[] visited = new boolean[vertices];

    Queue<Integer> queue = new LinkedList<>();

    visited[source] = true;

    queue.add(source);

    while (!queue.isEmpty()) {

        int node = queue.poll();

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {

                visited[neighbor] = true;

                parent[neighbor] = node;

                queue.add(neighbor);
            }
        }
    }

    return parent;
}
```

## 9.2 Reconstruct the Shortest Path

For example, find the shortest path from `0` to `4`.

```java
public static List<Integer> shortestPath(
        int source,
        int destination,
        ArrayList<ArrayList<Integer>> graph) {

    int[] parent = bfsParent(source, graph);

    List<Integer> path = new ArrayList<>();

    if (source != destination && parent[destination] == -1) {
        return path;
    }

    int current = destination;

    while (current != -1) {

        path.add(current);

        if (current == source) {
            break;
        }

        current = parent[current];
    }

    if (path.get(path.size() - 1) != source) {
        return new ArrayList<>();
    }

    Collections.reverse(path);

    return path;
}
```

For this graph, one shortest path from `0` to `4` is:

```text
0 -> 1 -> 4
```

---

# 10. Multi-Source BFS

Multi-source BFS starts traversal from multiple source vertices simultaneously.

Instead of adding one starting vertex, add all starting vertices to the queue.

### Why use multi-source BFS?

Useful for:

- Distance from nearest source.
- Rotting Oranges.
- Nearest zero in a binary matrix.
- Spread of fire or infection.
- Nearest exit or nearest facility problems.

### Generic implementation

```java
public static int[] multiSourceBFS(
        int vertices,
        ArrayList<ArrayList<Integer>> graph,
        List<Integer> sources) {

    int[] distance = new int[vertices];

    Arrays.fill(distance, -1);

    Queue<Integer> queue = new LinkedList<>();

    // Initialize all sources
    for (int source : sources) {

        if (distance[source] == -1) {

            distance[source] = 0;

            queue.add(source);
        }
    }

    while (!queue.isEmpty()) {

        int node = queue.poll();

        for (int neighbor : graph.get(node)) {

            if (distance[neighbor] == -1) {

                distance[neighbor] = distance[node] + 1;

                queue.add(neighbor);
            }
        }
    }

    return distance;
}
```

### Key idea

All sources are treated as distance `0`.

BFS then expands outward from all sources together.

---

# 11. BFS for Disconnected Graphs

A disconnected graph cannot be completely traversed from a single starting vertex.

### Example

```text
0 -- 1 -- 2

3 -- 4

5
```

If BFS starts at `0`, only vertices `0`, `1`, and `2` are reached.

### Complete traversal

```java
public static void bfsAll(
        int vertices,
        ArrayList<ArrayList<Integer>> graph) {

    boolean[] visited = new boolean[vertices];

    for (int i = 0; i < vertices; i++) {

        if (!visited[i]) {

            bfs(i, graph, visited);
        }
    }
}
```

### Connected components count

```java
public static int countComponents(
        int vertices,
        ArrayList<ArrayList<Integer>> graph) {

    boolean[] visited = new boolean[vertices];

    int count = 0;

    for (int i = 0; i < vertices; i++) {

        if (!visited[i]) {

            count++;

            bfs(i, graph, visited);
        }
    }

    return count;
}
```

The same outer-loop approach works with DFS.

---

# 12. Depth First Search (DFS)

**DFS = Depth First Search**

DFS explores a graph by going as deep as possible along one path before backtracking.

DFS uses:

- Recursion (implicit call stack).
- Explicit Stack data structure.

### BFS vs DFS

| Feature | BFS | DFS |
|---|---|---|
| Data structure | Queue | Stack |
| Traversal | Level by level | Depth first |
| Implementation | Iterative | Recursive / Iterative |
| Shortest path in unweighted graph | Guaranteed | Not guaranteed |
| Backtracking | Not typical | Common |

### DFS algorithm

```text
DFS(node):

    Mark node as visited

    Process node

    For every adjacent vertex:

        If adjacent vertex is not visited:

            DFS(adjacent vertex)
```

---

# 13. DFS Using Recursion

This is the most common DFS implementation in coding interviews.

### Java implementation

```java
import java.util.*;

public class GraphDFS {

    public static void dfs(
            int node,
            ArrayList<ArrayList<Integer>> graph,
            boolean[] visited) {

        // Mark current node as visited
        visited[node] = true;

        // Process current node
        System.out.print(node + " ");

        // Explore all adjacent vertices
        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {

                dfs(neighbor, graph, visited);
            }
        }
    }
}
```

### Main method

```java
public static void main(String[] args) {

    int vertices = 6;

    int[][] edges = {
        {0, 1},
        {0, 5},
        {1, 3},
        {1, 4},
        {2, 3},
        {2, 5},
        {3, 4}
    };

    ArrayList<ArrayList<Integer>> graph =
            createGraph(vertices, edges);

    boolean[] visited = new boolean[vertices];

    dfs(0, graph, visited);
}
```

### Output

```text
0 1 3 2 5 4
```

This output follows the adjacency-list neighbor order.

---

# 14. DFS Dry Run

Starting vertex:

```text
0
```

Adjacency list:

```text
0 -> [1, 5]
1 -> [0, 3, 4]
2 -> [3, 5]
3 -> [1, 2, 4]
4 -> [1, 3]
5 -> [0, 2]
```

### Step 1: Start at vertex 0

- Mark `0` visited.
- Print `0`.
- Neighbors are `[1, 5]`.
- Visit `1` first.

Traversal:

```text
0
```

### Step 2: Visit vertex 1

- Mark `1` visited.
- Print `1`.
- Neighbors are `[0, 3, 4]`.
- `0` is already visited.
- Visit `3`.

Traversal:

```text
0 -> 1
```

### Step 3: Visit vertex 3

- Mark `3` visited.
- Print `3`.
- Neighbors are `[1, 2, 4]`.
- `1` is already visited.
- Visit `2`.

Traversal:

```text
0 -> 1 -> 3
```

### Step 4: Visit vertex 2

- Mark `2` visited.
- Print `2`.
- Neighbors are `[3, 5]`.
- `3` is already visited.
- Visit `5`.

Traversal:

```text
0 -> 1 -> 3 -> 2
```

### Step 5: Visit vertex 5

- Mark `5` visited.
- Print `5`.
- Neighbors are `[0, 2]`.
- Both are already visited.
- Backtrack to `2`, then `3`.

Traversal:

```text
0 -> 1 -> 3 -> 2 -> 5
```

### Step 6: Backtrack to vertex 3

- Vertex `2` has completed.
- Next neighbor is `4`.
- Vertex `4` is not visited.
- Visit `4`.

Traversal:

```text
0 -> 1 -> 3 -> 2 -> 5 -> 4
```

### Step 7: Visit vertex 4

- Mark `4` visited.
- Print `4`.
- Neighbors are `[1, 3]`.
- Both are already visited.
- Backtrack until all recursive calls finish.

### Final DFS traversal

```text
0 1 3 2 5 4
```

---

# 15. Understanding the Recursive Call Stack

DFS recursion uses the program's call stack.

During the deepest part of traversal:

```text
dfs(0)
  |
  └── dfs(1)
        |
        └── dfs(3)
              |
              └── dfs(2)
                    |
                    └── dfs(5)
```

After `dfs(5)` finishes:

1. Return to `dfs(2)`.
2. `dfs(2)` has no more unvisited neighbors.
3. Return to `dfs(3)`.
4. `dfs(3)` continues with neighbor `4`.
5. Visit `4`.
6. Complete the remaining recursive calls.

### Important interview point

Backtracking does not remove a vertex from the visited array.

Once a vertex is visited:

```java
visited[node] = true;
```

It stays visited for the entire traversal.

---

# 16. DFS Using Iterative Stack

DFS can also be implemented without recursion using an explicit Stack.

### Why use iterative DFS?

- Avoids recursion-depth limitations.
- Makes stack operations explicit.
- Useful when recursion depth may be very large.

### Java implementation

```java
public static void dfsIterative(
        int start,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited) {

    Stack<Integer> stack = new Stack<>();

    stack.push(start);

    while (!stack.isEmpty()) {

        int node = stack.pop();

        if (visited[node]) {
            continue;
        }

        visited[node] = true;

        System.out.print(node + " ");

        ArrayList<Integer> neighbors = graph.get(node);

        // Push neighbors in reverse order
        for (int i = neighbors.size() - 1; i >= 0; i--) {

            int neighbor = neighbors.get(i);

            if (!visited[neighbor]) {
                stack.push(neighbor);
            }
        }
    }
}
```

### Why push neighbors in reverse order?

Our adjacency list for vertex `0` is:

```text
0 -> [1, 5]
```

A stack follows LIFO.

If we push in normal order:

```text
Push 1
Push 5

Pop 5 first
```

If we push in reverse order:

```text
Push 5
Push 1

Pop 1 first
```

Therefore, pushing neighbors in reverse order makes iterative DFS follow the same neighbor order as recursive DFS in this example.

### Important implementation detail

This implementation marks vertices visited when popped.

A vertex may be pushed more than once before its first pop. The visited check prevents duplicate processing.

---

# 17. DFS Using Adjacency Matrix

The traversal logic remains the same.

Only the way we find adjacent vertices changes.

### Adjacency list

```java
for (int neighbor : graph.get(node)) {

    if (!visited[neighbor]) {
        dfs(neighbor, graph, visited);
    }
}
```

### Adjacency matrix

```java
public static void dfsMatrix(
        int node,
        int[][] matrix,
        boolean[] visited) {

    visited[node] = true;

    System.out.print(node + " ");

    for (int neighbor = 0; neighbor < matrix.length; neighbor++) {

        if (matrix[node][neighbor] == 1 &&
            !visited[neighbor]) {

            dfsMatrix(neighbor, matrix, visited);
        }
    }
}
```

For this implementation, neighbors are scanned in ascending vertex order.

Therefore, traversal order may differ from adjacency-list DFS.

---

# 18. DFS for Disconnected Graphs

A disconnected graph contains multiple connected components.

Example:

```text
Component 1:

0 -- 1 -- 2


Component 2:

3 -- 4


Component 3:

5
```

Calling:

```java
dfs(0, graph, visited);
```

Visits only vertices `0`, `1`, and `2`.

### Traverse all components

```java
public static void dfsAll(
        int vertices,
        ArrayList<ArrayList<Integer>> graph) {

    boolean[] visited = new boolean[vertices];

    for (int i = 0; i < vertices; i++) {

        if (!visited[i]) {

            dfs(i, graph, visited);
        }
    }
}
```

### Count connected components

```java
public static int countComponentsDFS(
        int vertices,
        ArrayList<ArrayList<Integer>> graph) {

    boolean[] visited = new boolean[vertices];

    int count = 0;

    for (int i = 0; i < vertices; i++) {

        if (!visited[i]) {

            count++;

            dfs(i, graph, visited);
        }
    }

    return count;
}
```

---

# 19. DFS Variations

| Variation | Purpose |
|---|---|
| Recursive DFS | Standard depth-first traversal |
| Iterative DFS | DFS using explicit stack |
| DFS on disconnected graph | Visit every component |
| DFS on directed graph | Traverse directed edges |
| DFS cycle detection | Detect cycles |
| DFS path finding | Check whether a path exists |
| DFS connected components | Count and identify components |
| DFS grid traversal | Explore matrix cells |
| DFS topological sort | Order vertices in a DAG |
| DFS backtracking | Explore and undo choices |

---

# 20. Cycle Detection

Cycle detection is a common graph interview pattern.

## 20.1 Cycle Detection in an Undirected Graph Using DFS

In an undirected graph, every edge is represented in both directions.

When DFS moves from `0` to `1`, vertex `1` sees `0` as already visited.

That does not mean a cycle exists. It is simply the edge through which we arrived.

### Solution: Use a parent variable

The parent stores the vertex from which the current vertex was visited.

If we encounter an already visited neighbor that is not the parent, a cycle exists.

### Java implementation

```java
public static boolean hasCycleDFS(
        int node,
        int parent,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited) {

    visited[node] = true;

    for (int neighbor : graph.get(node)) {

        if (!visited[neighbor]) {

            if (hasCycleDFS(
                    neighbor, node, graph, visited)) {

                return true;
            }

        } else if (neighbor != parent) {

            return true;
        }
    }

    return false;
}
```

### Check the entire graph

```java
public static boolean containsCycleDFS(
        int vertices,
        ArrayList<ArrayList<Integer>> graph) {

    boolean[] visited = new boolean[vertices];

    for (int i = 0; i < vertices; i++) {

        if (!visited[i]) {

            if (hasCycleDFS(i, -1, graph, visited)) {
                return true;
            }
        }
    }

    return false;
}
```

## 20.2 Cycle Detection in an Undirected Graph Using BFS

BFS also uses the parent concept.

```java
public static boolean hasCycleBFS(
        int start,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited) {

    Queue<int[]> queue = new LinkedList<>();

    visited[start] = true;

    queue.add(new int[]{start, -1});

    while (!queue.isEmpty()) {

        int[] current = queue.poll();

        int node = current[0];
        int parent = current[1];

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {

                visited[neighbor] = true;

                queue.add(new int[]{neighbor, node});

            } else if (neighbor != parent) {

                return true;
            }
        }
    }

    return false;
}
```

### Check all components

```java
public static boolean containsCycleBFS(
        int vertices,
        ArrayList<ArrayList<Integer>> graph) {

    boolean[] visited = new boolean[vertices];

    for (int i = 0; i < vertices; i++) {

        if (!visited[i]) {

            if (hasCycleBFS(i, graph, visited)) {
                return true;
            }
        }
    }

    return false;
}
```

**Note:** For graphs with parallel edges, parent-by-vertex alone needs additional handling. Many standard interview versions assume a simple graph.

## 20.3 Cycle Detection in a Directed Graph

For directed graphs, the parent approach is not sufficient.

A common DFS technique uses:

- `visited[]`: vertex has been visited.
- `pathVisited[]`: vertex is currently on the active recursion path.

```java
public static boolean hasCycleDirected(
        int node,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited,
        boolean[] pathVisited) {

    visited[node] = true;
    pathVisited[node] = true;

    for (int neighbor : graph.get(node)) {

        if (!visited[neighbor]) {

            if (hasCycleDirected(
                    neighbor, graph, visited, pathVisited)) {
                return true;
            }

        } else if (pathVisited[neighbor]) {

            return true;
        }
    }

    pathVisited[node] = false;

    return false;
}
```

### Check all vertices

```java
public static boolean containsDirectedCycle(
        int vertices,
        ArrayList<ArrayList<Integer>> graph) {

    boolean[] visited = new boolean[vertices];
    boolean[] pathVisited = new boolean[vertices];

    for (int i = 0; i < vertices; i++) {

        if (!visited[i]) {

            if (hasCycleDirected(
                    i, graph, visited, pathVisited)) {
                return true;
            }
        }
    }

    return false;
}
```

---

# 21. Directed and Weighted Graphs

## 21.1 Directed Graph

For a directed edge `u -> v`, add only one connection.

```java
graph.get(u).add(v);
```

Do not add:

```java
graph.get(v).add(u);
```

unless the reverse edge is also present.

Both BFS and DFS follow outgoing edges.

## 21.2 Weighted Graph

A weighted graph stores the neighboring vertex and edge weight.

Example:

```text
0 --(10)-- 1
0 --(20)-- 2
```

### Java representation

```java
ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
```

Each `int[]` contains:

```text
[neighbor, weight]
```

### Add undirected weighted edges

```java
graph.get(u).add(new int[]{v, weight});
graph.get(v).add(new int[]{u, weight});
```

### DFS on weighted graph

```java
public static void dfsWeighted(
        int node,
        ArrayList<ArrayList<int[]>> graph,
        boolean[] visited) {

    visited[node] = true;

    System.out.print(node + " ");

    for (int[] edge : graph.get(node)) {

        int neighbor = edge[0];
        int weight = edge[1];

        if (!visited[neighbor]) {

            dfsWeighted(neighbor, graph, visited);
        }
    }
}
```

### BFS on weighted graph

BFS can traverse weighted graphs too:

```java
public static void bfsWeighted(
        int start,
        ArrayList<ArrayList<int[]>> graph,
        boolean[] visited) {

    Queue<Integer> queue = new LinkedList<>();

    visited[start] = true;
    queue.add(start);

    while (!queue.isEmpty()) {

        int node = queue.poll();

        System.out.print(node + " ");

        for (int[] edge : graph.get(node)) {

            int neighbor = edge[0];

            if (!visited[neighbor]) {

                visited[neighbor] = true;

                queue.add(neighbor);
            }
        }
    }
}
```

**Important:** Ordinary BFS does not guarantee minimum total weight in a weighted graph.

| Algorithm | Use case |
|---|---|
| BFS | Shortest path in an unweighted graph |
| Dijkstra | Shortest path with non-negative weights |
| Bellman-Ford | Shortest path with negative edge weights |
| Floyd-Warshall | All-pairs shortest paths |

---

# 22. Graph Traversal on a 2D Grid

Many grid problems are graph traversal problems in disguise.

Each cell can be considered a vertex.

A cell is connected to its neighboring cells based on the allowed movement directions.

Common examples:

- Number of Islands.
- Flood Fill.
- Rotting Oranges.
- Surrounded Regions.
- Number of Enclaves.
- Shortest Path in Binary Matrix.

## 22.1 Four-Direction Movement

```java
int[] rowDir = {-1, 1, 0, 0};
int[] colDir = {0, 0, -1, 1};
```

The four directions are:

```text
          UP
           |
LEFT ------X------ RIGHT
           |
         DOWN
```

For current cell `(row, col)`:

```java
int newRow = row + rowDir[i];
int newCol = col + colDir[i];
```

Check boundaries:

```java
if (newRow >= 0 &&
    newRow < rows &&
    newCol >= 0 &&
    newCol < cols) {

    // Valid cell
}
```

## 22.2 DFS on a Grid

```java
public static void dfsGrid(
        int row,
        int col,
        int[][] grid,
        boolean[][] visited) {

    int rows = grid.length;
    int cols = grid[0].length;

    if (row < 0 || row >= rows ||
        col < 0 || col >= cols) {
        return;
    }

    if (visited[row][col] || grid[row][col] == 0) {
        return;
    }

    visited[row][col] = true;

    int[] rowDir = {-1, 1, 0, 0};
    int[] colDir = {0, 0, -1, 1};

    for (int i = 0; i < 4; i++) {

        int newRow = row + rowDir[i];
        int newCol = col + colDir[i];

        dfsGrid(newRow, newCol, grid, visited);
    }
}
```

This is a basic template for exploring connected land cells represented by `1`.

## 22.3 BFS on a Grid

```java
public static void bfsGrid(
        int startRow,
        int startCol,
        int[][] grid,
        boolean[][] visited) {

    int rows = grid.length;
    int cols = grid[0].length;

    Queue<int[]> queue = new LinkedList<>();

    visited[startRow][startCol] = true;

    queue.add(new int[]{startRow, startCol});

    int[] rowDir = {-1, 1, 0, 0};
    int[] colDir = {0, 0, -1, 1};

    while (!queue.isEmpty()) {

        int[] current = queue.poll();

        int row = current[0];
        int col = current[1];

        for (int i = 0; i < 4; i++) {

            int newRow = row + rowDir[i];
            int newCol = col + colDir[i];

            if (newRow >= 0 &&
                newRow < rows &&
                newCol >= 0 &&
                newCol < cols &&
                !visited[newRow][newCol] &&
                grid[newRow][newCol] == 1) {

                visited[newRow][newCol] = true;

                queue.add(new int[]{newRow, newCol});
            }
        }
    }
}
```

### Grid traversal complexity

For a grid with `R` rows and `C` columns:

- Time complexity: `O(R × C)`.
- Visited array space: `O(R × C)`.
- Queue or recursion stack: up to `O(R × C)`.

---

# 23. BFS vs DFS

| Feature | BFS | DFS |
|---|---|---|
| Full form | Breadth First Search | Depth First Search |
| Data structure | Queue | Stack |
| Traversal | Level by level | Depth first |
| Implementation | Iterative | Recursive / Iterative |
| Shortest path in unweighted graph | Guaranteed | Not guaranteed |
| Cycle detection | Yes | Yes |
| Connected components | Yes | Yes |
| Path finding | Yes | Yes |
| Backtracking | Not typical | Common |
| Grid traversal | Yes | Yes |
| Topological sorting | Kahn's algorithm | DFS-based approach |
| Complexity with adjacency list | O(V + E) | O(V + E) |

## 23.1 When to Use BFS

Use BFS when:

- Finding the shortest path in an unweighted graph.
- Finding minimum number of steps.
- Level-order traversal.
- Finding nearest reachable nodes.
- Multi-source traversal.
- Finding the minimum distance from multiple sources.

## 23.2 When to Use DFS

Use DFS when:

- Checking whether a path exists.
- Detecting cycles.
- Finding connected components.
- Traversing all reachable vertices.
- Topological sorting.
- Solving grid problems.
- Backtracking and exploring possibilities.

## 23.3 Which One Should I Choose?

| Problem requirement | Recommended approach |
|---|---|
| Minimum number of edges | BFS |
| Explore all reachable vertices | BFS or DFS |
| Find connected components | BFS or DFS |
| Find whether a path exists | BFS or DFS |
| Shortest path in unweighted graph | BFS |
| Cycle detection | BFS or DFS |
| Topological sorting | DFS or Kahn's BFS |
| Explore all possible combinations | DFS / Backtracking |
| Multi-source shortest distance | Multi-source BFS |
| Grid connected components | BFS or DFS |

---

# 24. Time and Space Complexity

Let:

- `V` = Number of vertices.
- `E` = Number of edges.
- `R` = Number of grid rows.
- `C` = Number of grid columns.

## 24.1 Adjacency List vs Adjacency Matrix

| Operation | Adjacency List | Adjacency Matrix |
|---|---|---|
| Space complexity | O(V + E) | O(V²) |
| Check edge existence | O(degree) | O(1) |
| Find neighbors | O(degree) | O(V) |
| BFS | O(V + E) | O(V²) |
| DFS | O(V + E) | O(V²) |

## 24.2 BFS Complexity

With an adjacency list:

- Each vertex is enqueued at most once.
- Each vertex is dequeued at most once.
- Each adjacency entry is examined.

Therefore:

```text
Time Complexity  = O(V + E)
Space Complexity = O(V)
```

## 24.3 DFS Complexity

With an adjacency list:

- Each vertex is visited once.
- Every adjacency entry is examined.

Therefore:

```text
Time Complexity  = O(V + E)
Space Complexity = O(V)
```

The DFS space includes the visited array and recursion stack in the worst case.

## 24.4 Grid Complexity

For an `R × C` grid:

```text
Time Complexity  = O(R × C)
Space Complexity = O(R × C)
```

---

# 25. Interview Problem Roadmap

Follow this order to build graph problem-solving skills.

## Phase 1: Graph Fundamentals

| Order | Problem / Topic | Priority |
|---|---|---|
| 1 | Graph representation | Must learn |
| 2 | Build adjacency list | Must learn |
| 3 | Build adjacency matrix | Must learn |
| 4 | BFS traversal | Must learn |
| 5 | DFS traversal | Must learn |
| 6 | BFS level traversal | Must learn |
| 7 | Iterative DFS | Must learn |
| 8 | Disconnected graph traversal | Must learn |

## Phase 2: BFS Problems

| Order | Problem | Pattern |
|---|---|---|
| 1 | BFS of Graph | Basic BFS |
| 2 | Level Order Traversal | Level BFS |
| 3 | Shortest Path in an Unweighted Graph | BFS Distance |
| 4 | Print Shortest Path | Parent Array |
| 5 | Number of Provinces | Connected Components |
| 6 | Rotting Oranges | Multi-Source BFS |
| 7 | Flood Fill | Grid BFS |
| 8 | 01 Matrix | Multi-Source BFS |
| 9 | Shortest Path in Binary Matrix | Grid BFS |
| 10 | Word Ladder | BFS on Implicit Graph |

## Phase 3: DFS Problems

| Order | Problem | Pattern |
|---|---|---|
| 1 | DFS of Graph | Basic DFS |
| 2 | Number of Provinces | Connected Components |
| 3 | Number of Islands | Grid DFS |
| 4 | Flood Fill | Grid DFS |
| 5 | Max Area of Island | DFS + Counting |
| 6 | Detect Cycle in Undirected Graph | Parent Tracking |
| 7 | Detect Cycle in Directed Graph | Recursion Stack |
| 8 | Surrounded Regions | Boundary DFS |
| 9 | Number of Enclaves | Boundary DFS |
| 10 | Clone Graph | DFS + HashMap |
| 11 | Topological Sort | DFS |
| 12 | Strongly Connected Components | Kosaraju's Algorithm |

## Phase 4: Advanced Graph Patterns

| Topic | Algorithm / Pattern |
|---|---|
| Cycle detection in directed graph | DFS / Kahn's Algorithm |
| Topological sorting | DFS / Kahn's Algorithm |
| Shortest path in weighted graph | Dijkstra |
| Negative edge weights | Bellman-Ford |
| All-pairs shortest paths | Floyd-Warshall |
| Minimum spanning tree | Prim's / Kruskal's |
| Bipartite graph | BFS / DFS Coloring |
| Strongly connected components | Kosaraju's / Tarjan's |
| Disjoint sets | Union-Find / DSU |

---

# 26. Revision Checklist

## Graph Fundamentals

- [ ] Understand vertices and edges.
- [ ] Understand directed and undirected graphs.
- [ ] Understand weighted and unweighted graphs.
- [ ] Understand connected components.
- [ ] Understand edge lists.
- [ ] Understand adjacency lists.
- [ ] Understand adjacency matrices.
- [ ] Build a graph using Java.

## BFS

- [ ] Understand the Queue data structure.
- [ ] Implement BFS using adjacency list.
- [ ] Implement BFS using adjacency matrix.
- [ ] Understand the visited array.
- [ ] Dry-run BFS manually.
- [ ] Understand level-order BFS.
- [ ] Handle disconnected graphs.
- [ ] Find shortest distances using BFS.
- [ ] Reconstruct shortest paths using a parent array.
- [ ] Understand multi-source BFS.
- [ ] Implement BFS on a 2D grid.

## DFS

- [ ] Understand recursive DFS.
- [ ] Implement DFS using recursion.
- [ ] Implement DFS using an iterative Stack.
- [ ] Understand the recursive call stack.
- [ ] Understand backtracking.
- [ ] Implement DFS using adjacency matrix.
- [ ] Handle disconnected graphs.
- [ ] Detect cycles in undirected graphs.
- [ ] Detect cycles in directed graphs.
- [ ] Find paths using DFS.
- [ ] Implement DFS on a 2D grid.

## Complexity

- [ ] Know BFS time complexity.
- [ ] Know DFS time complexity.
- [ ] Know adjacency-list space complexity.
- [ ] Know adjacency-matrix space complexity.
- [ ] Understand recursion-stack space.

---

# Final Interview Revision: Core Templates

## BFS Template

```java
public static void bfs(
        int start,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited) {

    Queue<Integer> queue = new LinkedList<>();

    visited[start] = true;

    queue.add(start);

    while (!queue.isEmpty()) {

        int node = queue.poll();

        System.out.print(node + " ");

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {

                visited[neighbor] = true;

                queue.add(neighbor);
            }
        }
    }
}
```

## DFS Recursive Template

```java
public static void dfs(
        int node,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited) {

    visited[node] = true;

    System.out.print(node + " ");

    for (int neighbor : graph.get(node)) {

        if (!visited[neighbor]) {

            dfs(neighbor, graph, visited);
        }
    }
}
```

## Disconnected Graph Template

Use this with either BFS or DFS:

```java
boolean[] visited = new boolean[vertices];

for (int i = 0; i < vertices; i++) {

    if (!visited[i]) {

        // Start BFS or DFS from this component
        bfs(i, graph, visited);

        // Or:
        // dfs(i, graph, visited);
    }
}
```

---

## Key Takeaways

1. **BFS uses Queue (FIFO)** and explores the graph level by level.
2. **DFS uses Stack (LIFO)** and explores as deeply as possible before backtracking.
3. Both BFS and DFS use a visited array to avoid revisiting vertices.
4. BFS finds shortest paths in unweighted graphs.
5. DFS is useful for cycle detection, connected components, topological sorting, and backtracking.
6. For disconnected graphs, use an outer loop to start traversal from every unvisited vertex.
7. Adjacency lists are generally preferred for sparse graphs.
8. Both BFS and DFS run in `O(V + E)` time with an adjacency list.

**Recommended learning order:** Master graph representation first, then BFS, recursive DFS, iterative DFS, disconnected components, cycle detection, shortest paths, and finally grid-based graph problems.