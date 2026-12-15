# [1992. Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/)

![LeetCode](https://img.shields.io/badge/LeetCode-1992-orange?logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)
![Topics](https://img.shields.io/badge/Topics-Array%20%7C%20Matrix%20%7C%20DFS-blue)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## 1. Problem Statement

You are given a 0-indexed `m x n` binary matrix `land`.

- `0` represents a hectare of forested land.
- `1` represents a hectare of farmland.

Farmland is arranged into rectangular groups. No two different groups are adjacent in the four cardinal directions.

For each group, find the coordinates of its top-left and bottom-right corners. A group is represented as:

```text
[topRow, leftColumn, bottomRow, rightColumn]
```

Return a 2D array containing one four-element array for every farmland group. The order of the groups does not matter. If there is no farmland, return an empty array.

**Official problem:** [LeetCode 1992 — Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/)

## 2. Examples

### Example 1

**Input**
```text
land = [
    [1, 0, 0],
    [0, 1, 1],
    [0, 1, 1]
]
```

**Output**
```text
[[0, 0, 0, 0], [1, 1, 2, 2]]
```

**Explanation**

- The first group consists of the single cell `(0, 0)`.
- The second group is the rectangle whose top-left corner is `(1, 1)` and bottom-right corner is `(2, 2)`.

### Example 2

**Input**
```text
land = [
    [1, 1],
    [1, 1]
]
```

**Output**
```text
[[0, 0, 1, 1]]
```

**Explanation:** All four cells form one rectangular farmland group.

### Example 3

**Input**
```text
land = [[0]]
```

**Output**
```text
[]
```

**Explanation:** There are no farmland cells.

## 3. Constraints

- `m == land.length`
- `n == land[i].length`
- `1 <= m, n <= 300`
- `land[i][j]` is either `0` or `1`.
- Every farmland group is rectangular.
- Different groups are not adjacent in the four cardinal directions.

## 4. Key Observations

1. Every connected component of `1`s forms a rectangle.
2. Different rectangles do not overlap or touch horizontally or vertically.
3. Every rectangle has exactly one top-left corner.
4. A top-left corner is a farmland cell whose upper neighbor and left neighbor are either outside the matrix or contain `0`.
5. Once the top-left corner is known, the bottom boundary can be found by moving down its first column, and the right boundary can be found by moving right along its first row.
6. We only need to return the four boundary coordinates, not all cells belonging to the group.

## 5. Approaches

| Approach | Technique | Time Complexity | Auxiliary Space |
|---|---|---:|---:|
| 1 | Iterative DFS — Connected Components | `O(m * n)` | `O(m * n)` |
| 2 | Top-Left Corner Detection + Boundary Traversal | `O(m * n)` | `O(1)` |

Approach 1 is a general connected-component solution. Approach 2 uses the special rectangular structure and is the recommended solution.

---

# Approach 1: DFS — Connected Components

## 6. Intuition

Think of the matrix as an undirected grid graph:

- Every farmland cell (`1`) is a vertex.
- Two farmland cells are connected if they share an edge.
- Each connected component represents one farmland group.

When we find an unvisited `1`, we start DFS and visit every connected farmland cell belonging to that group.

During traversal, maintain four values:

- `minRow`: smallest row index visited.
- `minCol`: smallest column index visited.
- `maxRow`: largest row index visited.
- `maxCol`: largest column index visited.

Since the component is guaranteed to be rectangular, these four values describe its top-left and bottom-right corners.

An explicit stack is used instead of recursive DFS to avoid recursion-depth or call-stack problems on a large component.

## 7. Algorithm

1. Create a `visited` matrix of size `m x n`.
2. Traverse every cell of `land`.
3. If the current cell is `0` or already visited, skip it.
4. Otherwise, initialize the four boundary values to the current cell's coordinates.
5. Push the current cell onto a stack and mark it visited.
6. While the stack is not empty:
   - Pop a cell.
   - Update the minimum and maximum row and column values.
   - Check its four neighbors.
   - If a neighbor is inside the grid, contains `1`, and is unvisited, mark it visited and push it.
7. After the component is fully explored, append `[minRow, minCol, maxRow, maxCol]`.
8. Return the collected rectangles.

## 8. DFS Pseudocode

```text
function findFarmland(land):
    create visited[m][n]
    answer = empty list

    for each cell (r, c):
        if land[r][c] == 0 or visited[r][c]:
            continue

        initialize minRow, minCol, maxRow, maxCol
        stack = [(r, c)]
        visited[r][c] = true

        while stack is not empty:
            (x, y) = stack.pop()

            update minRow, minCol, maxRow, maxCol

            for each of four directions:
                (nx, ny) = neighbor of (x, y)

                if neighbor is inside grid
                   and land[nx][ny] == 1
                   and not visited[nx][ny]:

                    visited[nx][ny] = true
                    stack.push((nx, ny))

        answer.add([minRow, minCol, maxRow, maxCol])

    return answer
```

## 9. Java — Approach 1 (Iterative DFS)

```java
import java.util.*;

class Solution {

    // Approach-1 (Iterative DFS - Connected Components)
    // T.C: O(m * n)
    // S.C: O(m * n)

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];

        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        };

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 0 || visited[i][j]) {
                    continue;
                }

                int minRow = i;
                int minCol = j;
                int maxRow = i;
                int maxCol = j;

                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[]{i, j});
                visited[i][j] = true;

                while (!stack.isEmpty()) {
                    int[] cell = stack.pop();

                    int row = cell[0];
                    int col = cell[1];

                    minRow = Math.min(minRow, row);
                    minCol = Math.min(minCol, col);
                    maxRow = Math.max(maxRow, row);
                    maxCol = Math.max(maxCol, col);

                    for (int[] dir : directions) {
                        int nr = row + dir[0];
                        int nc = col + dir[1];

                        if (nr >= 0 && nr < m &&
                            nc >= 0 && nc < n &&
                            land[nr][nc] == 1 &&
                            !visited[nr][nc]) {

                            visited[nr][nc] = true;
                            stack.push(new int[]{nr, nc});
                        }
                    }
                }

                result.add(new int[]{
                    minRow, minCol, maxRow, maxCol
                });
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
```

## 10. C++ — Approach 1 (Iterative DFS)

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-1 (Iterative DFS - Connected Components)
    // T.C: O(m * n)
    // S.C: O(m * n)

    vector<vector<int>> findFarmland(vector<vector<int>>& land) {
        int m = land.size();
        int n = land[0].size();

        vector<vector<bool>> visited(
            m, vector<bool>(n, false)
        );

        vector<vector<int>> directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        };

        vector<vector<int>> result;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 0 || visited[i][j]) {
                    continue;
                }

                int minRow = i, minCol = j;
                int maxRow = i, maxCol = j;

                stack<pair<int, int>> st;
                st.push({i, j});
                visited[i][j] = true;

                while (!st.empty()) {
                    auto [row, col] = st.top();
                    st.pop();

                    minRow = min(minRow, row);
                    minCol = min(minCol, col);
                    maxRow = max(maxRow, row);
                    maxCol = max(maxCol, col);

                    for (auto& dir : directions) {
                        int nr = row + dir[0];
                        int nc = col + dir[1];

                        if (nr >= 0 && nr < m &&
                            nc >= 0 && nc < n &&
                            land[nr][nc] == 1 &&
                            !visited[nr][nc]) {

                            visited[nr][nc] = true;
                            st.push({nr, nc});
                        }
                    }
                }

                result.push_back({
                    minRow, minCol, maxRow, maxCol
                });
            }
        }

        return result;
    }
};
```

## 11. Python — Approach 1 (Iterative DFS)

```python
class Solution:

    # Approach-1 (Iterative DFS - Connected Components)
    # T.C: O(m * n)
    # S.C: O(m * n)

    def findFarmland(self, land):
        m, n = len(land), len(land[0])

        visited = [[False] * n for _ in range(m)]

        directions = [
            (1, 0), (-1, 0), (0, 1), (0, -1)
        ]

        result = []

        for i in range(m):
            for j in range(n):

                if land[i][j] == 0 or visited[i][j]:
                    continue

                min_row = max_row = i
                min_col = max_col = j

                stack = [(i, j)]
                visited[i][j] = True

                while stack:
                    row, col = stack.pop()

                    min_row = min(min_row, row)
                    min_col = min(min_col, col)
                    max_row = max(max_row, row)
                    max_col = max(max_col, col)

                    for dr, dc in directions:
                        nr = row + dr
                        nc = col + dc

                        if (0 <= nr < m and
                            0 <= nc < n and
                            land[nr][nc] == 1 and
                            not visited[nr][nc]):

                            visited[nr][nc] = True
                            stack.append((nr, nc))

                result.append([
                    min_row, min_col, max_row, max_col
                ])

        return result
