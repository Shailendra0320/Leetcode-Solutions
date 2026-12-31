# [1791. Find Center of Star Graph](https://leetcode.com/problems/find-center-of-star-graph/)

![LeetCode](https://img.shields.io/badge/LeetCode-1791-orange?style=for-the-badge&logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Topic](https://img.shields.io/badge/Topic-Graph-blue?style=for-the-badge)

<p align="center">
  <a href="https://github.com/Shailendra0320">
    <img src="https://img.shields.io/badge/GitHub-Shailendra0320-181717?style=for-the-badge&logo=github" alt="GitHub"/>
  </a>
  <a href="https://leetcode.com/u/Shailu03/">
    <img src="https://img.shields.io/badge/LeetCode-Main-orange?style=for-the-badge&logo=leetcode" alt="LeetCode Main"/>
  </a>
  <a href="https://leetcode.com/u/ShailendraLeetcode03/">
    <img src="https://img.shields.io/badge/LeetCode-Alternate-yellow?style=for-the-badge&logo=leetcode" alt="LeetCode Alternate"/>
  </a>
  <a href="https://shailendra0320.github.io/shailendra-portfolio/">
    <img src="https://img.shields.io/badge/Portfolio-Visit-0A66C2?style=for-the-badge&logo=googlechrome" alt="Portfolio"/>
  </a>
</p>

---

## Table of Contents

1. [Problem Overview](#problem-overview)
2. [Problem Statement](#problem-statement)
3. [Examples](#examples)
4. [Constraints](#constraints)
5. [Understanding a Star Graph](#understanding-a-star-graph)
6. [Important Graph Observations](#important-graph-observations)
7. [Approach 1 — Common Vertex of the First Two Edges](#approach-1--common-vertex-of-the-first-two-edges)
8. [Approach 2 — Degree Counting](#approach-2--degree-counting)
9. [Approach 3 — Frequency Counting](#approach-3--frequency-counting)
10. [Approach Comparison](#approach-comparison)
11. [Java Solutions](#java-solutions)
12. [C++ Solutions](#c-solutions)
13. [Python Solutions](#python-solutions)
14. [Detailed Dry Runs](#detailed-dry-runs)
15. [Correctness Proof](#correctness-proof)
16. [Complexity Analysis](#complexity-analysis)
17. [Edge Cases](#edge-cases)
18. [Common Mistakes](#common-mistakes)
19. [Why the First Two Edges Are Enough](#why-the-first-two-edges-are-enough)
20. [Graph Theory Concepts](#graph-theory-concepts)
21. [Interview Explanation](#interview-explanation)
22. [Frequently Asked Questions](#frequently-asked-questions)
23. [Key Takeaways](#key-takeaways)

---

# Problem Overview

| Property | Details |
|---|---|
| Problem Number | 1791 |
| Problem Name | Find Center of Star Graph |
| Platform | LeetCode |
| Difficulty | Easy |
| Main Topic | Graph |
| Other Topics | Degree Counting, Array |
| Input | Number of nodes and an edge list |
| Output | Center node of the star graph |
| Optimal Time | `O(1)` |
| Optimal Auxiliary Space | `O(1)` |

## Problem Statement

There is an undirected star graph consisting of `n` nodes labelled from `1` to `n`.

A star graph is a graph where there is one central node and exactly `n - 1` edges connecting the center node with every other node.

You are given a 2D integer array `edges` where each `edges[i] = [u, v]` represents an undirected edge between nodes `u` and `v`.

Return the center of the given star graph.

The input is guaranteed to represent a valid star graph.

## What Do We Need to Find?

We need to identify the one node that is directly connected to all the other nodes.

For a star graph:

- The center has degree `n - 1`.
- Every other node has degree `1`.
- Every edge contains the center node.
- Any two distinct edges share exactly one endpoint: the center.

The problem does not ask us to construct the graph or find a path. We only need to identify the central vertex.

---

# Examples

## Example 1

**Input:**

```text
n = 4
edges = [[1,2],[2,3],[4,2]]
```

**Output:**

```text
2
```

**Explanation:**

The graph contains four nodes and three edges.

```text
       1
       |
       2
      / \
     3   4
```

Node `2` is connected to nodes `1`, `3`, and `4`.

Therefore:

- Degree of node `1` = 1
- Degree of node `2` = 3
- Degree of node `3` = 1
- Degree of node `4` = 1

Node `2` is connected to every other node, so the answer is `2`.

## Example 2

**Input:**

```text
n = 5
edges = [[1,2],[5,1],[1,3],[1,4]]
```

**Output:**

```text
1
```

**Explanation:**

The graph looks like this:

```text
       2
       |
       1
     / | \
    5  3  4
```

Node `1` is common to every edge and has degree `4`.

Therefore, the center is `1`.

---

# Constraints

```text
3 <= n <= 10^5

edges.length == n - 1

edges[i].length == 2

1 <= u_i, v_i <= n

u_i != v_i

The given graph is a star graph.
```

## Understanding the Constraints

1. There are at least three nodes. This guarantees that at least two edges are available.
2. There are exactly `n - 1` edges, as expected in a star graph.
3. Every edge connects two distinct vertices.
4. Node labels are between `1` and `n`.
5. The graph is guaranteed to be a star graph, so we do not need to validate whether it is a star.
6. Since the input is guaranteed to be valid, we can directly use the first two edges to identify the center.

---

# Understanding a Star Graph

A star graph is a special type of undirected graph.

It consists of:

- One central vertex.
- Several leaf vertices.
- An edge from the center to each leaf.
- No edges between leaf vertices.

For `n` vertices, a star graph contains exactly `n - 1` edges.

## General Structure

```text
             Leaf
               |
               |
    Leaf ----- Center ----- Leaf
               |
               |
             Leaf
```

The central node is the only vertex connected to all remaining vertices.

## Degree of a Vertex

The degree of an undirected graph vertex is the number of edges connected to it.

For a star graph with `n` vertices:

```text
Degree(center) = n - 1

Degree(each leaf) = 1
```

For example, consider:

```text
edges = [[1,2], [2,3], [2,4], [2,5]]
```

The degrees are:

| Node | Connected Nodes | Degree |
|---|---|---:|
| 1 | 2 | 1 |
| 2 | 1, 3, 4, 5 | 4 |
| 3 | 2 | 1 |
| 4 | 2 | 1 |
| 5 | 2 | 1 |

The node with degree `n - 1` is the center.

## Why Is the Center Unique?

For `n >= 3`, a star graph has exactly one center.

The center is connected to all `n - 1` other nodes. Each leaf is connected only to the center.

Therefore, no leaf can have the same degree as the center.

---

# Important Graph Observations

Before choosing an algorithm, observe the special properties of the input.

## Observation 1: Every Edge Contains the Center

Every edge connects the center to one leaf.

For example:

```text
edges = [
    [1, 2],
    [2, 3],
    [4, 2],
    [2, 5]
]
```

The center `2` appears in every edge.

## Observation 2: The First Two Edges Share the Center

Consider any two different edges in a star graph:

```text
Edge 1 = [a, center]

Edge 2 = [center, b]
```

Their common endpoint is the center.

Since the graph has at least three nodes, the first two edges must be different and have one common endpoint.

This gives us the simplest solution.

## Observation 3: The Center Has the Maximum Degree

The center is connected to all other nodes.

Its degree is:

```text
n - 1
```

Every other node has degree:

```text
1
```

Therefore, counting the degree of each node also identifies the center.

## Observation 4: The Input Is Already Guaranteed to Be a Star

We do not need:

- DFS.
- BFS.
- Adjacency-list construction.
- Cycle detection.
- Connected-component detection.
- Graph validation.
- Sorting.

The special structure of the graph makes the problem much simpler than a general graph-center problem.

---

# Approach 1 — Common Vertex of the First Two Edges

## Intuition

The most important property of a star graph is that every edge contains the center node.

Therefore, if we inspect only the first two edges, their common endpoint must be the center.

Suppose:

```text
edges[0] = [a, b]

edges[1] = [c, d]
```

There are only two possibilities for the common vertex:

- `a == c` or `a == d`
- Otherwise, `b` must be the common vertex.

Because the graph is guaranteed to be a star graph, the two edges have exactly one common endpoint.

## How to Recognize This Pattern

Look for these clues:

1. The graph is explicitly described as a star graph.
2. Every edge connects the center to a leaf.
3. At least two edges are guaranteed.
4. The same center appears in every edge.

Whenever two edges of a star graph are given, their common endpoint identifies the center.

## Algorithm

1. Read the first edge.
2. Read the second edge.
3. Compare the first endpoint of the first edge with both endpoints of the second edge.
4. If a match is found, return that endpoint.
5. Otherwise, return the second endpoint of the first edge.

## Pseudocode

```text
function findCenter(edges):

    a = edges[0][0]
    b = edges[0][1]

    c = edges[1][0]
    d = edges[1][1]

    if a == c OR a == d:
        return a

    return b
```

## Flowchart

```text
             START
               |
               v
       Read first two edges
               |
               v
       a = edges[0][0]
       b = edges[0][1]
       c = edges[1][0]
       d = edges[1][1]
               |
               v
         Is a == c or d?
           /       \
         YES        NO
          |          |
          v          v
       Return a   Return b
          |          |
          v          v
                 END
```

## Why Does It Work?

Both selected edges must contain the center.

Since each edge has exactly two endpoints and the two leaf nodes are distinct, the only common endpoint is the center.

Thus, the common endpoint of the first two edges is necessarily the required answer.

## Complexity

- **Time Complexity:** `O(1)` — only four endpoint values are inspected.
- **Auxiliary Space Complexity:** `O(1)` — only a constant number of variables are used.

This is the optimal approach.

---

# Approach 2 — Degree Counting

## Intuition

In an undirected graph, the degree of a vertex is the number of edges connected to it.

For a star graph:

```text
Center degree = n - 1

Leaf degree = 1
```

Therefore, we can count how many times each node appears in the edge list.

The node appearing `n - 1` times is the center.

## How to Recognize This Pattern

Use degree counting when:

- The problem asks for a central or highly connected vertex.
- The graph is undirected.
- The center is connected to every other node.
- The degree of the center is known from the graph structure.

## Algorithm

1. Create a degree array of size `n + 1`.
2. Traverse every edge.
3. For each edge `[u, v]`, increment `degree[u]` and `degree[v]`.
4. Traverse the degree array.
5. Return the node whose degree is `n - 1`.

## Pseudocode

```text
function findCenter(n, edges):

    degree = array of size n + 1 initialized with 0

    for each edge [u, v] in edges:

        degree[u] = degree[u] + 1
        degree[v] = degree[v] + 1

    for node from 1 to n:

        if degree[node] == n - 1:
            return node
```

## Dry Run

Input:

```text
n = 4

edges = [
    [1, 2],
    [2, 3],
    [4, 2]
]
```

Initially:

```text
degree = [0, 0, 0, 0, 0]
```

Process edge `[1, 2]`:

```text
degree[1] = 1
degree[2] = 1
```

Process edge `[2, 3]`:

```text
degree[2] = 2
degree[3] = 1
```

Process edge `[4, 2]`:

```text
degree[4] = 1
degree[2] = 3
```

Final degree array:

| Node | Degree |
|---|---:|
| 1 | 1 |
| 2 | 3 |
| 3 | 1 |
| 4 | 1 |

Since:

```text
n - 1 = 4 - 1 = 3
```

Node `2` has degree `3`.

Output:

```text
2
```

## Complexity

- **Time Complexity:** `O(n)` because there are `n - 1` edges and we inspect the degree array.
- **Auxiliary Space Complexity:** `O(n)` for the degree array.

---

# Approach 3 — Frequency Counting

## Intuition

Every edge contains two vertices.

The center appears in all `n - 1` edges, while every leaf appears in exactly one edge.

Therefore, instead of explicitly constructing an adjacency list or calculating graph degrees, we can simply count the occurrences of every node in the edge list.

The node with frequency `n - 1` is the center.

This approach is closely related to degree counting, because the frequency of a vertex in the edge list is exactly its degree in an undirected graph.

## Algorithm

1. Create a frequency array of size `n + 1`.
2. Traverse the edges.
3. Increment the frequency of both endpoints.
4. Find the node whose frequency equals `n - 1`.
5. Return that node.

## Pseudocode

```text
function findCenter(n, edges):

    frequency = array of size n + 1 initialized with 0

    for each edge in edges:

        for each node in edge:
            frequency[node]++

    for node from 1 to n:

        if frequency[node] == n - 1:
            return node
```

## Complexity

- **Time Complexity:** `O(n)` — each of the `n - 1` edges contributes two endpoint updates.
- **Auxiliary Space Complexity:** `O(n)` — frequency array of size `n + 1`.

## Difference Between Approach 2 and Approach 3

The two approaches use the same mathematical property.

| Approach 2 | Approach 3 |
|---|---|
| Calls the array `degree` | Calls the array `frequency` |
| Counts incident edges | Counts endpoint occurrences |
| Uses two explicit increments | Can iterate over both endpoints |
| Returns degree `n - 1` | Returns frequency `n - 1` |

For an undirected edge list, these are equivalent.

Approach 1 is better because it avoids processing all edges.

---

# Approach Comparison

| Feature | Approach 1 | Approach 2 | Approach 3 |
|---|---|---|---|
| Technique | Common endpoint | Degree counting | Frequency counting |
| Edges processed | 2 | All | All |
| Time | `O(1)` | `O(n)` | `O(n)` |
| Auxiliary space | `O(1)` | `O(n)` | `O(n)` |
| Implementation | Very simple | Simple | Simple |
| Recommended | Yes | Alternative | Alternative |

---

# Java Solutions

## Approach 1 — Common Vertex of the First Two Edges

```java
// Approach-1: Common Vertex of First Two Edges
// T.C: O(1)
// S.C: O(1)

class Solution {

    public int findCenter(int[][] edges) {

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }
}
```

### Explanation

- Store both endpoints of the first edge.
- Inspect the endpoints of the second edge.
- If the first endpoint of the first edge appears in the second edge, it is the center.
- Otherwise, the second endpoint of the first edge must be the center.

Only the first two edges are needed.

## Approach 2 — Degree Counting

```java
// Approach-2: Degree Counting
// T.C: O(n)
// S.C: O(n)

class Solution2 {

    public int findCenter(int[][] edges) {

        int n = edges.length + 1;

        int[] degree = new int[n + 1];

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            degree[u]++;
            degree[v]++;
        }

        for (int node = 1; node <= n; node++) {

            if (degree[node] == n - 1) {
                return node;
            }
        }

        return -1;
    }
}
```

### Explanation

- A star graph with `n` nodes has `n - 1` edges.
- The center participates in all edges.
- Increment the degree of both endpoints for each edge.
- The center is the node whose degree is `n - 1`.

The final `-1` is only a defensive fallback. Under the given constraints, the center is guaranteed to exist.

## Approach 3 — Frequency Counting

```java
// Approach-3: Frequency Counting
// T.C: O(n)
// S.C: O(n)

class Solution3 {

    public int findCenter(int[][] edges) {

        int n = edges.length + 1;

        int[] frequency = new int[n + 1];

        for (int[] edge : edges) {

            for (int node : edge) {
                frequency[node]++;
            }
        }

        for (int node = 1; node <= n; node++) {

            if (frequency[node] == n - 1) {
                return node;
            }
        }

        return -1;
    }
}
```

### Java Notes

- The required LeetCode method is `findCenter(int[][] edges)`.
- Node labels start from `1`, so the degree and frequency arrays use size `n + 1`.
- The first approach is the most efficient.
- Submit only one class named `Solution` at a time.

---

# C++ Solutions

## Approach 1 — Common Vertex of the First Two Edges

```cpp
// Approach-1: Common Vertex of First Two Edges
// T.C: O(1)
// S.C: O(1)

class Solution {

public:

    int findCenter(vector<vector<int>>& edges) {

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }
};
```

### Explanation

The first two edges share exactly one endpoint in a valid star graph. That shared endpoint is the center.

## Approach 2 — Degree Counting

```cpp
// Approach-2: Degree Counting
// T.C: O(n)
// S.C: O(n)

class Solution2 {

public:

    int findCenter(vector<vector<int>>& edges) {

        int n = edges.size() + 1;

        vector<int> degree(n + 1, 0);

        for (auto& edge : edges) {

            int u = edge[0];
            int v = edge[1];

            degree[u]++;
            degree[v]++;
        }

        for (int node = 1; node <= n; node++) {

            if (degree[node] == n - 1) {
                return node;
            }
        }

        return -1;
    }
};
```

### Explanation

Each undirected edge contributes one degree to each endpoint. The center receives `n - 1` degree increments.

## Approach 3 — Frequency Counting

```cpp
// Approach-3: Frequency Counting
// T.C: O(n)
// S.C: O(n)

class Solution3 {

public:

    int findCenter(vector<vector<int>>& edges) {

        int n = edges.size() + 1;

        vector<int> frequency(n + 1, 0);

        for (const auto& edge : edges) {

            for (int node : edge) {
                frequency[node]++;
            }
        }

        for (int node = 1; node <= n; node++) {

            if (frequency[node] == n - 1) {
                return node;
            }
        }

        return -1;
    }
};
```

### C++ Notes

- The required function signature is `int findCenter(vector<vector<int>>& edges)`.
- `vector<int>` is sufficient because node labels are bounded by `n`.
- No graph adjacency list is necessary.
- The first approach only accesses two rows of the edge list.

---

# Python Solutions

## Approach 1 — Common Vertex of the First Two Edges

```python
# Approach-1: Common Vertex of First Two Edges
# T.C: O(1)
# S.C: O(1)

class Solution:

    def findCenter(self, edges: List[List[int]]) -> int:

        a, b = edges[0]
        c, d = edges[1]

        if a == c or a == d:
            return a

        return b
```

### Explanation

The first two edges must share the center. Compare the first endpoint of the first edge with both endpoints of the second edge. If neither matches, the other endpoint of the first edge is the center.

## Approach 2 — Degree Counting

```python
# Approach-2: Degree Counting
# T.C: O(n)
# S.C: O(n)

class Solution2:

    def findCenter(self, edges: List[List[int]]) -> int:

        n = len(edges) + 1

        degree = [0] * (n + 1)

        for u, v in edges:

            degree[u] += 1
            degree[v] += 1

        for node in range(1, n + 1):

            if degree[node] == n - 1:
                return node

        return -1
```

### Explanation

Count the number of incident edges for every node. The node with degree `n - 1` is the center.

## Approach 3 — Frequency Counting

```python
# Approach-3: Frequency Counting
# T.C: O(n)
# S.C: O(n)

class Solution3:

    def findCenter(self, edges: List[List[int]]) -> int:

        n = len(edges) + 1

        frequency = [0] * (n + 1)

        for edge in edges:

            for node in edge:
                frequency[node] += 1

        for node in range(1, n + 1):

            if frequency[node] == n - 1:
                return node

        return -1
```

### Python Notes

- The required method is `findCenter`.
- Add `from typing import List` if using the type annotations in a local Python file.
- Python's list indexing makes the frequency-array approach straightforward.
- The first approach is preferred for this problem.

---

# Detailed Dry Runs

## Dry Run 1 — Center Is the Second Endpoint of the First Edge

Input:

```text
edges = [[1,2], [2,3], [4,2]]
```

Take the first two edges:

```text
First edge  = [1, 2]
Second edge = [2, 3]
```

Assign:

```text
a = 1
b = 2

c = 2
d = 3
```

Check:

```text
a == c  -> 1 == 2 -> false

a == d  -> 1 == 3 -> false
```

Neither condition is true.

Therefore:

```text
return b
return 2
```

Output:

```text
2
```

## Dry Run 2 — Center Is the First Endpoint of the First Edge

Input:

```text
edges = [[1,2], [5,1], [1,3], [1,4]]
```

Take the first two edges:

```text
First edge  = [1, 2]
Second edge = [5, 1]
```

Assign:

```text
a = 1
b = 2

c = 5
d = 1
```

Check:

```text
a == c  -> 1 == 5 -> false

a == d  -> 1 == 1 -> true
```

The condition is true.

Therefore:

```text
return a
return 1
```

Output:

```text
1
```

## Dry Run 3 — Larger Star Graph

Input:

```text
n = 6

edges = [
    [3,1],
    [2,3],
    [3,4],
    [5,3],
    [6,3]
]
```

The first two edges are:

```text
[3, 1]
[2, 3]
```

The common endpoint is `3`.

Output:

```text
3
```

Degree verification:

| Node | Degree |
|---|---:|
| 1 | 1 |
| 2 | 1 |
| 3 | 5 |
| 4 | 1 |
| 5 | 1 |
| 6 | 1 |

Since `n - 1 = 5`, node `3` is the center.

---

# Correctness Proof

We prove that Approach 1 always returns the center of a valid star graph.

## Given

A valid star graph has:

- One center vertex `C`.
- `n - 1` leaf vertices.
- Exactly one edge between `C` and each leaf.
- No edge between two leaves.

## Property

Every edge contains the center vertex `C`.

Let the first two edges be:

```text
E1 = [a, b]

E2 = [c, d]
```

Because both are edges of the same star graph, both contain `C`.

The two edges are distinct because they connect the center to different leaves.

Therefore, they have exactly one common endpoint, which must be `C`.

## Algorithm Cases

**Case 1:** `a == c` or `a == d`.

Then `a` is the common endpoint of both edges.

Therefore:

```text
return a
```

is correct.

**Case 2:** Neither `a == c` nor `a == d`.

Since the two edges must share exactly one endpoint, `b` must be that common endpoint.

Therefore:

```text
return b
```

is correct.

Both cases return the center vertex.

Hence, the algorithm is correct.

---

# Complexity Analysis

Let `n` be the number of nodes.

The graph contains exactly `n - 1` edges.

## Approach 1 — Common Endpoint

| Operation | Complexity |
|---|---|
| Access first edge | `O(1)` |
| Access second edge | `O(1)` |
| Compare endpoints | `O(1)` |
| Return center | `O(1)` |

Total:

```text
Time Complexity: O(1)

Auxiliary Space: O(1)
```

## Approach 2 — Degree Counting

| Operation | Complexity |
|---|---|
| Initialize degree array | `O(n)` |
| Process all edges | `O(n)` |
| Find center | `O(n)` |

Total:

```text
Time Complexity: O(n)

Auxiliary Space: O(n)
```

## Approach 3 — Frequency Counting

| Operation | Complexity |
|---|---|
| Initialize frequency array | `O(n)` |
| Count endpoint appearances | `O(n)` |
| Find center | `O(n)` |

Total:

```text
Time Complexity: O(n)

Auxiliary Space: O(n)
```

## Final Complexity Table

| Approach | Time Complexity | Auxiliary Space |
|---|---:|---:|
| Common Endpoint | `O(1)` | `O(1)` |
| Degree Counting | `O(n)` | `O(n)` |
| Frequency Counting | `O(n)` | `O(n)` |

The first approach is optimal because it uses a constant number of operations and variables.

---

# Edge Cases

## 1. Minimum Number of Nodes

```text
n = 3

edges = [[1,2], [2,3]]
```

The common endpoint is `2`.

Output:

```text
2
```

This is the smallest valid star graph.

## 2. Center Is the First Endpoint

```text
edges = [[4,1], [4,2], [4,3]]
```

The center is `4`.

Output:

```text
4
```

## 3. Center Is the Second Endpoint

```text
edges = [[1,4], [2,4], [3,4]]
```

The center is `4`.

Output:

```text
4
```

## 4. Center Appears in Different Positions

```text
edges = [[2,5], [1,2], [2,3], [4,2]]
```

The center is `2`.

The endpoint order does not matter because the graph is undirected.

## 5. Large Star Graph

Even when `n` is as large as `100000`, Approach 1 still examines only two edges.

Its time complexity remains `O(1)`.

---

# Common Mistakes

## Mistake 1 — Checking Only the First Endpoint

Incorrect idea:

```java
return edges[0][0];
```

Why it is wrong:

The center can appear at either position in an edge.

For example:

```text
edges = [[1,2], [2,3]]
```

The center is `2`, not `1`.

## Mistake 2 — Assuming the Center Is Always the Smaller Node

Incorrect idea:

```java
return Math.min(edges[0][0], edges[0][1]);
```

Why it is wrong:

Node labels do not indicate whether a node is the center.

The center may have a larger or smaller label than a leaf.

## Mistake 3 — Sorting the Edges

Sorting is unnecessary.

We do not need a particular order because any two different edges already reveal the center.

## Mistake 4 — Building an Adjacency List

An adjacency list is useful for general graph traversal, but it is unnecessary here.

The first two edges provide enough information.

## Mistake 5 — Using DFS or BFS

DFS and BFS are designed to traverse graphs.

This problem only requires identifying the common endpoint of two edges.

Using traversal adds unnecessary work.

## Mistake 6 — Forgetting That the Graph Is Undirected

An undirected edge `[u, v]` connects both `u` and `v`.

The center can appear in either endpoint position.

Always compare both endpoints.

## Mistake 7 — Using Zero-Based Node Labels

The node labels range from `1` to `n`.

For array-based approaches, allocate `n + 1` elements to make direct indexing safe.

---

# Why the First Two Edges Are Enough

This is the most important reasoning behind the optimal solution.

Consider a star graph:

```text
          A
          |
          C
        / | \
       B  D  E
```

Every edge is incident to `C`.

Choose any two different edges:

```text
[C, A]

[C, B]
```

Their intersection is:

```text
{C}
```

The center is therefore the only common endpoint.

It does not matter:

- Which two edges are selected.
- Whether the center is the first endpoint.
- Whether the center is the second endpoint.
- How many nodes exist.
- How the edges are ordered.

As long as the graph is a valid star graph with at least three nodes, the first two edges are sufficient.

This is an example of using a problem's structural guarantee to avoid processing the complete input.

---

# Graph Theory Concepts

## 1. Undirected Graph

An undirected graph is a graph in which edges do not have a direction.

An edge:

```text
[u, v]
```

means that `u` and `v` are connected in both directions.

## 2. Vertex

A vertex is an individual node in a graph.

In this problem, vertices are labelled from `1` to `n`.

## 3. Edge

An edge represents a connection between two vertices.

The graph has `n - 1` edges.

## 4. Degree

The degree of a vertex is the number of edges incident to it.

For this star graph:

```text
degree(center) = n - 1

degree(leaf) = 1
```

## 5. Leaf Vertex

A leaf is a vertex connected to only one other vertex.

Every non-center node in a star graph is a leaf.

## 6. Star Graph

A star graph is a tree with one central vertex and all remaining vertices connected directly to it.

It has:

```text
Vertices = n

Edges = n - 1
```

The center has degree `n - 1`.

---

# Interview Explanation

If an interviewer asks how to solve this problem, explain it as follows:

"We are given a valid undirected star graph. In a star graph, every edge connects the center node to one leaf node. Therefore, every edge contains the center.

Since the constraints guarantee at least three nodes, there are at least two edges. Any two different edges share exactly one endpoint, and that endpoint must be the center.

So I compare the first endpoint of the first edge with both endpoints of the second edge. If either matches, I return it. Otherwise, the second endpoint of the first edge is the center.

This solution takes constant time and constant auxiliary space because it only examines the first two edges."

## Follow-up: Why Not Use Degree Counting?

Degree counting is a valid alternative. It processes all edges and identifies the vertex with degree `n - 1`.

However, it takes `O(n)` time and `O(n)` additional space.

The first-two-edges approach uses the star graph guarantee directly and is therefore more efficient.

## Follow-up: Would This Work for Any Undirected Graph?

No.

In a general graph, two arbitrary edges may not share a vertex, or their shared endpoint may not be a universal center.

The solution relies on the guarantee that the input is a star graph.

---

# Frequently Asked Questions

## Q1. What is the center of a star graph?

It is the unique vertex directly connected to every other vertex.

## Q2. Why does the center appear in every edge?

Because every edge in a star graph connects the center to one leaf.

## Q3. Why are two edges sufficient?

Any two distinct edges share exactly one endpoint, which is the center.

## Q4. Why is the time complexity O(1)?

The algorithm reads only the first two edges and performs a fixed number of comparisons.

## Q5. Why is the auxiliary space O(1)?

Only four integer values are stored. No additional array, set, map, or graph is constructed.

## Q6. Can we solve it using a degree array?

Yes. Count the number of edges incident to every vertex. The center has degree `n - 1`.

## Q7. Is sorting necessary?

No. The center can be identified without sorting.

## Q8. Can DFS or BFS solve this problem?

Yes, but both are unnecessary because the graph's structure provides a direct answer.

## Q9. Does endpoint order matter?

No. The graph is undirected, so the center may appear in either position.

## Q10. What is the optimal approach?

The common-endpoint approach using the first two edges.

---

# Key Takeaways

1. A star graph contains one center and `n - 1` leaves.
2. Every edge contains the center.
3. Any two distinct edges share exactly one endpoint.
4. The common endpoint of the first two edges is the center.
5. The center has degree `n - 1`.
6. Degree counting is a valid alternative.
7. DFS, BFS, sorting, and adjacency-list construction are unnecessary.
8. The optimal solution runs in `O(1)` time and uses `O(1)` auxiliary space.

## Final Recommendation

Use **Approach 1 — Common Vertex of the First Two Edges**.

```java
class Solution {
    public int findCenter(int[][] edges) {

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }
}
```

```cpp
class Solution {
public:
    int findCenter(vector<vector<int>>& edges) {

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }
};
```

```python
class Solution:
    def findCenter(self, edges: List[List[int]]) -> int:

        a, b = edges[0]
        c, d = edges[1]

        if a == c or a == d:
            return a

        return b
```

---

<p align="center">
  <b>Problem 1791 — Find Center of Star Graph</b><br/>
  <i>Recognize the graph structure, compare two edges, and identify the center in constant time.</i>
</p>
