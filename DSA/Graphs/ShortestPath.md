# Graph DSA – Shortest Path Algorithms (Java 17)

## Table of Contents

1. [Introduction to Shortest Path](#1-introduction-to-shortest-path)
2. [Shortest Path Algorithm Selection](#2-shortest-path-algorithm-selection)
3. [BFS – Unweighted Graph](#3-bfs--shortest-path-in-unweighted-graph)
4. [Dijkstra's Algorithm](#4-dijkstras-algorithm)
5. [Bellman-Ford Algorithm](#5-bellman-ford-algorithm)
6. [Shortest Path in DAG](#6-shortest-path-in-dag)
7. [Floyd-Warshall Algorithm](#7-floyd-warshall-algorithm)
8. [Shortest Path Reconstruction](#8-shortest-path-reconstruction)
9. [Algorithm Comparison](#9-algorithm-comparison)
10. [Important Edge Cases](#10-important-edge-cases)
11. [Interview Practice Problems](#11-interview-practice-problems)
12. [Revision Checklist](#12-revision-checklist)

---

## 1. Introduction to Shortest Path

A shortest path is the path between two vertices in a graph with the minimum total cost or distance.

### Important Terminology

| Term | Meaning |
|---|---|
| Source | Starting vertex |
| Destination | Target vertex |
| Distance | Minimum cost from source to a vertex |
| Relaxation | Updating a distance when a shorter path is found |
| Weighted graph | Graph whose edges have weights |
| Unweighted graph | Graph whose edges have equal cost |
| Negative edge | Edge with a negative weight |
| Negative cycle | Cycle whose total weight is negative |
| Unreachable vertex | No path exists from the source |

### Relaxation Concept

Suppose:

- Distance to node A = 5
- Edge A → B = 3
- Current distance to B = 10

New possible distance:

`5 + 3 = 8`

Since 8 is smaller than 10, update:

`dist[B] = 8`

General formula:

```java
if (dist[u] + weight < dist[v]) {
    dist[v] = dist[u] + weight;
}
```

---

## 2. Shortest Path Algorithm Selection

| Scenario | Algorithm | Time Complexity |
|---|---|---|
| Unweighted graph | BFS | O(V + E) |
| Weighted graph with non-negative weights | Dijkstra | O((V + E) log V) |
| Graph with negative weights | Bellman-Ford | O(V × E) |
| Directed Acyclic Graph (DAG) | Topological Sort + Relaxation | O(V + E) |
| Shortest paths between all pairs | Floyd-Warshall | O(V³) |

### Decision Rule

- No weights or equal weights → BFS
- Positive or zero weights → Dijkstra
- Negative weights → Bellman-Ford
- DAG → Topological Sort + Relaxation
- All-pairs shortest path → Floyd-Warshall

---

## 3. BFS – Shortest Path in Unweighted Graph

### When to Use

Use BFS when every edge has equal cost.

BFS explores the graph level by level. The first time a vertex is reached, its distance from the source is minimum.

### Example

```text
0 -- 1 -- 3
|    |
2 -- 4
```

Starting node: `0`

Possible shortest distances:

| Vertex | Distance |
|---|---:|
| 0 | 0 |
| 1 | 1 |
| 2 | 1 |
| 3 | 2 |
| 4 | 2 |

### Java Code

```java
import java.util.*;

public class BFSShortestPath {

    public static int[] shortestPath(
            int vertices,
            List<List<Integer>> adj,
            int source) {

        int[] dist = new int[vertices];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new LinkedList<>();

        dist[source] = 0;
        queue.offer(source);

        while (!queue.isEmpty()) {

            int node = queue.poll();

            for (int neighbor : adj.get(node)) {

                if (dist[neighbor] == -1) {

                    dist[neighbor] = dist[node] + 1;

                    queue.offer(neighbor);
                }
            }
        }

        return dist;
    }
}
```

### Complexity

- Time: O(V + E)
- Space: O(V)

---

## 4. Dijkstra's Algorithm

### When to Use

Use Dijkstra when:

- The graph is weighted.
- All edge weights are non-negative.
- You need the shortest distance from one source to other vertices.

**Important:** Dijkstra does not work correctly with negative edge weights.

### Core Idea

1. Initialize all distances to infinity.
2. Set source distance to 0.
3. Use a PriorityQueue to select the vertex with the smallest current distance.
4. Visit its neighbors.
5. Relax edges whenever a shorter distance is found.
6. Continue until the queue is empty.

### Example Graph

```text
        4
   0 ------- 1
   |         |
 10|        3|
   |         |
   2 ------- 3
        2
```

Edges:

```java
int[][] edges = {
    {0, 1, 4},
    {0, 2, 10},
    {1, 2, 3},
    {1, 3, 5},
    {2, 3, 2}
};
```

This example treats the graph as undirected.

Starting node: `0`

Expected distances:

```text
Vertex:    0  1  2  3
Distance:  0  4  7  9
```

Shortest path to vertex 3:

```text
0 → 1 → 2 → 3

Total cost = 4 + 3 + 2 = 9
```

### Java Code – Dijkstra

```java
import java.util.*;

public class Dijkstra {

    public static void shortestPath(
            int vertices,
            List<List<int[]>> adj,
            int source) {

        int[] dist = new int[vertices];

        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(
                    (a, b) -> Integer.compare(a[1], b[1])
                );

        dist[source] = 0;

        pq.offer(new int[]{source, 0});

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int node = current[0];
            int currentDistance = current[1];

            // Ignore outdated queue entries
            if (currentDistance != dist[node]) {
                continue;
            }

            for (int[] edge : adj.get(node)) {

                int neighbor = edge[0];
                int weight = edge[1];

                int newDistance = currentDistance + weight;

                if (newDistance < dist[neighbor]) {

                    dist[neighbor] = newDistance;

                    pq.offer(new int[]{
                        neighbor,
                        newDistance
                    });
                }
            }
        }

        System.out.println(Arrays.toString(dist));
    }
}
```

### Building Weighted Adjacency List

For an undirected graph:

```java
List<List<int[]>> adj = new ArrayList<>();

for (int i = 0; i < vertices; i++) {
    adj.add(new ArrayList<>());
}

for (int[] edge : edges) {

    int u = edge[0];
    int v = edge[1];
    int weight = edge[2];

    adj.get(u).add(new int[]{v, weight});
    adj.get(v).add(new int[]{u, weight});
}
```

For a directed graph, add only:

```java
adj.get(u).add(new int[]{v, weight});
```

### Complexity

- Time: O((V + E) log V) with adjacency list and priority queue
- Space: O(V + E)

### Important Interview Points

- PriorityQueue is used to get the minimum-distance vertex.
- Relaxation updates shorter distances.
- Stale entries are skipped using `currentDistance != dist[node]`.
- Dijkstra cannot handle negative edge weights.
- Use `long` for distances if edge weights or total path costs may exceed the `int` range.

---

## 5. Bellman-Ford Algorithm

### When to Use

Use Bellman-Ford when:

- The graph contains negative edge weights.
- You need shortest paths from a single source.
- You need to detect reachable negative-weight cycles.

### Core Idea

Relax all edges `V - 1` times.

Why V - 1?

A shortest simple path in a graph with V vertices can contain at most V - 1 edges.

After these rounds, perform one additional relaxation check:

- If a distance can still be reduced, a reachable negative-weight cycle exists.
- Otherwise, shortest distances have been calculated.

### Example

```text
0 → 1 (4)
0 → 2 (5)
1 → 2 (-2)
1 → 3 (6)
2 → 3 (3)
3 → 4 (2)
```

Edges:

```java
int[][] edges = {
    {0, 1, 4},
    {0, 2, 5},
    {1, 2, -2},
    {1, 3, 6},
    {2, 3, 3},
    {3, 4, 2}
};
```

Starting node: `0`

Expected distances:

```text
[0, 4, 2, 5, 7]
```

### Java Code

```java
import java.util.*;

public class BellmanFord {

    public static void shortestPath(
            int vertices,
            int[][] edges,
            int source) {

        int[] dist = new int[vertices];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[source] = 0;

        // Relax all edges V - 1 times
        for (int i = 0; i < vertices - 1; i++) {

            boolean updated = false;

            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int weight = edge[2];

                if (dist[u] != Integer.MAX_VALUE &&
                    dist[u] + weight < dist[v]) {

                    dist[v] = dist[u] + weight;

                    updated = true;
                }
            }

            // Early termination
            if (!updated) {
                break;
            }
        }

        // Negative cycle detection
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];

            if (dist[u] != Integer.MAX_VALUE &&
                dist[u] + weight < dist[v]) {

                System.out.println("Negative cycle detected");
                return;
            }
        }

        System.out.println(Arrays.toString(dist));
    }
}
```

### Complexity

- Time: O(V × E)
- Space: O(V)

### Important Interview Points

- Supports negative edge weights.
- Detects reachable negative-weight cycles.
- Performs V - 1 relaxation rounds.
- Uses an edge list conveniently.
- A negative undirected edge creates a negative cycle because the edge can be traversed in both directions.

---

## 6. Shortest Path in DAG

DAG means Directed Acyclic Graph.

### When to Use

Use this algorithm when:

- The graph is directed.
- The graph contains no cycles.
- Edge weights may be positive or negative.

### Core Idea

1. Find the topological ordering.
2. Initialize source distance as 0.
3. Process vertices in topological order.
4. Relax outgoing edges.

Because a DAG has no cycles, each vertex can be processed in a valid dependency order.

### Example

```text
0 → 1 (2)
0 → 2 (1)
1 → 3 (3)
2 → 3 (2)
3 → 4 (4)
```

Starting node: `0`

Expected distances:

```text
[0, 2, 1, 3, 7]
```

### Java Code

```java
import java.util.*;

public class DAGShortestPath {

    static void topoDFS(
            int node,
            List<List<int[]>> adj,
            boolean[] visited,
            Stack<Integer> stack) {

        visited[node] = true;

        for (int[] edge : adj.get(node)) {

            int neighbor = edge[0];

            if (!visited[neighbor]) {
                topoDFS(neighbor, adj, visited, stack);
            }
        }

        stack.push(node);
    }

    public static int[] shortestPath(
            int vertices,
            List<List<int[]>> adj,
            int source) {

        boolean[] visited = new boolean[vertices];

        Stack<Integer> stack = new Stack<>();

        // Topological sorting
        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {
                topoDFS(i, adj, visited, stack);
            }
        }

        int[] dist = new int[vertices];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[source] = 0;

        // Relax vertices in topological order
        while (!stack.isEmpty()) {

            int node = stack.pop();

            if (dist[node] == Integer.MAX_VALUE) {
                continue;
            }

            for (int[] edge : adj.get(node)) {

                int neighbor = edge[0];
                int weight = edge[1];

                if (dist[node] + weight < dist[neighbor]) {

                    dist[neighbor] =
                            dist[node] + weight;
                }
            }
        }

        return dist;
    }
}
```

### Complexity

- Time: O(V + E)
- Space: O(V + E)

### Important Interview Points

- Works only for DAGs.
- Supports negative edge weights.
- Faster than Bellman-Ford for DAGs.
- Topological sorting is the key step.

---

## 7. Floyd-Warshall Algorithm

### When to Use

Use Floyd-Warshall when you need shortest distances between every pair of vertices.

Unlike BFS, Dijkstra, and Bellman-Ford, which are commonly used for single-source shortest paths, Floyd-Warshall solves the all-pairs shortest-path problem.

### Core Idea

Try every vertex as an intermediate vertex.

For each pair `(i, j)`, check whether travelling through `k` gives a shorter path.

Formula:

```java
dist[i][j] = Math.min(
    dist[i][j],
    dist[i][k] + dist[k][j]
);
```

### Example

Directed edges:

```text
0 → 1 = 5
0 → 2 = 10
1 → 2 = 3
1 → 3 = 9
2 → 3 = 1
```

Initial matrix:

```text
     0    1    2    3
0    0    5   10   INF
1   INF   0    3    9
2   INF  INF   0    1
3   INF  INF  INF   0
```

Final shortest-distance matrix:

```text
     0    1    2    3
0    0    5    8    9
1   INF   0    3    4
2   INF  INF   0    1
3   INF  INF  INF   0
```

### Java Code

```java
import java.util.*;

public class FloydWarshall {

    public static void shortestPath(
            int[][] dist,
            int vertices) {

        for (int k = 0; k < vertices; k++) {

            for (int i = 0; i < vertices; i++) {

                for (int j = 0; j < vertices; j++) {

                    if (dist[i][k] != Integer.MAX_VALUE &&
                        dist[k][j] != Integer.MAX_VALUE) {

                        dist[i][j] = Math.min(
                            dist[i][j],
                            dist[i][k] + dist[k][j]
                        );
                    }
                }
            }
        }

        // Negative cycle detection
        for (int i = 0; i < vertices; i++) {

            if (dist[i][i] < 0) {
                System.out.println("Negative cycle detected");
                return;
            }
        }

        for (int[] row : dist) {
            System.out.println(Arrays.toString(row));
        }
    }
}
```

### Complexity

- Time: O(V³)
- Space: O(V²)

### Important Interview Points

- Calculates all-pairs shortest distances.
- Supports negative edge weights.
- Cannot produce meaningful finite shortest paths when a relevant negative cycle exists.
- Negative cycle detection: `dist[i][i] < 0`.
- Uses dynamic programming.

---

## 8. Shortest Path Reconstruction

Sometimes an interview question asks for the actual path, not just the minimum distance.

For example:

```text
Shortest distance = 9
Shortest path = 0 → 1 → 2 → 3
```

### Approach Using Parent Array

Maintain a `parent[]` array.

Whenever a shorter path is found:

```java
parent[neighbor] = node;
```

After Dijkstra finishes, trace backwards from the destination to the source.

### Java Code – Path Reconstruction

```java
import java.util.*;

public class PathReconstruction {

    public static List<Integer> buildPath(
            int source,
            int destination,
            int[] parent) {

        List<Integer> path = new ArrayList<>();

        int node = destination;

        while (node != -1) {

            path.add(node);

            if (node == source) {
                break;
            }

            node = parent[node];
        }

        if (path.get(path.size() - 1) != source) {
            return new ArrayList<>();
        }

        Collections.reverse(path);

        return path;
    }
}
```

Initialize parent:

```java
int[] parent = new int[vertices];

Arrays.fill(parent, -1);
```

Update during relaxation:

```java
if (newDistance < dist[neighbor]) {

    dist[neighbor] = newDistance;

    parent[neighbor] = node;
}
```

---

## 9. Algorithm Comparison

| Feature | BFS | Dijkstra | Bellman-Ford | DAG | Floyd-Warshall |
|---|---|---|---|---|---|
| Graph type | Unweighted | Weighted | Weighted | DAG | Weighted |
| Negative edges | No meaningful negative weights | No | Yes | Yes | Yes |
| Negative cycle detection | No | No | Yes | Not applicable | Yes |
| Single source | Yes | Yes | Yes | Yes | No |
| All pairs | No | No | No | No | Yes |
| Main technique | Queue | PriorityQueue | Edge relaxation | Topological sort | Dynamic programming |
| Time | O(V+E) | O((V+E)logV) | O(VE) | O(V+E) | O(V³) |

---

## 10. Important Edge Cases

Always consider these scenarios in shortest-path problems:

1. **Disconnected graph:** Some vertices may be unreachable.
2. **Zero-weight edges:** Dijkstra supports zero-weight edges.
3. **Negative-weight edges:** Use Bellman-Ford or a suitable DAG algorithm.
4. **Negative cycles:** Shortest paths may not have a finite minimum.
5. **Multiple shortest paths:** More than one path may have the same minimum cost.
6. **Source equals destination:** Distance is 0.
7. **Large weights:** Prefer `long` when path sums may exceed `int`.
8. **Directed vs undirected:** Build adjacency lists according to graph direction.
9. **Duplicate edges:** The algorithm should still find the minimum path.
10. **Unreachable destination:** Return an appropriate unreachable value such as `-1` or infinity.

---

## 11. Interview Practice Problems

### Beginner

1. Shortest Path in an Unweighted Graph
2. Shortest Path in a Binary Maze
3. Find the Shortest Path in an Undirected Graph
4. Find the Shortest Distance from a Source

### Intermediate

5. Shortest Path in a DAG
6. Dijkstra's Algorithm
7. Network Delay Time
8. Path With Minimum Effort
9. Cheapest Flights Within K Stops
10. Find the City With the Smallest Number of Neighbors

### Advanced

11. Bellman-Ford Algorithm
12. Floyd-Warshall Algorithm
13. Find the Shortest Path in a Weighted Graph
14. Shortest Path Visiting All Nodes
15. Word Ladder
16. Shortest Path in a Grid With Obstacles

---

## 12. Revision Checklist

### BFS
- [ ] Understand why BFS gives shortest paths in unweighted graphs.
- [ ] Implement distance array.
- [ ] Handle disconnected graphs.
- [ ] Reconstruct the shortest path.

### Dijkstra
- [ ] Understand PriorityQueue.
- [ ] Understand relaxation.
- [ ] Implement weighted adjacency list.
- [ ] Understand stale-entry checking.
- [ ] Reconstruct the shortest path using parent array.
- [ ] Understand why negative edges are not supported.

### Bellman-Ford
- [ ] Understand V - 1 iterations.
- [ ] Implement edge relaxation.
- [ ] Detect negative cycles.
- [ ] Handle negative edge weights.

### DAG Shortest Path
- [ ] Understand topological sorting.
- [ ] Perform relaxation in topological order.
- [ ] Handle negative weights.

### Floyd-Warshall
- [ ] Understand intermediate vertices.
- [ ] Implement the three nested loops.
- [ ] Understand all-pairs shortest paths.
- [ ] Detect negative cycles.

---

## Final Interview Strategy

Recommended learning order:

1. BFS shortest path
2. Dijkstra's algorithm
3. Dijkstra with path reconstruction
4. Bellman-Ford
5. Shortest path in DAG
6. Floyd-Warshall
7. Grid-based shortest path problems
8. Advanced shortest-path variations

**Most important for interviews:** Master BFS and Dijkstra first. Then understand Bellman-Ford, DAG shortest path, and Floyd-Warshall, including when each algorithm should be selected.