```

## 12. Complexity Analysis — Approach 1

Let `m` be the number of rows and `n` be the number of columns.

### Time Complexity: `O(m * n)`

- The outer loops inspect every cell.
- Each farmland cell is pushed onto and popped from the DFS stack exactly once.
- Every visited cell checks four neighbors, which is constant work.
- Therefore, the total time is `O(m * n)`.

### Auxiliary Space Complexity: `O(m * n)`

- The visited matrix takes `O(m * n)` space.
- The DFS stack can contain up to `O(m * n)` cells in the worst case.
- The output list is excluded from auxiliary space.

---

# Approach 2: Top-Left Corner Detection + Boundary Traversal

## 13. Intuition

The key to the optimal solution is the problem's guarantee that every farmland group is a rectangle.

We do not need to explore every cell using DFS or BFS.

Instead, identify the top-left corner of every rectangle.

A cell `(i, j)` is the top-left corner of a group if:

1. `land[i][j] == 1`.
2. It is in the first row, or the cell above it is `0`.
3. It is in the first column, or the cell to its left is `0`.

In logical form:

```text
land[i][j] == 1
AND
(i == 0 OR land[i - 1][j] == 0)
AND
(j == 0 OR land[i][j - 1] == 0)
```

Once the top-left corner is found:

- Move downward in the same column to find the bottom row.
- Move rightward in the same row to find the rightmost column.
- Store the four coordinates.

Because each group is rectangular, these two boundary scans are enough.

## 14. Why Does Top-Left Detection Work?

Consider one rectangle:

```text
0 0 0 0 0
0 1 1 1 0
0 1 1 1 0
0 1 1 1 0
0 0 0 0 0
```

The cell `(1, 1)` is the top-left corner:

- Its upper neighbor `(0, 1)` is `0`.
- Its left neighbor `(1, 0)` is `0`.

No other cell in this rectangle satisfies both conditions:

- A cell in the first row of the rectangle, except its first column, has `1` to its left.
- A cell in the first column, except its first row, has `1` above it.
- Every interior cell has farmland above and to its left.

Therefore, exactly one starting cell is detected for each rectangle.

## 15. Algorithm

1. Initialize an empty result list.
2. Traverse the matrix row by row and column by column.
3. Skip a cell if it contains `0`.
4. Skip it if the cell above contains `1`.
5. Skip it if the cell to the left contains `1`.
6. Otherwise, the current cell is the top-left corner.
7. Move down along its column while the next cell is `1`.
8. Move right along its row while the next cell is `1`.
9. Append `[i, j, bottomRow, rightCol]` to the answer.
10. Return the answer.

## 16. Pseudocode

```text
function findFarmland(land):
    m = number of rows
    n = number of columns
    answer = empty list

    for i from 0 to m - 1:
        for j from 0 to n - 1:

            if land[i][j] == 0:
                continue

            if i > 0 and land[i - 1][j] == 1:
                continue

            if j > 0 and land[i][j - 1] == 1:
                continue

            bottomRow = i
            while bottomRow + 1 < m
                  and land[bottomRow + 1][j] == 1:
                bottomRow++

            rightCol = j
            while rightCol + 1 < n
                  and land[i][rightCol + 1] == 1:
                rightCol++

            answer.add([i, j, bottomRow, rightCol])

    return answer
