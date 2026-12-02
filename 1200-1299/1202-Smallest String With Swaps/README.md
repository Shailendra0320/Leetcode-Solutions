# 1202. Smallest String With Swaps — Union-Find, Connected Components & Lexicographical Sorting

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange)
![Topic](https://img.shields.io/badge/Topic-Union--Find-blue)
![Topic](https://img.shields.io/badge/Topic-Graph-green)
![Topic](https://img.shields.io/badge/Topic-String-purple)

---

## Table of Contents

- [1. Problem Statement](#1-problem-statement)
- [2. Examples](#2-examples)
- [3. Constraints](#3-constraints)
- [4. Problem Understanding](#4-problem-understanding)
- [5. Important Observations](#5-important-observations)
- [6. Graph Interpretation](#6-graph-interpretation)
- [7. Core Idea](#7-core-idea)
- [8. Approach 1 — Brute Force / Repeated Swapping](#8-approach-1--brute-force--repeated-swapping)
- [9. Approach 2 — DFS/BFS Connected Components + Sorting](#9-approach-2--dfsbfs-connected-components--sorting)
- [10. Approach 3 — Union-Find + Sorting (Optimal)](#10-approach-3--union-find--sorting-optimal)
- [11. Union-Find Data Structure](#11-union-find-data-structure)
- [12. Detailed Algorithm](#12-detailed-algorithm)
- [13. Dry Run — Example 1](#13-dry-run--example-1)
- [14. Dry Run — Example 2](#14-dry-run--example-2)
- [15. Flowcharts](#15-flowcharts)
- [16. Pseudocode](#16-pseudocode)
- [17. Java Solutions](#17-java-solutions)
- [18. C++ Solutions](#18-c-solutions)
- [19. Python Solutions](#19-python-solutions)
- [20. Correctness Proof](#20-correctness-proof)
- [21. Complexity Analysis](#21-complexity-analysis)
- [22. Approach Comparison](#22-approach-comparison)
- [23. Edge Cases](#23-edge-cases)
- [24. Common Mistakes](#24-common-mistakes)
- [25. Interview Explanation](#25-interview-explanation)
- [26. Follow-up Questions](#26-follow-up-questions)
- [27. Key Takeaways](#27-key-takeaways)
- [28. Related Concepts](#28-related-concepts)
- [29. Repository Structure](#29-repository-structure)
- [30. VS Code Setup](#30-vs-code-setup)
- [31. GitHub Upload Commands](#31-github-upload-commands)
- [32. Final Summary](#32-final-summary)

---

## 1. Problem Statement

You are given a string `s` and an array `pairs` of index pairs.

Each pair `pairs[i] = [a, b]` indicates that the characters at indices `a` and `b` (0-indexed) can be swapped. You may perform any allowed swap any number of times and in any order.

Return the **lexicographically smallest string** that can be obtained from `s` using these swaps.

### What does one pair mean?

If a pair is `[a, b]`, the characters currently present at positions `a` and `b` can be exchanged.

For example, if:

```text
s = "dcab"
pairs = [[0, 3]]
```

The characters at indices `0` and `3` can be swapped:

```text
Before: d c a b
         ^     ^
After:  b c a d

Result: "bcad"
```

### What does lexicographically smallest mean?

Lexicographical order is dictionary order.

When comparing two strings:
1. Compare their characters from left to right.
2. At the first position where they differ, the string with the smaller character is lexicographically smaller.
3. If one string is a prefix of the other, the shorter string is smaller.

Examples:

```text
"abcd" < "abdc"
"bacd" < "bcad"
"abc"  < "abd"
```

The goal is to make the earliest possible character as small as possible, then the next character, and so on.

---

## 2. Examples

### Example 1

**Input:**

```text
s = "dcab"
pairs = [[0, 3], [1, 2]]
```

**Output:**

```text
"bacd"
```

**Explanation:**

The allowed pairs connect indices `0` with `3`, and indices `1` with `2`.

The connected groups are:

```text
Group 1: indices [0, 3]
Group 2: indices [1, 2]
```

Characters in each group:

```text
Group 1:
Indices:    0  3
Characters: d  b
Sorted:     b  d

Group 2:
Indices:    1  2
Characters: c  a
Sorted:     a  c
```

Place the sorted characters at the corresponding indices in ascending index order:

```text
Index:       0  1  2  3
Character:   b  a  c  d

Result: "bacd"
```

One valid sequence of swaps is:

```text
Initial: "dcab"

Swap indices 0 and 3:
"bcad"

Swap indices 1 and 2:
"bacd"
```

---

### Example 2

**Input:**

```text
s = "dcab"
pairs = [[0, 3], [1, 2], [0, 2]]
```

**Output:**

```text
"abcd"
```

**Explanation:**

The pairs connect all four indices:

```text
0 -- 3
|
2 -- 1
```

All indices belong to one connected component:

```text
Indices:    [0, 1, 2, 3]
Characters: [d, c, a, b]
Sorted:     [a, b, c, d]
```

Therefore, the entire string can be rearranged into:

```text
"abcd"
```

One valid sequence:

```text
Initial: "dcab"

Swap indices 0 and 3:
"bcad"

Swap indices 0 and 2:
"acbd"

Swap indices 1 and 2:
"abcd"
```

---

### Example 3

**Input:**

```text
s = "cba"
pairs = [[0, 1], [1, 2]]
```

**Output:**

```text
"abc"
```

**Explanation:**

The connections are:

```text
0 -- 1 -- 2
```

All three indices are connected, so their characters can be freely rearranged.

```text
Original characters: c b a
Sorted characters:   a b c

Answer: "abc"
```

---

### Additional Example 4 — No Swaps

**Input:**

```text
s = "zxy"
pairs = []
```

**Output:**

```text
"zxy"
```

No index can exchange its character with another index. The original string remains unchanged.

---

### Additional Example 5 — Independent Components

**Input:**

```text
s = "dcabef"
pairs = [[0, 3], [1, 2]]
```

**Output:**

```text
"bacdef"
```

The components are:

```text
Component 1: indices [0, 3], characters [d, b]
Component 2: indices [1, 2], characters [c, a]
Component 3: indices [4],    characters [e]
Component 4: indices [5],    characters [f]
```

Only characters inside the same component can move.

---

## 3. Constraints

```text
1 <= s.length <= 10^5
0 <= pairs.length <= 10^5
0 <= pairs[i][0], pairs[i][1] < s.length
s contains only lowercase English letters.
```

### Constraint analysis

| Constraint | What it tells us |
|---|---|
| `s.length <= 10^5` | The solution must be efficient for a large string. |
| `pairs.length <= 10^5` | Processing each pair once is practical. |
| Valid indices | No additional bounds checking is required. |
| Lowercase English letters | Character sorting is straightforward. |
| Swaps can be repeated | Transitive connectivity matters, not only direct pairs. |

A solution that repeatedly tries possible swap sequences or permutations is not suitable.

The target is an efficient graph or Disjoint Set Union solution.

---

## 4. Problem Understanding

At first glance, the problem appears to ask us to perform swaps.

However, directly simulating swaps is not the important part.

The important question is:

**Which positions are allowed to exchange characters, either directly or through a sequence of allowed swaps?**

Consider:

```text
pairs = [[0, 1], [1, 2]]
```

There is no direct pair `[0, 2]`.

But we can perform:

```text
Swap(0, 1)
Swap(1, 2)
Swap(0, 1)
```

This allows the characters at positions `0` and `2` to exchange their positions.

Therefore, connectivity is transitive.

If index `a` is connected to index `b`, and index `b` is connected to index `c`, then all three indices belong to the same group.

Every character in that group can eventually be moved to every position in that group.

The problem can therefore be transformed into:

1. Find all groups of mutually reachable indices.
2. Collect the characters belonging to each group.
3. Sort the indices and characters within each group.
4. Put the smallest available character at the smallest index.
5. Repeat for every group.

This is a connected-components problem.

---

## 5. Important Observations

### Observation 1 — Every index is a graph node

Each position of the string is a vertex.

For a string of length `n`, the graph has:

```text
Vertices = 0, 1, 2, ..., n - 1
```

### Observation 2 — Every allowed pair is an undirected edge

For every pair `[a, b]`, add an undirected connection:

```text
a <----> b
```

The swap can be performed in either direction, so the graph is undirected.

### Observation 3 — Connectivity is transitive

If:

```text
0 -- 1
1 -- 2
2 -- 3
```

then all four indices belong to one connected component.

It is not necessary to have an explicit pair between every two indices.

### Observation 4 — Components are independent

Characters cannot move from one connected component to another.

If indices `0` and `3` are in one component, while indices `1` and `2` are in another, characters from the first component cannot be placed at indices in the second component.

### Observation 5 — Sort characters inside each component

Suppose a component contains:

```text
Indices:    [1, 4, 6]
Characters: [z, a, m]
```

To minimize the string, assign the smallest character to the smallest index:

```text
Sorted indices:    [1, 4, 6]
Sorted characters: [a, m, z]
```

The assignments become:

```text
index 1 -> a
index 4 -> m
index 6 -> z
```

### Observation 6 — Process indices in ascending order

Once the characters of a component are sorted, they must be assigned to that component's indices in ascending order.

This guarantees the earliest possible position gets the smallest possible character.

### Observation 7 — Isolated indices are valid components

An index that does not appear in any pair is still a component containing itself.

Its character cannot change.

### Observation 8 — The actual swap sequence is unnecessary

We do not need to construct every intermediate string.

We only need to determine the final character arrangement.

### Observation 9 — Duplicate pairs do not affect the result

A repeated pair simply tries to connect two indices that are already connected.

Union-Find safely handles this.

### Observation 10 — Self-pairs do not change anything

A pair such as `[2, 2]` connects an index to itself. It does not change the connected components.

---

## 6. Graph Interpretation

Represent the string as an undirected graph.

- Each string index is a vertex.
- Each allowed swap pair is an edge.
- Every connected component is an independently rearrangeable group.

### Example graph

```text
s = "dcab"
pairs = [[0, 3], [1, 2], [0, 2]]
```

Graph:

```text
       0
      / \
     3   2
          \
           1
```

All vertices are connected.

Therefore, all characters can be rearranged among all four positions.

### Disconnected graph

```text
s = "dcabef"
pairs = [[0, 3], [1, 2]]
```

Graph:

```text
Component 1:       Component 2:

    0                  1
    |                  |
    3                  2

Component 3:       Component 4:

    4                  5
```

The components are:

```text
{0, 3}
{1, 2}
{4}
{5}
```

Each component must be optimized independently.

### Why graph connectivity is sufficient

A path between two vertices means there is a sequence of allowed swaps connecting their positions.

By composing swaps along paths, characters can be rearranged within a connected component.

No path exists between different components, so no character can cross component boundaries.

---

## 7. Core Idea

The key insight is:

**All indices in the same connected component can exchange characters freely. Therefore, sort the characters of each component and assign them to that component's indices in increasing order.**

We can identify connected components using either:

1. DFS/BFS on an adjacency list.
2. Disjoint Set Union (Union-Find).

After identifying components, both methods use the same sorting and assignment principle.

### Recommended approach

Use:

**Union-Find + Component Character Sorting**

Union-Find efficiently merges indices connected by allowed pairs.

Then we group characters by their final root, sort each group's characters, and assign them back while traversing the string from left to right.

---

## 8. Approach 1 — Brute Force / Repeated Swapping

### Intuition

A straightforward idea is to repeatedly inspect the allowed pairs and swap characters whenever doing so makes the string smaller.

For a pair `[a, b]`:

- If `s[a] > s[b]`, swapping them makes the character at the earlier index smaller when `a < b`.
- Repeat the process until no pair appears to improve the string.

### Why this is not sufficient

A single pass is not enough because a beneficial character may need to travel through multiple connected edges.

Repeatedly scanning pairs until no swap occurs can also be expensive.

More importantly, a greedy decision based only on individual edges does not provide a clean, efficient way to optimize an entire connected component.

### Illustrative limitation

```text
s = "cba"
pairs = [[0, 1], [1, 2]]
```

The desired result is:

```text
"abc"
```

A sequence of swaps can produce it, but a repeated-swap strategy may need several passes and can perform many redundant operations.

### Complexity

Let:
- `n` = length of the string.
- `m` = number of allowed pairs.
- `k` = number of repeated passes.

A repeated scan can take approximately:

```text
Time: O(k * m)
```

The number of passes and swaps is not bounded tightly enough for a robust solution.

### Verdict

This is useful only as an initial intuition. We should use connected components instead of simulating individual swaps.

---

## 9. Approach 2 — DFS/BFS Connected Components + Sorting

### Intuition

Since the pairs form an undirected graph, we can find connected components using DFS or BFS.

For every unvisited index:

1. Start a traversal.
2. Visit every index reachable from it.
3. Store all indices in that component.
4. Collect their characters.
5. Sort the indices in ascending order.
6. Sort the characters in ascending order.
7. Assign the sorted characters to the sorted indices.

### Step 1 — Build the adjacency list

For every pair `[a, b]`:

```text
graph[a].add(b)
graph[b].add(a)
```

Both directions are necessary because the graph is undirected.

### Step 2 — Find connected components

Run DFS/BFS from each unvisited vertex.

Every traversal discovers exactly one connected component.

### Step 3 — Collect indices

Suppose DFS discovers:

```text
component = [0, 3, 5]
```

These positions can exchange characters.

### Step 4 — Collect and sort characters

If the corresponding characters are:

```text
[d, b, a]
```

Sort them:

```text
[a, b, d]
```

### Step 5 — Sort indices

Sort the component indices:

```text
[0, 3, 5]
```

### Step 6 — Assign characters

```text
Index 0 -> a
Index 3 -> b
Index 5 -> d
```

### Why this works

DFS/BFS finds all and only the indices connected through allowed swaps.

Sorting the component's characters and placing them at ascending indices gives the smallest possible arrangement for that component.

### Complexity

Let `n` be the string length and `m` the number of pairs.

- Building the graph: `O(n + m)` space and time.
- DFS/BFS traversal: `O(n + m)`.
- Sorting component characters: at most `O(n log n)` total.
- Sorting component indices: at most `O(n log n)` total.

Overall:

```text
T.C: O(n + m + n log n)
S.C: O(n + m)
```

The graph representation requires additional adjacency-list memory.

### DFS/BFS approach comparison

| Method | Advantage | Disadvantage |
|---|---|---|
| DFS | Simple recursive component traversal | Recursive stack may become deep |
| BFS | Avoids recursive call-stack depth | Requires a queue |
| Union-Find | Compact component representation | Requires a parent structure |

For `n = 10^5`, iterative DFS or BFS is safer than recursive DFS in languages with limited recursion depth.

---

## 10. Approach 3 — Union-Find + Sorting (Optimal)

### Intuition

Instead of explicitly building the graph, use a Disjoint Set Union (DSU) data structure.

DSU maintains groups of connected indices.

Initially, every index belongs to its own component.

For every pair `[a, b]`, merge the components containing `a` and `b`.

After processing all pairs, indices with the same DSU root belong to the same connected component.

Then:

1. Group characters by root.
2. Sort each group's characters.
3. Traverse the original string from left to right.
4. For each index, take the smallest unused character from its component.
5. Construct the answer.

### Step 1 — Initialize DSU

For a string of length `n`:

```text
parent[i] = i
```

Initially:

```text
Index:   0  1  2  3
Parent:  0  1  2  3
```

Every index is its own component.

### Step 2 — Union the pairs

For every pair `[a, b]`, call:

```text
union(a, b)
```

This merges their connected components.

### Step 3 — Find the representative

The root or representative identifies the component.

For any index `i`:

```text
root = find(i)
```

All indices having the same root belong to the same component.

### Step 4 — Group characters by root

Traverse the string:

```text
for each index i:
    root = find(i)
    add s[i] to characters[root]
```

For example:

```text
s = "dcab"
```

Suppose the components are:

```text
Root 0: indices [0, 3]
Root 1: indices [1, 2]
```

Character groups:

```text
Root 0: [d, b]
Root 1: [c, a]
```

### Step 5 — Sort every character group

Sort each group in descending order if we plan to remove the smallest character from the end.

```text
Root 0: [d, b] -> [d, b]
Root 1: [c, a] -> [c, a]
```

Both are already in descending order.

### Step 6 — Reconstruct the answer

Traverse indices from `0` to `n - 1`.

For each index:
1. Find its component root.
2. Take the smallest remaining character from that component.
3. Append it to the result.

Because each character list is sorted in descending order, its last element is the smallest.

For the example:

```text
Index 0 -> root 0 -> take b
Index 1 -> root 1 -> take a
Index 2 -> root 1 -> take c
Index 3 -> root 0 -> take d
```

Final result:

```text
"bacd"
```

### Why sort in descending order?

If we sort in ascending order and repeatedly remove the first element from an array-backed list, removing the first element may require shifting the remaining elements.

That can lead to extra time.

Instead, sort in descending order and remove from the end:

```text
[d, b]
   ^
 take b
```

Removing the last element is efficient in common stack/list implementations.

### Alternative implementation detail

Another valid implementation is:

- Store component indices.
- Sort the indices.
- Sort their characters.
- Assign them position by position.

The solution below uses component character buckets and a reverse-sorted list, which makes reconstruction straightforward.

### Complexity

Let:
- `n` = length of `s`.
- `m` = number of pairs.
- `α(n)` = inverse Ackermann function.

DSU operations take nearly constant amortized time.

```text
Union operations: O(m * α(n))
Find operations:  O(n * α(n))
Sorting:          O(n log n)
```

Overall:

```text
T.C: O((n + m) * α(n) + n log n)
S.C: O(n)
```

This is efficient for the given constraints.

---

## 11. Union-Find Data Structure

Union-Find, also called Disjoint Set Union (DSU), maintains a collection of non-overlapping sets.

It supports two important operations:

### 11.1 Find

`find(x)` returns the representative of the set containing `x`.

If:

```text
parent[2] = 1
parent[1] = 0
parent[0] = 0
```

Then:

```text
find(2) = 0
```

### 11.2 Union

`union(a, b)` merges the sets containing `a` and `b`.

If:

```text
Component A = {0, 1}
Component B = {2, 3}
```

After:

```text
union(1, 2)
```

The components merge:

```text
Component = {0, 1, 2, 3}
```

### 11.3 Path Compression

During `find(x)`, make every visited node point directly to the root.

Before:

```text
      0
      |
      1
      |
      2
      |
      3
```

After finding node `3`:

```text
      0
    / | \
   1  2  3
```

This reduces the depth of the tree and speeds up future operations.

### 11.4 Union by Size

Attach the smaller component's root below the larger component's root.

This keeps the DSU trees shallow.

Example:

```text
Component A size = 2
Component B size = 4
```

Attach the root of A under the root of B.

### 11.5 Why both optimizations?

Using:
- Path compression
- Union by size

gives amortized time complexity:

```text
O(α(n))
```

The inverse Ackermann function grows so slowly that it is effectively constant for practical input sizes.

---

## 12. Detailed Algorithm

### Complete algorithm

**Input:** String `s`, array `pairs`.

**Output:** Lexicographically smallest reachable string.

1. Let `n = s.length`.
2. Create a DSU with `n` elements.
3. Initialize each index as its own parent.
4. For each pair `[a, b]`, union `a` and `b`.
5. Create a collection of character groups indexed by DSU root.
6. For every index `i`:
   - Find `root = find(i)`.
   - Add `s[i]` to the character group of `root`.
7. Sort every character group in descending order.
8. Create an empty answer builder.
9. For every index `i` from left to right:
   - Find its root.
   - Remove the last character from that root's group.
   - Append that character to the answer.
10. Return the answer.

### Why the reconstruction loop is important

The final traversal must follow the original index order:

```text
0, 1, 2, ..., n - 1
```

This ensures that the smallest available character is assigned to the earliest position in its component.

### Invariant

Before processing index `i`, each component's character bucket contains exactly the characters that have not yet been assigned to earlier indices of that component.

Therefore, taking the smallest remaining character is always safe.

---

## 13. Dry Run — Example 1

### Input

```text
s = "dcab"
pairs = [[0, 3], [1, 2]]
```

### Initial state

```text
String:  d  c  a  b
Index:   0  1  2  3
```

Initialize DSU:

```text
parent = [0, 1, 2, 3]
size   = [1, 1, 1, 1]
```

### Process pair [0, 3]

Call:

```text
union(0, 3)
```

The two components merge:

```text
{0, 3}
```

Possible parent representation:

```text
parent = [0, 1, 2, 0]
```

### Process pair [1, 2]

Call:

```text
union(1, 2)
```

The components merge:

```text
{1, 2}
```

Possible parent representation:

```text
parent = [0, 1, 1, 0]
```

The exact root selected can vary depending on union-by-size and tie-breaking. The groups remain the same.

### Component identification

```text
Component A: {0, 3}
Component B: {1, 2}
```

### Character grouping

Traverse the original string:

| Index | Character | Component |
|---:|:---:|:---:|
| 0 | d | A |
| 1 | c | B |
| 2 | a | B |
| 3 | b | A |

Buckets:

```text
A = [d, b]
B = [c, a]
```

### Sort buckets in descending order

```text
A = [d, b]
B = [c, a]
```

### Reconstruct the string

| Current index | Root group | Remaining bucket | Picked character |
|---:|:---:|---|:---:|
| 0 | A | [d, b] | b |
| 1 | B | [c, a] | a |
| 2 | B | [c] | c |
| 3 | A | [d] | d |

Result:

```text
b a c d
```

**Final Answer: `"bacd"`**

---

## 14. Dry Run — Example 2

### Input

```text
s = "dcab"
pairs = [[0, 3], [1, 2], [0, 2]]
```

### Process the pairs

First:

```text
union(0, 3)
```

Creates:

```text
{0, 3}
```

Second:

```text
union(1, 2)
```

Creates:

```text
{1, 2}
```

Third:

```text
union(0, 2)
```

Merges the two components:

```text
{0, 1, 2, 3}
```

### Group all characters

```text
Characters = [d, c, a, b]
```

### Sort descending

```text
[d, c, b, a]
```

### Reconstruct

Traverse indices from left to right and take the smallest remaining character:

| Index | Picked character |
|---:|:---:|
| 0 | a |
| 1 | b |
| 2 | c |
| 3 | d |

Final answer:

```text
"abcd"
```

**Final Answer: `"abcd"`**

---

## 15. Flowcharts

### 15.1 DFS/BFS + Sorting

```mermaid
flowchart TD
    A([Start]) --> B[Read string s and pairs]
    B --> C[Build undirected adjacency list]
    C --> D[Mark all indices unvisited]
    D --> E{Any unvisited index?}
    E -- Yes --> F[Run DFS or BFS]
    F --> G[Collect one connected component]
    G --> H[Collect its characters]
    H --> I[Sort component indices and characters]
    I --> J[Assign sorted characters to sorted indices]
    J --> E
    E -- No --> K[Return resulting string]
    K --> L([End])
```

### 15.2 Union-Find + Sorting

```mermaid
flowchart TD
    A([Start]) --> B[Read s and pairs]
    B --> C[Initialize DSU for all indices]
    C --> D[Process each pair]
    D --> E[Union the two indices]
    E --> F{More pairs?}
    F -- Yes --> D
    F -- No --> G[Create character buckets by root]
    G --> H[Find root for each index]
    H --> I[Add character to its root bucket]
    I --> J[Sort each bucket in descending order]
    J --> K[Traverse indices from left to right]
    K --> M[Find current index root]
    M --> N[Take smallest character from bucket]
    N --> O[Append character to answer]
    O --> P{More indices?}
    P -- Yes --> K
    P -- No --> Q[Return answer]
    Q --> R([End])
```

### 15.3 DSU Find Operation

```mermaid
flowchart TD
    A([find(x)]) --> B{parent[x] == x?}
    B -- Yes --> C[Return x]
    B -- No --> D[Recursively find parent root]
    D --> E[Compress path: parent[x] = root]
    E --> F[Return root]
```

### 15.4 DSU Union Operation

```mermaid
flowchart TD
    A([union(a, b)]) --> B[Find rootA]
    B --> C[Find rootB]
    C --> D{rootA == rootB?}
    D -- Yes --> E[Already connected]
    D -- No --> F[Compare component sizes]
    F --> G[Attach smaller root under larger root]
    G --> H[Update component size]
    E --> I([Return])
    H --> I
```

---

## 16. Pseudocode

### Approach 1 — DFS/BFS

```text
function smallestStringWithSwaps(s, pairs):
    n = length(s)
    graph = adjacency list of size n

    for each (a, b) in pairs:
        graph[a].add(b)
        graph[b].add(a)

    visited = array of false
    answer = character array of s

    for i from 0 to n - 1:
        if visited[i]:
            continue

        indices = empty list
        stack = [i]
        visited[i] = true

        while stack is not empty:
            node = stack.pop()

            indices.add(node)

            for neighbor in graph[node]:
                if not visited[neighbor]:
                    visited[neighbor] = true
                    stack.push(neighbor)

        sort(indices)

        chars = characters at indices
        sort(chars)

        for j from 0 to length(indices) - 1:
            answer[indices[j]] = chars[j]

    return answer as string
```

### Approach 2 — Union-Find

```text
function smallestStringWithSwaps(s, pairs):
    n = length(s)
    initialize DSU with n elements

    for each (a, b) in pairs:
        union(a, b)

    groups = map from root to character list

    for i from 0 to n - 1:
        root = find(i)
        groups[root].add(s[i])

    for each group in groups:
        sort group in descending order

    answer = empty string

    for i from 0 to n - 1:
        root = find(i)
        answer.append(groups[root].removeLast())

    return answer
```

---

## 17. Java Solutions

### Approach 1 — DFS + Connected Components + Sorting

**T.C:** `O(n + m + n log n)`  
**S.C:** `O(n + m)`

```java
import java.util.*;

class Solution {
    private void dfs(
        int node,
        List<List<Integer>> graph,
        boolean[] visited,
        List<Integer> component
    ) {
        visited[node] = true;
        component.add(node);

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, component);
            }
        }
    }

    public String smallestStringWithSwaps(
        String s,
        List<List<Integer>> pairs
    ) {
        int n = s.length();

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        boolean[] visited = new boolean[n];
        char[] answer = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }

            List<Integer> indices = new ArrayList<>();

            dfs(i, graph, visited, indices);

            Collections.sort(indices);

            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            Collections.sort(chars);

            for (int j = 0; j < indices.size(); j++) {
                answer[indices.get(j)] = chars.get(j);
            }
        }

        return new String(answer);
    }
}
```

**Note:** This recursive DFS version is easy to understand. For a very deep graph with up to `10^5` vertices, recursion depth can be unsafe in Java. Prefer iterative DFS/BFS or the Union-Find solution for production-safe execution.

### Approach 2 — Union-Find + Sorting (Optimal)

**T.C:** `O((n + m) * α(n) + n log n)`  
**S.C:** `O(n)`

```java
import java.util.*;

class Solution {
    private int[] parent;
    private int[] size;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }

    public String smallestStringWithSwaps(
        String s,
        List<List<Integer>> pairs
    ) {
        int n = s.length();

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Character>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            groups
                .computeIfAbsent(root, key -> new ArrayList<>())
                .add(s.charAt(i));
        }

        for (List<Character> chars : groups.values()) {
            chars.sort(Collections.reverseOrder());
        }

        StringBuilder answer = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            List<Character> chars = groups.get(root);

            answer.append(chars.remove(chars.size() - 1));
        }

        return answer.toString();
    }
}
```

### Java implementation notes

- `parent` stores the representative relationship.
- `size` supports union by size.
- `find()` uses path compression.
- `union()` merges only different components.
- `HashMap` stores one character list per component root.
- Reverse sorting lets us remove the smallest character from the end.
- `StringBuilder` efficiently constructs the answer.

---

## 18. C++ Solutions

### Approach 1 — DFS + Connected Components + Sorting

**T.C:** `O(n + m + n log n)`  
**S.C:** `O(n + m)`

```cpp
class Solution {
private:
    void dfs(
        int node,
        vector<vector<int>>& graph,
        vector<bool>& visited,
        vector<int>& component
    ) {
        visited[node] = true;
        component.push_back(node);

        for (int neighbor : graph[node]) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, component);
            }
        }
    }

public:
    string smallestStringWithSwaps(
        string s,
        vector<vector<int>>& pairs
    ) {
        int n = s.size();

        vector<vector<int>> graph(n);

        for (auto& p : pairs) {
            int a = p[0];
            int b = p[1];

            graph[a].push_back(b);
            graph[b].push_back(a);
        }

        vector<bool> visited(n, false);
        string answer = s;

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }

            vector<int> indices;

            dfs(i, graph, visited, indices);

            sort(indices.begin(), indices.end());

            vector<char> chars;

            for (int index : indices) {
                chars.push_back(s[index]);
            }

            sort(chars.begin(), chars.end());

            for (int j = 0; j < indices.size(); j++) {
                answer[indices[j]] = chars[j];
            }
        }

        return answer;
    }
};
```

**Note:** Recursive DFS can reach a depth of `O(n)`. For a worst-case chain of `10^5` vertices, use iterative traversal or Union-Find to avoid stack-depth problems.

### Approach 2 — Union-Find + Sorting (Optimal)

**T.C:** `O((n + m) * α(n) + n log n)`  
**S.C:** `O(n)`

```cpp
class Solution {
private:
    vector<int> parent;
    vector<int> sz;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void unite(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (sz[rootA] < sz[rootB]) {
            swap(rootA, rootB);
        }

        parent[rootB] = rootA;
        sz[rootA] += sz[rootB];
    }

public:
    string smallestStringWithSwaps(
        string s,
        vector<vector<int>>& pairs
    ) {
        int n = s.size();

        parent.resize(n);
        sz.assign(n, 1);

        iota(parent.begin(), parent.end(), 0);

        for (auto& p : pairs) {
            unite(p[0], p[1]);
        }

        unordered_map<int, vector<char>> groups;

        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups[root].push_back(s[i]);
        }

        for (auto& entry : groups) {
            auto& chars = entry.second;
            sort(chars.rbegin(), chars.rend());
        }

        string answer;
        answer.reserve(n);

        for (int i = 0; i < n; i++) {
            int root = find(i);

            vector<char>& chars = groups[root];

            answer.push_back(chars.back());
            chars.pop_back();
        }

        return answer;
    }
};
```

### C++ implementation notes

- `iota()` initializes the parent array.
- `unordered_map<int, vector<char>>` stores characters by component root.
- `sort(chars.rbegin(), chars.rend())` sorts each group in descending order.
- `back()` reads the smallest remaining character.
- `pop_back()` removes it in constant time.
- `reserve(n)` avoids repeated string reallocations.

---

## 19. Python Solutions

### Approach 1 — DFS + Connected Components + Sorting

**T.C:** `O(n + m + n log n)`  
**S.C:** `O(n + m)`

```python
class Solution:
    def smallestStringWithSwaps(self, s, pairs):
        n = len(s)

        graph = [[] for _ in range(n)]

        for a, b in pairs:
            graph[a].append(b)
            graph[b].append(a)

        visited = [False] * n
        answer = list(s)

        for i in range(n):
            if visited[i]:
                continue

            component = []
            stack = [i]
            visited[i] = True

            while stack:
                node = stack.pop()
                component.append(node)

                for neighbor in graph[node]:
                    if not visited[neighbor]:
                        visited[neighbor] = True
                        stack.append(neighbor)

            component.sort()

            chars = sorted(s[index] for index in component)

            for index, char in zip(component, chars):
                answer[index] = char

        return "".join(answer)
```

**Why iterative DFS?**

Python's recursion limit can be lower than the maximum possible component size. An explicit stack avoids recursion-depth errors.

### Approach 2 — Union-Find + Sorting (Optimal)

**T.C:** `O((n + m) * α(n) + n log n)`  
**S.C:** `O(n)`

```python
from collections import defaultdict

class Solution:
    def smallestStringWithSwaps(self, s, pairs):
        n = len(s)

        parent = list(range(n))
        size = [1] * n

        def find(x):
            if parent[x] != x:
                parent[x] = find(parent[x])

            return parent[x]

        def union(a, b):
            rootA = find(a)
            rootB = find(b)

            if rootA == rootB:
                return

            if size[rootA] < size[rootB]:
                rootA, rootB = rootB, rootA

            parent[rootB] = rootA
            size[rootA] += size[rootB]

        # Merge all connected indices.
        for a, b in pairs:
            union(a, b)

        # Group characters by component root.
        groups = defaultdict(list)

        for i, char in enumerate(s):
            root = find(i)
            groups[root].append(char)

        # Sort in descending order so the smallest
        # character can be removed from the end.
        for chars in groups.values():
            chars.sort(reverse=True)

        # Reconstruct the lexicographically smallest string.
        answer = []

        for i in range(n):
            root = find(i)
            answer.append(groups[root].pop())

        return "".join(answer)
```

### Python implementation notes

- `defaultdict(list)` automatically creates a bucket for a new root.
- `find()` performs path compression.
- `union()` uses component size.
- `sort(reverse=True)` puts the smallest character at the end.
- `pop()` removes the last element in amortized constant time.
- `"".join(answer)` constructs the final string efficiently.

---

## 20. Correctness Proof

We prove that the Union-Find algorithm returns the lexicographically smallest string obtainable through the allowed swaps.

### Lemma 1 — DSU identifies exactly the connected components

Initially, every index is in its own set.

For every allowed pair `[a, b]`, the algorithm unions the sets containing `a` and `b`.

Therefore, after all pairs are processed, two indices belong to the same DSU set if and only if they are connected by a path of allowed swap pairs.

Thus, DSU represents exactly the graph's connected components.

### Lemma 2 — Characters can be rearranged arbitrarily inside one connected component

Every edge represents an allowed swap.

A connected component contains a path between every pair of its vertices.

By performing swaps along paths, characters can be moved between positions in that component.

Since swaps are reversible and can be repeated, any permutation of the characters within a connected component can be achieved.

Therefore, all characters in a component are freely rearrangeable among its indices.

### Lemma 3 — Characters cannot move between different connected components

If two indices are in different connected components, there is no path of allowed swaps between them.

Every allowed swap connects indices belonging to the same component.

Therefore, no sequence of allowed swaps can move a character from one component to another.

### Lemma 4 — Sorting a component's characters into ascending index order gives its smallest arrangement

Consider a component with sorted indices:

```text
i1 < i2 < ... < ik
```

and sorted characters:

```text
c1 <= c2 <= ... <= ck
```

The lexicographically smallest arrangement must put `c1` at `i1`.

If a larger character were placed at `i1` while a smaller character remained at another component position, swapping those two characters would make the string smaller at the earliest differing position.

After placing `c1` at `i1`, the same argument applies to `i2`, then `i3`, and so on.

Therefore, sorted characters assigned to sorted indices give the smallest arrangement for that component.

### Theorem — The algorithm returns the globally lexicographically smallest reachable string

By Lemma 1, DSU correctly identifies every component.

By Lemmas 2 and 3, each component can be rearranged independently, but characters cannot cross between components.

By Lemma 4, the algorithm chooses the smallest possible arrangement within every component.

The algorithm processes all string indices in ascending order and assigns the smallest remaining character from the corresponding component.

Thus, every component is optimally arranged, and no other valid arrangement can produce a smaller string.

Therefore, the returned string is the lexicographically smallest reachable string.

---

## 21. Complexity Analysis

Let:

- `n` = length of the string.
- `m` = number of pairs.
- `α(n)` = inverse Ackermann function.

### DFS/BFS approach

| Operation | Complexity |
|---|---:|
| Initialize graph | `O(n)` |
| Add all edges | `O(m)` |
| Find components | `O(n + m)` |
| Sort all component indices | At most `O(n log n)` |
| Sort all component characters | At most `O(n log n)` |
| Reconstruct answer | `O(n)` |

Overall:

```text
T.C: O(n + m + n log n)
S.C: O(n + m)
```

### Union-Find approach

| Operation | Complexity |
|---|---:|
| Initialize DSU | `O(n)` |
| Process all pairs | `O(m * α(n))` |
| Group all characters | `O(n * α(n))` |
| Sort all character groups | `O(n log n)` |
| Reconstruct answer | `O(n * α(n))` |

Overall:

```text
T.C: O((n + m) * α(n) + n log n)
S.C: O(n)
```

### Why is sorting `O(n log n)`?

Suppose the component sizes are:

```text
k1, k2, ..., kt
```

where:

```text
k1 + k2 + ... + kt = n
```

Sorting each component costs:

```text
O(k1 log k1 + k2 log k2 + ... + kt log kt)
```

This sum is bounded by:

```text
O(n log n)
```

### Is the Union-Find solution optimal?

The algorithm is efficient for the input constraints.

The sorting phase dominates the asymptotic time in the general comparison-sorting analysis.

Because the alphabet contains only 26 lowercase English letters, a frequency-counting variant can avoid comparison sorting:

- Count the frequency of each character in each component.
- For each index, take the smallest character with a positive frequency.

This can reduce the component ordering work to linear time with a fixed alphabet.

The standard sorting-based DSU solution is simpler and is the recommended implementation.

---

## 22. Approach Comparison

| Feature | Repeated Swapping | DFS/BFS + Sorting | DSU + Sorting |
|---|---|---|---|
| Finds transitive connections | Repeated passes required | Yes | Yes |
| Explicit graph required | No | Yes | No |
| Main data structure | Pair list | Adjacency list | Parent array |
| Component discovery | Indirect | Traversal | `find()` |
| Sorting required | Not structured | Yes | Yes |
| Time complexity | Can be very high | `O(n + m + n log n)` | `O((n + m)α(n) + n log n)` |
| Space complexity | Small auxiliary space | `O(n + m)` | `O(n)` |
| Recursion risk | No | Possible with recursive DFS | Possible with recursive `find`, but DSU depth is controlled by union by size |
| Recommended | No | Good alternative | Yes |

### Which approach should be used?

**Recommended: Union-Find + Sorting**

Reasons:

1. The input directly describes connectivity relationships.
2. DSU merges each allowed pair efficiently.
3. No adjacency list is needed.
4. The component character buckets are easy to build.
5. It handles large inputs comfortably.

---

## 23. Edge Cases

### Case 1 — Empty pairs

```text
s = "abc"
pairs = []
```

Every index remains isolated.

Output:

```text
"abc"
```

### Case 2 — One connected component

```text
s = "dcba"
pairs = [[0, 1], [1, 2], [2, 3]]
```

All indices are connected.

Output:

```text
"abcd"
```

### Case 3 — Multiple disconnected components

```text
s = "dcab"
pairs = [[0, 3], [1, 2]]
```

Output:

```text
"bacd"
```

### Case 4 — Already sorted string

```text
s = "abcd"
pairs = [[0, 3], [1, 2]]
```

Output:

```text
"abcd"
```

Sorting the component characters does not make the string worse.

### Case 5 — Repeated pairs

```text
s = "dcab"
pairs = [[0, 3], [0, 3], [1, 2]]
```

Duplicate unions do not change the final components.

Output:

```text
"bacd"
```

### Case 6 — Self-pair

```text
s = "cba"
pairs = [[1, 1], [0, 2]]
```

The self-pair has no effect.

Output:

```text
"abc"
```

### Case 7 — All characters identical

```text
s = "aaaa"
pairs = [[0, 1], [1, 2], [2, 3]]
```

Output:

```text
"aaaa"
```

### Case 8 — Single-character string

```text
s = "x"
pairs = []
```

Output:

```text
"x"
```

### Case 9 — One pair only

```text
s = "zabc"
pairs = [[0, 3]]
```

Only positions `0` and `3` can exchange characters.

Output:

```text
"cabz"
```

### Case 10 — Large connected chain

```text
s = "..."
pairs = [[0, 1], [1, 2], [2, 3], ...]
```

All indices belong to one component.

The DSU solution handles this without building a deep graph traversal stack.

---

## 24. Common Mistakes

### Mistake 1 — Considering only direct pairs

Incorrect idea:

Only swap characters when their indices appear together in one pair.

Why it fails:

Connections are transitive.

For:

```text
pairs = [[0, 1], [1, 2]]
```

Index `0` can exchange characters with index `2` through index `1`.

### Mistake 2 — Sorting the entire string

Incorrect:

```text
sort(s)
```

Why it fails:

Characters cannot cross between disconnected components.

Only sort characters within each connected component.

### Mistake 3 — Sorting characters without respecting indices

The smallest character in a component must go to the smallest index in that component.

Otherwise, the result may not be lexicographically minimal.

### Mistake 4 — Forgetting the reverse graph edge

When building an undirected adjacency list, add both:

```text
graph[a].add(b)
graph[b].add(a)
```

Adding only one direction can make DFS/BFS miss reachable vertices.

### Mistake 5 — Not using path compression

A basic DSU can become slower if trees become unnecessarily deep.

Use path compression.

### Mistake 6 — Not using union by size or rank

Union by size/rank helps keep the DSU trees shallow.

### Mistake 7 — Using the original index as the group key

The group key must be the DSU root:

```text
root = find(i)
```

Using `i` itself would put every character into a separate bucket.

### Mistake 8 — Removing the wrong character

If a group is sorted in descending order:

```text
[z, m, a]
```

The smallest character is at the end.

Use `pop()` or `back()`.

### Mistake 9 — Sorting descending but removing from the front

This can work logically, but front removal from array-backed lists may require shifting elements.

Remove from the end instead.

### Mistake 10 — Recursive DFS stack overflow

A chain of `10^5` vertices can produce a deep recursive call stack.

Use iterative DFS/BFS or DSU.

### Mistake 11 — Forgetting isolated indices

Every index belongs to a component, even if it appears in no pair.

Initialize DSU for all indices.

### Mistake 12 — Confusing component roots with component IDs

A root is a representative, not necessarily the smallest index.

The algorithm must use `find(i)` consistently instead of assuming a particular root value.

---

## 25. Interview Explanation

A concise way to explain the solution:

> I model each string index as a vertex and every allowed swap pair as an undirected edge. Since swaps can be repeated, indices in the same connected component can exchange their characters arbitrarily. Characters cannot move between different components.
>
> I use Disjoint Set Union to build these connected components. Initially, every index is its own set. For each allowed pair, I union the two indices.
>
> After processing all pairs, I group the characters by their DSU root. I sort each component's characters in descending order and then traverse the original string from left to right. For each index, I find its root and take the smallest remaining character from that component.
>
> This assigns the smallest available character to the earliest available position in each component, which gives the lexicographically smallest reachable string.
>
> The time complexity is `O((n + m) * α(n) + n log n)` and the auxiliary space complexity is `O(n)`.

### Important points to mention

- Graph connected components.
- Transitivity of allowed swaps.
- DSU with path compression.
- Union by size.
- Sorting within components.
- Left-to-right reconstruction.
- Characters cannot cross components.

### Interview follow-up: Why not simply sort the entire string?

Because only positions in the same connected component can exchange characters.

### Interview follow-up: Why is sorting sufficient?

Every permutation of characters within a connected component is achievable through a sequence of allowed swaps.

### Interview follow-up: Why use DSU?

It efficiently merges connected groups without storing an explicit adjacency list.

---

## 26. Follow-up Questions

### Q1. What happens if `pairs` is empty?

Every index is isolated, so the original string is returned.

### Q2. Can two indices exchange characters without a direct pair?

Yes. They can exchange characters if they are connected through a path of allowed pairs.

### Q3. Does the order of pairs matter?

No. Union operations eventually produce the same connected-component partition regardless of pair processing order.

### Q4. Does the selected DSU root matter?

No. Any representative can identify a component. The final result depends on component membership, not on the numeric root value.

### Q5. Why do we process the string from left to right?

Lexicographical order prioritizes earlier positions. Assigning the smallest available character to the earliest index is optimal.

### Q6. Can we use DFS instead of DSU?

Yes. DFS/BFS can discover the same connected components, after which each component is sorted independently.

### Q7. What is the benefit of union by size?

It prevents DSU trees from becoming unnecessarily deep.

### Q8. What is path compression?

It makes visited nodes point directly to their component root during `find()`.

### Q9. What is the role of sorting?

Sorting determines the smallest possible character assignment inside each component.

### Q10. Can we use a min-heap instead of sorting?

Yes. A min-heap per component can repeatedly provide the smallest character, but it generally has more overhead than sorting a vector/list once.

### Q11. Can we avoid comparison sorting?

Yes. Since there are only 26 lowercase letters, use a frequency array of length 26 per component.

### Q12. Is the graph directed or undirected?

Undirected, because a swap can exchange the two characters in either direction.

### Q13. What if an index appears in many pairs?

It still belongs to one component. DSU merges all connected relationships.

### Q14. Can a character move across multiple edges?

Yes. A sequence of allowed swaps can move it through a connected component.

### Q15. What is the main algorithmic pattern?

Connected Components + Disjoint Set Union + Sorting.

---

## 27. Key Takeaways

1. Convert swap pairs into an undirected graph.
2. Treat string indices as graph vertices.
3. Use transitive connectivity to identify which positions can exchange characters.
4. Each connected component can be optimized independently.
5. Sort the characters of each component.
6. Assign the smallest character to the smallest index.
7. DSU efficiently identifies connected components.
8. Path compression and union by size make DSU operations nearly constant amortized time.
9. Avoid simulating individual swaps.
10. The DSU + sorting approach is concise and efficient for `10^5` indices and pairs.

---

## 28. Related Concepts

| Concept | Connection to this problem |
|---|---|
| Graph | String indices are vertices. |
| Undirected graph | Swaps are reversible. |
| Connected components | Determine which indices can exchange characters. |
| Disjoint Set Union | Maintains connected groups. |
| Path compression | Speeds up DSU `find()`. |
| Union by size | Keeps DSU trees shallow. |
| Sorting | Produces the smallest character arrangement. |
| Greedy assignment | Place the smallest character at the earliest available index. |
| Lexicographical order | Defines the optimization objective. |
| Hash map | Groups characters by DSU root. |

### Similar LeetCode patterns

- Accounts Merge — connected components and DSU.
- Number of Provinces — graph connectivity.
- Satisfiability of Equality Equations — DSU.
- Smallest String With Swaps — component-wise optimization.
- Redundant Connection — DSU cycle detection.
- Most Stones Removed with Same Row or Column — connectivity.

---

## 29. Repository Structure

Recommended folder layout:

```text
C:\Leetcode_Solutions
│
└── 1200-1299
    │
    └── 1202-Smallest String With Swaps
        │
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```

### File responsibilities

| File | Purpose |
|---|---|
| `README.md` | Problem explanation, approaches, diagrams, dry runs, complexity and code |
| `Solution.java` | Java implementation |
| `Solution.cpp` | C++ implementation |
| `Solution.py` | Python implementation |

---

## 30. VS Code Setup

Open PowerShell and execute:

```powershell
cd C:\Leetcode_Solutions

mkdir "1200-1299"
cd "1200-1299"

mkdir "1202-Smallest String With Swaps"
cd "1202-Smallest String With Swaps"

ni README.md
ni Solution.java
ni Solution.cpp
ni Solution.py

code .
```

If the `1200-1299` folder already exists, use `cd "1200-1299"` instead of creating it again.

---

## 31. GitHub Upload Commands

After adding the README and all three language solutions:

```powershell
cd C:\Leetcode_Solutions

git status

git add "1200-1299/1202-Smallest String With Swaps"

git status

git commit -m "Add solutions for LeetCode 1202"

git push origin main
```

### Verify the upload

```powershell
git status
```

If the push succeeds and the working tree is clean, the changes have been uploaded to the `main` branch.

---

## 32. Final Summary

### Best approach

**Union-Find + Component-wise Character Sorting**

### Core algorithm

```text
1. Initialize DSU for every string index.
2. Union every allowed swap pair.
3. Group characters by DSU root.
4. Sort each group's characters in descending order.
5. Traverse the string from left to right.
6. Take the smallest remaining character from each index's group.
7. Return the constructed string.
```

### Complexity

```text
T.C: O((n + m) * α(n) + n log n)
S.C: O(n)
```

### Final recommendation

Use the **Union-Find + Sorting** implementation for LeetCode submission. It efficiently handles transitive swaps, avoids explicit graph construction, and produces the lexicographically smallest string by independently optimizing every connected component.

---

**Problem:** [1202. Smallest String With Swaps](https://leetcode.com/problems/smallest-string-with-swaps/)  
**Primary Pattern:** Graph Connected Components + Disjoint Set Union  
**Difficulty:** Medium  
**Recommended Language Implementations:** Java, C++, Python