```

## 17. Java — Approach 2 (Optimal)

```java
import java.util.*;

class Solution {

    // Approach-2 (Top-Left Corner Detection + Boundary Traversal)
    // T.C: O(m * n)
    // S.C: O(1) auxiliary space, excluding output

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 0) {
                    continue;
                }

                // Not a top-left corner if farmland is above.
                if (i > 0 && land[i - 1][j] == 1) {
                    continue;
                }

                // Not a top-left corner if farmland is left.
                if (j > 0 && land[i][j - 1] == 1) {
                    continue;
                }

                // Find the bottom row.
                int bottomRow = i;

                while (bottomRow + 1 < m &&
                       land[bottomRow + 1][j] == 1) {
                    bottomRow++;
                }

                // Find the rightmost column.
                int rightCol = j;

                while (rightCol + 1 < n &&
                       land[i][rightCol + 1] == 1) {
                    rightCol++;
                }

                result.add(new int[]{
                    i, j, bottomRow, rightCol
                });
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
```

## 18. C++ — Approach 2 (Optimal)

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-2 (Top-Left Corner Detection + Boundary Traversal)
    // T.C: O(m * n)
    // S.C: O(1) auxiliary space, excluding output

    vector<vector<int>> findFarmland(vector<vector<int>>& land) {
        int m = land.size();
        int n = land[0].size();

        vector<vector<int>> result;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 0) {
                    continue;
                }

                // Not a top-left corner if farmland is above.
                if (i > 0 && land[i - 1][j] == 1) {
                    continue;
                }

                // Not a top-left corner if farmland is left.
                if (j > 0 && land[i][j - 1] == 1) {
                    continue;
                }

                // Find the bottom row.
                int bottomRow = i;

                while (bottomRow + 1 < m &&
                       land[bottomRow + 1][j] == 1) {
                    bottomRow++;
                }

                // Find the rightmost column.
                int rightCol = j;

                while (rightCol + 1 < n &&
                       land[i][rightCol + 1] == 1) {
                    rightCol++;
                }

                result.push_back({
                    i, j, bottomRow, rightCol
                });
            }
        }

        return result;
    }
};
```

## 19. Python — Approach 2 (Optimal)

```python
class Solution:

    # Approach-2 (Top-Left Corner Detection + Boundary Traversal)
    # T.C: O(m * n)
    # S.C: O(1) auxiliary space, excluding output

    def findFarmland(self, land):
        m, n = len(land), len(land[0])

        result = []

        for i in range(m):
            for j in range(n):

                if land[i][j] == 0:
                    continue

                # Not a top-left corner if farmland is above.
                if i > 0 and land[i - 1][j] == 1:
                    continue

                # Not a top-left corner if farmland is left.
                if j > 0 and land[i][j - 1] == 1:
                    continue

                # Find the bottom row.
                bottom_row = i

                while (bottom_row + 1 < m and
                       land[bottom_row + 1][j] == 1):
                    bottom_row += 1

                # Find the rightmost column.
                right_col = j

                while (right_col + 1 < n and
                       land[i][right_col + 1] == 1):
                    right_col += 1

                result.append([
                    i, j, bottom_row, right_col
                ])

        return result
```

## 20. Dry Run

Consider:

```text
land = [
    [1, 0, 0, 1, 1],
    [1, 0, 0, 1, 1],
    [0, 0, 0, 0, 0],
    [1, 1, 0, 0, 0]
]
```

Matrix with coordinates:

```text
       0  1  2  3  4
     ----------------
  0 |  1  0  0  1  1
  1 |  1  0  0  1  1
  2 |  0  0  0  0  0
  3 |  1  1  0  0  0
```

### Group 1: Starting at `(0, 0)`

- Current cell is `1`.
- There is no upper neighbor.
- There is no left neighbor.

Therefore, `(0, 0)` is a top-left corner.

Move downward in column `0`:

```text
land[0][0] = 1
land[1][0] = 1
land[2][0] = 0
```

Thus, `bottomRow = 1`.

Move rightward in row `0`:

```text
land[0][0] = 1
land[0][1] = 0
```

Thus, `rightCol = 0`.

Rectangle:

```text
[0, 0, 1, 0]
```

### Group 2: Starting at `(0, 3)`

- Current cell is `1`.
- There is no upper neighbor.
- The left neighbor `(0, 2)` is `0`.

Therefore, `(0, 3)` is a top-left corner.

Move downward in column `3`:

```text
land[0][3] = 1
land[1][3] = 1
land[2][3] = 0
```

Thus, `bottomRow = 1`.

Move rightward in row `0`:

```text
land[0][3] = 1
land[0][4] = 1
```

Thus, `rightCol = 4`.

Rectangle:

```text
[0, 3, 1, 4]
```

### Group 3: Starting at `(3, 0)`

- Current cell is `1`.
- The upper neighbor `(2, 0)` is `0`.
- There is no left neighbor.

Therefore, `(3, 0)` is a top-left corner.

There are no more farmland cells below or to its right.

Rectangle:

```text
[3, 0, 3, 1]
```

### Final Answer

```text
[
    [0, 0, 1, 0],
    [0, 3, 1, 4],
    [3, 0, 3, 1]
]
```

The order of the groups does not matter.

## 21. Complexity Analysis — Approach 2

### Time Complexity: `O(m * n)`

- The nested loops inspect all `m * n` cells.
- Only the top-left corner of each rectangle triggers boundary traversal.
- The downward scans follow the first column of each rectangle.
- The rightward scans follow the first row of each rectangle.
- Different rectangles are disjoint, so the total number of cells along all scanned rectangle boundaries is bounded by the total grid size.
- Hence, the overall time complexity is `O(m * n)`.

### Auxiliary Space Complexity: `O(1)`

- The algorithm uses only a few variables for indices and rectangle boundaries.
- It does not create a visited matrix or a DFS/BFS stack.
- The output list is excluded from auxiliary space.

If output storage is counted, it requires `O(k)` space, where `k` is the number of farmland groups.

---

## 22. Correctness Proof

We show that the boundary-traversal algorithm reports every farmland group exactly once and returns its correct coordinates.

### Lemma 1: Every farmland group has a top-left corner detected by the algorithm.

Every group is a non-empty rectangle. Its top-left cell contains `1`, while the cell above and the cell to the left are either outside the grid or contain `0`. Therefore, the algorithm detects that cell.

### Lemma 2: No other cell in a farmland group is detected as its top-left corner.

Consider any other cell in the same rectangle:

- If it is in the rectangle's first row but not its first column, its left neighbor is `1`.
- If it is in the rectangle's first column but not its first row, its upper neighbor is `1`.
- If it is an interior cell, both its upper and left neighbors are `1`.

Therefore, no other cell in that rectangle passes the top-left corner checks.

### Lemma 3: Boundary traversal finds the correct bottom-right corner.

Starting from the top-left corner, moving down along its column finds the last farmland row of that rectangle. Moving right along its row finds the last farmland column. Since the group is rectangular, these are exactly its bottom and right boundaries.

### Theorem

By Lemmas 1 and 2, exactly one starting cell is detected for each farmland group. By Lemma 3, the algorithm obtains the correct bottom row and right column for that group. It appends the four coordinates once for every detected group.

Therefore, the algorithm returns every farmland group exactly once with the correct coordinates.

---

## 23. Edge Cases

### Case 1: No farmland

```text
land = [
    [0, 0],
    [0, 0]
]
```

Output:

```text
[]
```

### Case 2: Entire grid is one rectangle

```text
land = [
    [1, 1],
    [1, 1]
]
```

Output:

```text
[[0, 0, 1, 1]]
```

### Case 3: Every group contains one cell

```text
land = [
    [1, 0, 1],
    [0, 0, 0],
    [1, 0, 1]
]
```

Output:

```text
[
    [0, 0, 0, 0],
    [0, 2, 0, 2],
    [2, 0, 2, 0],
    [2, 2, 2, 2]
]
```

### Case 4: Horizontal rectangle

```text
land = [[1, 1, 1, 1]]
```

Output:

```text
[[0, 0, 0, 3]]
```

### Case 5: Vertical rectangle

```text
land = [
    [1],
    [1],
    [1],
    [1]
]
```

Output:

```text
[[0, 0, 3, 0]]
```

### Case 6: Single cell

```text
land = [[1]]
```

Output:

```text
[[0, 0, 0, 0]]
```

## 24. Common Mistakes

1. **Returning coordinates in the wrong order**

   The required format is `[topRow, leftColumn, bottomRow, rightColumn]`.

2. **Treating every `1` as a new group**

   Only the top-left corner should start a group. Check the upper and left neighbors.

3. **Forgetting boundary checks**

   Do not access `land[i - 1][j]` when `i == 0` or `land[i][j - 1]` when `j == 0`.

4. **Assuming a group must have more than one cell**

   A single `1` is also a valid rectangular group.

5. **Using recursive DFS without considering stack depth**

   An iterative stack avoids recursion-depth issues. The optimal boundary approach avoids DFS entirely.

6. **Returning all farmland coordinates**

   Return one four-element coordinate array per rectangle, not every cell.

7. **Assuming output order matters**

   The problem explicitly permits any order.

8. **Ignoring the rectangular-group guarantee**

   The boundary traversal approach depends on every group being a filled rectangle. It is not a general solution for arbitrary connected shapes.

## 25. Approach Comparison

| Feature | Iterative DFS | Top-Left Detection |
|---|---|---|
| Main idea | Explore each connected component | Detect each rectangle's top-left corner |
| Uses visited matrix | Yes | No |
| Uses stack | Yes | No |
| Time complexity | `O(m * n)` | `O(m * n)` |
| Auxiliary space | `O(m * n)` | `O(1)` |
| Uses rectangle property | To calculate bounding coordinates | Directly to find boundaries |
| Recommended | Alternative | Yes |

## 26. Interview Explanation

> I am given a binary matrix in which every farmland group is guaranteed to be a rectangle, and different groups are not adjacent.
>
> One general approach is to use DFS to find connected components and track the minimum and maximum row and column indices.
>
> However, we can optimize this by detecting only the top-left corner of each rectangle. A farmland cell is a top-left corner when its upper and left neighbors are either outside the grid or contain zero.
>
> From that corner, I traverse downward along its column to find the bottom row and rightward along its row to find the rightmost column. I then store the four coordinates.
>
> Every cell is inspected by the matrix scan, and the total boundary traversal is bounded by the grid size. Thus, the time complexity is `O(m * n)`, with `O(1)` auxiliary space excluding the output.

## 27. Key Takeaways

- A rectangular connected component can be represented by two opposite corners.
- The top-left corner is identified by checking the upper and left neighbors.
- The bottom-right corner can be found with one vertical and one horizontal scan.
- DFS is a useful general solution for connected components.
- Problem-specific guarantees can eliminate the need for a visited matrix.
- The optimal solution achieves `O(m * n)` time and `O(1)` auxiliary space, excluding output.

## 28. Final Recommendation

**Recommended: Approach 2 — Top-Left Corner Detection + Boundary Traversal**

It is preferable because it:

- Uses the rectangular shape guarantee directly.
- Avoids DFS/BFS and a visited matrix.
- Avoids recursion and explicit stack management.
- Runs in `O(m * n)` time.
- Uses `O(1)` auxiliary space, excluding the result.

## 29. Complexity Summary

| Approach | Time | Auxiliary Space |
|---|---:|---:|
| Approach 1 — Iterative DFS | `O(m * n)` | `O(m * n)` |
| Approach 2 — Top-Left Detection | `O(m * n)` | `O(1)` |

**Best Approach:** Top-Left Corner Detection + Boundary Traversal

**Main Concepts:** Array, Matrix, Grid Traversal, DFS, Connected Components, Boundary Detection

**LeetCode:** [1992. Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/)

---

## References

- [LeetCode — 1992. Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/)
- [LeetCode Wiki — Explanation and solutions](https://leetcode.doocs.org/en/lc/1992/)
