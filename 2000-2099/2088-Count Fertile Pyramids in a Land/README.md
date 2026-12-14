# [2088. Count Fertile Pyramids in a Land](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/)

![LeetCode](https://img.shields.io/badge/LeetCode-2088-orange?logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)
![Topic](https://img.shields.io/badge/Topic-Dynamic%20Programming-blue)
![Languages](https://img.shields.io/badge/Languages-Java%20%7C%20C%2B%2B%20%7C%20Python-yellow)
![Time](https://img.shields.io/badge/Time-O(m*n)-success)
![Space](https://img.shields.io/badge/Optimized%20Space-O(n)-blue)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Overview](#problem-overview)
2. [Problem Statement](#problem-statement)
3. [Pyramid and Inverse Pyramid](#pyramid-and-inverse-pyramid)
4. [Examples](#examples)
5. [Constraints](#constraints)
6. [Understanding the Shape](#understanding-the-shape)
7. [Key Observations](#key-observations)
8. [Why Brute Force Is Expensive](#why-brute-force-is-expensive)
9. [DP State](#dp-state)
10. [DP Transition](#dp-transition)
11. [Approach 1: Two-Dimensional Dynamic Programming](#approach-1-two-dimensional-dynamic-programming)
12. [Normal Pyramid Dry Run](#normal-pyramid-dry-run)
13. [Inverse Pyramid Dry Run](#inverse-pyramid-dry-run)
14. [Approach 1: Java](#approach-1-java)
15. [Approach 1: C++](#approach-1-c)
16. [Approach 1: Python](#approach-1-python)
17. [Approach 1: Complexity](#approach-1-complexity)
18. [Approach 2: Space-Optimized DP](#approach-2-space-optimized-dp)
19. [Rolling Array Explanation](#rolling-array-explanation)
20. [Approach 2: Java](#approach-2-java)
21. [Approach 2: C++](#approach-2-c-1)
22. [Approach 2: Python](#approach-2-python-1)
23. [Approach 2: Complexity](#approach-2-complexity)
24. [Complete Example Walkthrough](#complete-example-walkthrough)
25. [Visual DP Interpretation](#visual-dp-interpretation)
26. [Why Add dp - 1?](#why-add-dp---1)
27. [Correctness Proof](#correctness-proof)
28. [Edge Cases](#edge-cases)
29. [Test Cases](#test-cases)
30. [Common Mistakes](#common-mistakes)
31. [Approach Comparison](#approach-comparison)
32. [Interview Explanation](#interview-explanation)
33. [Follow-Up Questions](#follow-up-questions)
34. [Related Concepts](#related-concepts)
35. [Complexity Summary](#complexity-summary)
36. [Recommended Solution](#recommended-solution)
37. [Key Takeaways](#key-takeaways)

---

## Problem Overview

| Property | Value |
|---|---|
| Problem Number | 2088 |
| Problem Name | Count Fertile Pyramids in a Land |
| Platform | LeetCode |
| Difficulty | Hard |
| Primary Topic | Dynamic Programming |
| Related Topics | Matrix, Grid DP, Bottom-Up DP, Rolling Array |
| Input | Binary matrix |
| Output | Total number of pyramidal and inverse pyramidal plots |
| Standard DP Time | O(m * n) |
| Optimized Auxiliary Space | O(n) |

**Problem link:** [2088. Count Fertile Pyramids in a Land](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/)

---

## Problem Statement

A farmer has a rectangular grid of land with `m` rows and `n` columns.

Each cell is either:

- `1`: fertile land.
- `0`: barren land.

All cells outside the grid are considered barren.

We need to count two types of structures:

1. Pyramidal plots.
2. Inverse pyramidal plots.

Every cell included in a valid structure must be fertile, and the structure must contain more than one cell.

Return the total number of pyramidal and inverse pyramidal plots in the grid.

### What Is a Pyramidal Plot?

A normal pyramid has its apex at the top and expands downward.

For a pyramid with apex `(r, c)` and height `h`:

- The apex row contains one cell.
- The next row contains three cells.
- The next row contains five cells.
- Each following row expands by one cell on both sides.

The cells in row `i` satisfy:

\[
c-(i-r) \le j \le c+(i-r)
\]

Every cell in this region must be fertile.

### What Is an Inverse Pyramidal Plot?

An inverse pyramid is the same shape turned upside down.

Its apex is at the bottom and it expands upward.

- The bottom apex row contains one cell.
- The row above contains three cells.
- The next row above contains five cells.
- Each following row expands by one cell on both sides.

Every cell in the structure must be fertile.

### Important Rule

A single fertile cell is not a valid pyramid.

A valid plot must contain at least two rows, so its height must be at least `2`.

---

## Pyramid and Inverse Pyramid

### Normal Pyramid

A normal pyramid expands downward.

```text
        1
      1 1 1
    1 1 1 1 1
  1 1 1 1 1 1 1
```

The topmost cell is its apex.

### Inverse Pyramid

An inverse pyramid expands upward.

```text
  1 1 1 1 1 1 1
    1 1 1 1 1
      1 1 1
        1
```

The bottommost cell is its apex.

### Counting Different Heights

If the same apex can form pyramids of heights `2`, `3`, and `4`, all three are counted as separate plots.

Normal and inverse pyramids are also counted separately.

---

## Examples

### Example 1

**Input:**

```text
grid = [[0,1,1,0],
        [1,1,1,1]]
```

**Output:**

```text
2
```

**Explanation:**

There are two valid normal pyramids:

- The cell at row `0`, column `1` is the apex of one pyramid.
- The cell at row `0`, column `2` is the apex of another pyramid.

There are no inverse pyramids.

Total:

\[
2+0=2
\]

### Example 2

**Input:**

```text
grid = [[1,1,1],
        [1,1,1]]
```

**Output:**

```text
2
```

**Explanation:**

There is one normal pyramid:

```text
    1
  1 1 1
```

There is one inverse pyramid:

```text
  1 1 1
    1
```

Total:

\[
1+1=2
\]

### Example 3

**Input:**

```text
grid = [[1,1,1,1,0],
        [1,1,1,1,1],
        [1,1,1,1,1],
        [0,1,0,0,1]]
```

**Output:**

```text
13
```

**Explanation:**

- Normal pyramids = `7`.
- Inverse pyramids = `6`.

Therefore:

\[
7+6=13
\]

---

## Constraints

- `m == grid.length`
- `n == grid[i].length`
- `1 <= m, n <= 1000`
- `1 <= m * n <= 10^5`
- `grid[i][j]` is either `0` or `1`.

### What Do the Constraints Tell Us?

1. The grid can contain up to `100000` cells.
2. Repeatedly scanning every pyramid's full area is inefficient.
3. We should avoid rechecking the same cells.
4. Dynamic programming can reuse information from neighboring cells.
5. An `O(m * n)` solution is suitable.
6. We can reduce DP storage to one row because each state depends only on an adjacent row.

---

## Understanding the Shape

Consider a pyramid with apex `(r, c)`.

| Distance from apex | Required columns | Number of cells |
|---:|---|---:|
| 0 | `c` | 1 |
| 1 | `c-1` through `c+1` | 3 |
| 2 | `c-2` through `c+2` | 5 |
| 3 | `c-3` through `c+3` | 7 |
| 4 | `c-4` through `c+4` | 9 |

A pyramid of height `h` contains:

\[
1+3+5+\dots+(2h-1)=h^2
\]

cells.

The same formula applies to an inverse pyramid.

### Why Boundaries Matter

All cells outside the grid are barren.

A pyramid cannot expand beyond the left or right boundary.

For example, a cell at the leftmost column cannot be the apex of a height-2 downward pyramid because the next row would require a cell outside the grid.

The DP recurrence handles this by treating out-of-grid supporting positions as zero.

---

## Key Observations

1. A valid pyramid contains only fertile cells.
2. A single fertile cell is not counted.
3. A normal pyramid expands downward.
4. An inverse pyramid expands upward.
5. Every new level requires three supporting positions in the adjacent row.
6. The maximum pyramid height at a cell depends on three neighboring DP states.
7. Normal pyramids can be calculated by processing rows from bottom to top.
8. Inverse pyramids can be calculated by processing rows from top to bottom.
9. A DP value represents the maximum height possible at an apex.
10. A cell with DP value `h` contributes `h - 1` valid plots.
11. Each cell is processed in constant time after its dependent row is known.
12. Two directional passes count both orientations.

---

## Why Brute Force Is Expensive

A straightforward approach would:

1. Select every fertile cell as a possible apex.
2. Try increasing pyramid heights.
3. For every height, scan the newly required row segment.
4. Stop when a cell is barren or outside the grid.
5. Repeat for inverse pyramids.

The problem is repeated work.

When checking a pyramid of height `4`, many cells have already been checked while testing heights `2` and `3`.

Instead of checking every possible shape from scratch, we store the maximum valid height at each cell.

The information from the three supporting cells tells us whether a larger pyramid can be formed.

This avoids repeated scanning.

---

## DP State

For normal pyramids:

\[
dp[r][c]=\text{maximum height of a downward pyramid with apex }(r,c)
\]

For inverse pyramids:

\[
dp[r][c]=\text{maximum height of an upward pyramid with apex }(r,c)
\]

### State Values

- If `grid[r][c] == 0`, then `dp[r][c] = 0`.
- If `grid[r][c] == 1` but no second row can be added, then `dp[r][c] = 1`.
- If the cell can support a larger pyramid, its DP value is greater than `1`.

### Why Does a DP Value Count Multiple Pyramids?

Suppose:

```text
dp[r][c] = 4
```

The cell can be the apex of valid pyramids with heights:

```text
2, 3, 4
```

Height `1` is only a single cell and is invalid.

Therefore, the cell contributes:

\[
4-1=3
\]

In general:

\[
\boxed{\text{Contribution}=\max(0,dp[r][c]-1)}
\]

We add this contribution only for fertile cells.

---

## DP Transition

### Normal Pyramid Transition

The apex is at the top. To expand downward, we need the three cells directly below:

```text
          current
         /   |   \
        /    |    \
 below-left center below-right
```

All three positions must support the required smaller pyramid.

Therefore:

\[
dp[r][c]=1+\min(dp[r+1][c-1],dp[r+1][c],dp[r+1][c+1])
\]

This applies when `grid[r][c] == 1`.

For a barren cell:

\[
dp[r][c]=0
\]

Out-of-grid positions have DP value `0`.

### Inverse Pyramid Transition

The apex is at the bottom. To expand upward, we need the three cells directly above:

```text
 above-left center above-right
        \    |    /
         \   |   /
           current
```

The transition is:

\[
dp[r][c]=1+\min(dp[r-1][c-1],dp[r-1][c],dp[r-1][c+1])
\]

Again, a barren current cell has DP value zero.

### Traversal Order

| Pyramid Type | Required Neighbor Row | Traversal |
|---|---|---|
| Normal pyramid | `r + 1` | Bottom to top |
| Inverse pyramid | `r - 1` | Top to bottom |

The traversal order guarantees that all three supporting DP values are already available.

---

# Approach 1: Two-Dimensional Dynamic Programming

## Intuition

We use a two-dimensional DP table to calculate the maximum possible height at every cell.

We perform two passes:

1. Count normal pyramids.
2. Count inverse pyramids.

For the first pass, process rows from bottom to top.

For the second pass, process rows from top to bottom.

At each fertile cell, calculate the maximum supported height using the minimum DP value among the three required neighboring cells.

Then add `dp[r][c] - 1` to the answer.

The DP table is reset between the two passes because the dependency direction changes.

## Algorithm

### Pass 1: Normal Pyramids

1. Create a DP table of size `m x n`, initialized to zero.
2. Start from the last row and move upward.
3. For every cell:
   - If it is barren, leave its DP value as zero.
   - Otherwise, read the three DP values in the row below.
   - Treat out-of-bounds positions as zero.
   - Set the current DP value to one plus the minimum of those three values.
4. Add `dp[r][c] - 1` to the answer.

### Pass 2: Inverse Pyramids

1. Reset the DP table.
2. Start from the first row and move downward.
3. For every cell:
   - If it is barren, leave its DP value as zero.
   - Otherwise, read the three DP values in the row above.
   - Treat out-of-bounds positions as zero.
   - Set the current DP value to one plus the minimum of those three values.
4. Add `dp[r][c] - 1` to the answer.

5. Return the total answer.

## Pseudocode

```text
FUNCTION countPyramids(grid):

    m = number of rows
    n = number of columns
    answer = 0

    CREATE dp[m][n], initialized to 0

    // Normal pyramids: bottom to top
    FOR r from m - 1 DOWN TO 0:
        FOR c from 0 TO n - 1:

            IF grid[r][c] == 1:

                left   = dp[r + 1][c - 1], or 0 if outside
                middle = dp[r + 1][c],     or 0 if outside
                right  = dp[r + 1][c + 1], or 0 if outside

                dp[r][c] = 1 + MIN(left, middle, right)

                answer += dp[r][c] - 1

    RESET dp to all zeros

    // Inverse pyramids: top to bottom
    FOR r from 0 TO m - 1:
        FOR c from 0 TO n - 1:

            IF grid[r][c] == 1:

                left   = dp[r - 1][c - 1], or 0 if outside
                middle = dp[r - 1][c],     or 0 if outside
                right  = dp[r - 1][c + 1], or 0 if outside

                dp[r][c] = 1 + MIN(left, middle, right)

                answer += dp[r][c] - 1

    RETURN answer
```

---

## Normal Pyramid Dry Run

Consider Example 1:

```text
grid = [
    [0, 1, 1, 0],
    [1, 1, 1, 1]
]
```

We process from bottom to top.

### Step 1: Process the Last Row

The last row has no row below it.

Every fertile cell can form only a single-cell pyramid.

```text
DP:

0 0 0 0
1 1 1 1
```

The bottom row contributes zero because `dp - 1 = 0`.

### Step 2: Process Row 0, Column 1

The current cell is fertile.

The three cells below have DP values:

```text
left   = 1
middle = 1
right  = 1
```

Therefore:

\[
dp[0][1]=1+\min(1,1,1)=2
\]

Contribution:

\[
2-1=1
\]

### Step 3: Process Row 0, Column 2

The three cells below also have DP value `1`.

\[
dp[0][2]=1+\min(1,1,1)=2
\]

Contribution:

\[
2-1=1
\]

### Final DP Table

```text
0 2 2 0
1 1 1 1
```

Total normal pyramids:

\[
1+1=2
\]

There are no inverse pyramids in this example.

Final answer:

```text
2
```

---

## Inverse Pyramid Dry Run

Consider Example 2:

```text
grid = [
    [1, 1, 1],
    [1, 1, 1]
]
```

For inverse pyramids, process from top to bottom.

### Step 1: Process the First Row

There is no row above the first row.

Every fertile cell has DP value `1`.

```text
DP:

1 1 1
0 0 0
```

### Step 2: Process the Second Row

At the center cell, the three cells above are fertile and have DP value `1`.

\[
dp[1][1]=1+\min(1,1,1)=2
\]

Contribution:

\[
2-1=1
\]

The left and right cells cannot expand because their supporting positions would be outside the grid.

### Final DP Table

```text
1 1 1
0 2 0
```

Total inverse pyramids:

```text
1
```

Example 2 also contains one normal pyramid.

Therefore:

\[
1+1=2
\]

---

## Approach 1: Java

```java
class Solution {

    // Approach-1 (2D Dynamic Programming)
    // T.C: O(m * n)
    // S.C: O(m * n)

    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        // Normal pyramids: bottom to top.
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 0) {
                    continue;
                }

                int left = 0;
                int middle = 0;
                int right = 0;

                if (r + 1 < m) {
                    middle = dp[r + 1][c];

                    if (c > 0) {
                        left = dp[r + 1][c - 1];
                    }

                    if (c + 1 < n) {
                        right = dp[r + 1][c + 1];
                    }
                }

                dp[r][c] = 1 + Math.min(left,
                                Math.min(middle, right));

                ans += dp[r][c] - 1;
            }
        }

        // Reset DP for inverse pyramids.
        dp = new int[m][n];

        // Inverse pyramids: top to bottom.
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 0) {
                    continue;
                }

                int left = 0;
                int middle = 0;
                int right = 0;

                if (r > 0) {
                    middle = dp[r - 1][c];

                    if (c > 0) {
                        left = dp[r - 1][c - 1];
                    }

                    if (c + 1 < n) {
                        right = dp[r - 1][c + 1];
                    }
                }

                dp[r][c] = 1 + Math.min(left,
                                Math.min(middle, right));

                ans += dp[r][c] - 1;
            }
        }

        return ans;
    }
}
```

### Java Explanation

**1. Create the DP table**

```java
int[][] dp = new int[m][n];
```

Each cell stores the maximum pyramid height for the current direction.

**2. Process normal pyramids**

```java
for (int r = m - 1; r >= 0; r--)
```

We move from bottom to top because the recurrence depends on the row below.

**3. Check the current cell**

```java
if (grid[r][c] == 0) {
    continue;
}
```

A barren cell cannot be an apex.

**4. Read the supporting values**

```java
int left = 0;
int middle = 0;
int right = 0;
```

Out-of-bounds positions remain zero.

**5. Apply the recurrence**

```java
dp[r][c] = 1 + Math.min(left,
                Math.min(middle, right));
```

The minimum supporting height limits the current pyramid.

**6. Count valid heights**

```java
ans += dp[r][c] - 1;
```

Height one is excluded.

**7. Reset and process inverse pyramids**

```java
dp = new int[m][n];
```

The second pass uses the row above and processes from top to bottom.

---

## Approach 1: C++

```cpp
class Solution {
public:

    // Approach-1 (2D Dynamic Programming)
    // T.C: O(m * n)
    // S.C: O(m * n)

    int countPyramids(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();

        vector<vector<int>> dp(m, vector<int>(n, 0));

        int ans = 0;

        // Normal pyramids: bottom to top.
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 0) {
                    continue;
                }

                int left = 0;
                int middle = 0;
                int right = 0;

                if (r + 1 < m) {
                    middle = dp[r + 1][c];

                    if (c > 0) {
                        left = dp[r + 1][c - 1];
                    }

                    if (c + 1 < n) {
                        right = dp[r + 1][c + 1];
                    }
                }

                dp[r][c] = 1 + min({left, middle, right});

                ans += dp[r][c] - 1;
            }
        }

        // Reset DP for inverse pyramids.
        dp.assign(m, vector<int>(n, 0));

        // Inverse pyramids: top to bottom.
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 0) {
                    continue;
                }

                int left = 0;
                int middle = 0;
                int right = 0;

                if (r > 0) {
                    middle = dp[r - 1][c];

                    if (c > 0) {
                        left = dp[r - 1][c - 1];
                    }

                    if (c + 1 < n) {
                        right = dp[r - 1][c + 1];
                    }
                }

                dp[r][c] = 1 + min({left, middle, right});

                ans += dp[r][c] - 1;
            }
        }

        return ans;
    }
};
```

---

## Approach 1: Python

```python
class Solution:

    # Approach-1 (2D Dynamic Programming)
    # T.C: O(m * n)
    # S.C: O(m * n)

    def countPyramids(self, grid: list[list[int]]) -> int:
        m = len(grid)
        n = len(grid[0])

        dp = [[0] * n for _ in range(m)]
        ans = 0

        # Normal pyramids: bottom to top.
        for r in range(m - 1, -1, -1):
            for c in range(n):

                if grid[r][c] == 0:
                    continue

                left = dp[r + 1][c - 1] if r + 1 < m and c > 0 else 0
                middle = dp[r + 1][c] if r + 1 < m else 0
                right = dp[r + 1][c + 1] if r + 1 < m and c + 1 < n else 0

                dp[r][c] = 1 + min(left, middle, right)

                ans += dp[r][c] - 1

        # Reset DP for inverse pyramids.
        dp = [[0] * n for _ in range(m)]

        # Inverse pyramids: top to bottom.
        for r in range(m):
            for c in range(n):

                if grid[r][c] == 0:
                    continue

                left = dp[r - 1][c - 1] if r > 0 and c > 0 else 0
                middle = dp[r - 1][c] if r > 0 else 0
                right = dp[r - 1][c + 1] if r > 0 and c + 1 < n else 0

                dp[r][c] = 1 + min(left, middle, right)

                ans += dp[r][c] - 1

        return ans
```

---

## Approach 1: Complexity

Let `m` be the number of rows and `n` be the number of columns.

### Time Complexity: O(m * n)

We perform two complete passes:

\[
O(mn)+O(mn)=O(mn)
\]

Each cell performs a constant number of operations.

### Space Complexity: O(m * n)

The DP table stores one integer for every grid cell.

\[
S(n)=O(mn)
\]

The input grid is not modified.

---

# Approach 2: Space-Optimized Dynamic Programming

## Intuition

In Approach 1, when processing a row, we only need DP values from one neighboring row.

For normal pyramids, we need the row immediately below.

For inverse pyramids, we need the row immediately above.

We do not need to store all DP rows.

We can replace the complete two-dimensional table with two one-dimensional arrays:

- `prev`: DP values from the already processed neighboring row.
- `curr`: DP values for the current row.

After processing a row, assign the current row as the previous row.

This reduces auxiliary space from `O(m * n)` to `O(n)`.

## Why Rolling DP Works

For normal pyramids:

\[
dp[r][c]=1+\min(dp[r+1][c-1],dp[r+1][c],dp[r+1][c+1])
\]

Only the next row is required.

Once the current row is calculated, older rows are no longer needed.

For inverse pyramids, only the previous row is required:

\[
dp[r][c]=1+\min(dp[r-1][c-1],dp[r-1][c],dp[r-1][c+1])
\]

Therefore, two arrays are sufficient for both directional passes.

## Rolling Array Meaning

| Array | Meaning |
|---|---|
| `prev[c]` | DP value at column `c` in the already processed neighboring row |
| `curr[c]` | DP value at column `c` in the current row |

For normal pyramids:

- Process bottom to top.
- `prev` represents the row below.

For inverse pyramids:

- Process top to bottom.
- `prev` represents the row above.

## Algorithm

### Normal Pyramids

1. Initialize `prev` with `n` zeroes.
2. Process rows from bottom to top.
3. Create a zero-initialized `curr` array for each row.
4. For every fertile cell:
   - Read `prev[c-1]`, `prev[c]`, and `prev[c+1]`.
   - Use zero for out-of-bounds columns.
   - Set `curr[c] = 1 + min(left, middle, right)`.
   - Add `curr[c] - 1` to the answer.
5. Assign `prev = curr`.

### Inverse Pyramids

1. Reset `prev` to `n` zeroes.
2. Process rows from top to bottom.
3. Create a zero-initialized `curr` array for each row.
4. For every fertile cell:
   - Read the three values from `prev`.
   - Use zero for out-of-bounds columns.
   - Calculate the current DP value.
   - Add `curr[c] - 1` to the answer.
5. Assign `prev = curr`.
6. Return the total answer.

---

## Rolling Array Dry Run

Consider:

```text
grid = [
    [0, 1, 1, 0],
    [1, 1, 1, 1]
]
```

### Normal Pyramid Pass

Initially:

```text
prev = [0, 0, 0, 0]
```

Process the bottom row:

```text
curr = [1, 1, 1, 1]
```

No valid pyramid is formed at this row because every DP value is one.

After the row:

```text
prev = [1, 1, 1, 1]
```

Process the top row:

```text
grid row = [0, 1, 1, 0]
```

For column `1`:

```text
left   = prev[0] = 1
middle = prev[1] = 1
right  = prev[2] = 1

curr[1] = 1 + min(1, 1, 1)
        = 2
```

For column `2`:

```text
left   = prev[1] = 1
middle = prev[2] = 1
right  = prev[3] = 1

curr[2] = 1 + min(1, 1, 1)
        = 2
```

Current row:

```text
curr = [0, 2, 2, 0]
```

Contribution:

```text
(2 - 1) + (2 - 1) = 2
```

Normal pyramid count:

```text
2
```

### Inverse Pyramid Pass

Reset:

```text
prev = [0, 0, 0, 0]
```

Process the top row:

```text
curr = [0, 1, 1, 0]
```

Then process the bottom row.

No cell has three valid supporting positions above it, so no inverse pyramid is counted.

Inverse pyramid count:

```text
0
```

Final answer:

```text
2
```

---

## Approach 2: Java

```java
class Solution {

    // Approach-2 (Space-Optimized DP - Rolling Arrays)
    // T.C: O(m * n)
    // S.C: O(n)

    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;

        // Normal pyramids: bottom to top.
        int[] prev = new int[n];

        for (int r = m - 1; r >= 0; r--) {
            int[] curr = new int[n];

            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                int left = c > 0 ? prev[c - 1] : 0;
                int middle = prev[c];
                int right = c + 1 < n ? prev[c + 1] : 0;

                curr[c] = 1 + Math.min(left,
                                Math.min(middle, right));

                ans += curr[c] - 1;
            }

            prev = curr;
        }

        // Inverse pyramids: top to bottom.
        prev = new int[n];

        for (int r = 0; r < m; r++) {
            int[] curr = new int[n];

            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                int left = c > 0 ? prev[c - 1] : 0;
                int middle = prev[c];
                int right = c + 1 < n ? prev[c + 1] : 0;

                curr[c] = 1 + Math.min(left,
                                Math.min(middle, right));

                ans += curr[c] - 1;
            }

            prev = curr;
        }

        return ans;
    }
}
```

---

## Approach 2: C++

```cpp
class Solution {
public:

    // Approach-2 (Space-Optimized DP - Rolling Arrays)
    // T.C: O(m * n)
    // S.C: O(n)

    int countPyramids(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();

        int ans = 0;

        // Normal pyramids: bottom to top.
        vector<int> prev(n, 0);

        for (int r = m - 1; r >= 0; r--) {
            vector<int> curr(n, 0);

            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                int left = c > 0 ? prev[c - 1] : 0;
                int middle = prev[c];
                int right = c + 1 < n ? prev[c + 1] : 0;

                curr[c] = 1 + min({left, middle, right});

                ans += curr[c] - 1;
            }

            prev.swap(curr);
        }

        // Inverse pyramids: top to bottom.
        prev.assign(n, 0);

        for (int r = 0; r < m; r++) {
            vector<int> curr(n, 0);

            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                int left = c > 0 ? prev[c - 1] : 0;
                int middle = prev[c];
                int right = c + 1 < n ? prev[c + 1] : 0;

                curr[c] = 1 + min({left, middle, right});

                ans += curr[c] - 1;
            }

            prev.swap(curr);
        }

        return ans;
    }
};
```

---

## Approach 2: Python

```python
class Solution:

    # Approach-2 (Space-Optimized DP - Rolling Arrays)
    # T.C: O(m * n)
    # S.C: O(n)

    def countPyramids(self, grid: list[list[int]]) -> int:
        m = len(grid)
        n = len(grid[0])

        ans = 0

        # Normal pyramids: bottom to top.
        prev = [0] * n

        for r in range(m - 1, -1, -1):
            curr = [0] * n

            for c in range(n):
                if grid[r][c] == 0:
                    continue

                left = prev[c - 1] if c > 0 else 0
                middle = prev[c]
                right = prev[c + 1] if c + 1 < n else 0

                curr[c] = 1 + min(left, middle, right)

                ans += curr[c] - 1

            prev = curr

        # Inverse pyramids: top to bottom.
        prev = [0] * n

        for r in range(m):
            curr = [0] * n

            for c in range(n):
                if grid[r][c] == 0:
                    continue

                left = prev[c - 1] if c > 0 else 0
                middle = prev[c]
                right = prev[c + 1] if c + 1 < n else 0

                curr[c] = 1 + min(left, middle, right)

                ans += curr[c] - 1

            prev = curr

        return ans
```

---

## Approach 2: Complexity

Let `m` be the number of rows and `n` be the number of columns.

### Time Complexity: O(m * n)

Every cell is processed once for normal pyramids and once for inverse pyramids.

\[
O(mn)+O(mn)=O(mn)
\]

### Space Complexity: O(n)

We maintain two arrays of length `n`:

- `prev`
- `curr`

Therefore:

\[
S(n)=O(n)
\]

The original grid is not modified.

---

## Complete Example Walkthrough

Consider Example 2:

```text
grid = [
    [1, 1, 1],
    [1, 1, 1]
]
```

### Normal Pyramid

The center cell of the first row is the apex.

```text
    1
  1 1 1
```

Its DP value is:

```text
dp[0][1] = 2
```

Its contribution is:

```text
2 - 1 = 1
```

Normal pyramid count:

```text
1
```

### Inverse Pyramid

The center cell of the last row is the bottom apex.

```text
  1 1 1
    1
```

Its DP value is:

```text
dp[1][1] = 2
```

Its contribution is:

```text
2 - 1 = 1
```

Inverse pyramid count:

```text
1
```

### Final Answer

```text
Normal pyramids  = 1
Inverse pyramids = 1

Total = 1 + 1 = 2
```

---

## Visual DP Interpretation

For normal pyramids, the current cell depends on three cells below:

```text
          (r, c)
          / | \
         /  |  \
        /   |   \
 (r+1,c-1) (r+1,c) (r+1,c+1)
```

For inverse pyramids, the current cell depends on three cells above:

```text
 (r-1,c-1) (r-1,c) (r-1,c+1)
        \    |    /
         \   |   /
          (r, c)
```

### Why Is the Minimum Used?

Suppose the three supporting values are:

```text
left   = 3
middle = 2
right  = 4
```

The current cell can only extend as far as the weakest supporting direction.

Therefore:

```text
current = 1 + min(3, 2, 4)
        = 3
```

If even one supporting direction cannot extend far enough, the larger pyramid cannot exist.

---

## Why Add dp - 1?

Suppose:

```text
dp[r][c] = 4
```

The possible heights are:

| Height | Valid? |
|---:|---|
| 1 | No — single cell |
| 2 | Yes |
| 3 | Yes |
| 4 | Yes |

There are three valid structures:

\[
4-1=3
\]

If:

```text
dp[r][c] = 1
```

The cell forms only a single-cell structure.

Its contribution is zero.

We add `dp - 1` only for fertile cells, so a barren cell never contributes a negative value.

---

## Correctness Proof

We prove that the algorithm counts every valid normal and inverse pyramid exactly once.

### Lemma 1: Normal Pyramid DP Computes the Maximum Valid Height

For a fertile cell `(r, c)`, a downward pyramid of height greater than one can exist only if the three cells directly below it can each support the required smaller pyramid.

The recurrence is:

\[
dp[r][c]=1+\min(dp[r+1][c-1],dp[r+1][c],dp[r+1][c+1])
\]

The minimum ensures that all three supporting directions can support the same number of levels.

If the current cell is barren, no pyramid can have that cell as its apex, so its DP value is zero.

Rows are processed from bottom to top, so all three supporting DP values are already known.

Thus, the recurrence computes the maximum valid downward pyramid height at every cell.

### Lemma 2: `dp - 1` Counts All Normal Pyramids at One Apex

Suppose the maximum height at a fertile cell is `h`.

Every height from `2` through `h` is valid because it uses a subset of the cells of the maximum pyramid.

The number of valid heights is:

\[
h-1
\]

Therefore, adding `dp[r][c] - 1` counts all normal pyramids with that cell as their apex.

### Lemma 3: The Inverse Pyramid Pass Is Correct

An inverse pyramid is the vertical reflection of a normal pyramid.

Its current cell depends on the three cells directly above it.

The recurrence is:

\[
dp[r][c]=1+\min(dp[r-1][c-1],dp[r-1][c],dp[r-1][c+1])
\]

Processing rows from top to bottom ensures that all required DP values are already known.

The same height argument applies, so adding `dp - 1` counts all inverse pyramids with that cell as their bottom apex.

### Theorem: The Algorithm Returns the Total Number of Valid Plots

Every normal pyramid has exactly one top apex.

The first pass counts all valid normal pyramids once by their top apex and height.

Every inverse pyramid has exactly one bottom apex.

The second pass counts all valid inverse pyramids once by their bottom apex and height.

The two passes count opposite orientations, as required.

Therefore, their sum is exactly the total number of valid pyramidal and inverse pyramidal plots.

---

## Edge Cases

### 1. Single Barren Cell

Input:

```text
grid = [[0]]
```

Output:

```text
0
```

No fertile cell exists.

### 2. Single Fertile Cell

Input:

```text
grid = [[1]]
```

Output:

```text
0
```

A single cell is not a valid pyramid.

### 3. One Row

Input:

```text
grid = [[1,1,1,1,1]]
```

Output:

```text
0
```

There is no second row for vertical expansion.

### 4. One Column

Input:

```text
grid = [[1],
        [1],
        [1]]
```

Output:

```text
0
```

A pyramid requires three cells in its wider row.

### 5. All Zeros

Input:

```text
grid = [[0,0,0],
        [0,0,0],
        [0,0,0]]
```

Output:

```text
0
```

### 6. All Ones: 2 x 3

Input:

```text
grid = [[1,1,1],
        [1,1,1]]
```

Output:

```text
2
```

There is one normal pyramid and one inverse pyramid.

### 7. All Ones: 3 x 3

Input:

```text
grid = [[1,1,1],
        [1,1,1],
        [1,1,1]]
```

Output:

```text
4
```

There are two downward pyramids, with apexes at the center cells of rows `0` and `1`. There are also two inverse pyramids, with bottom apexes at the center cells of rows `1` and `2`.

### 8. Barren Cell Blocks Expansion

Input:

```text
grid = [[1,1,1],
        [1,0,1],
        [1,1,1]]
```

Output:

```text
0
```

The central barren cell blocks the required supporting structure.

---

## Test Cases

| Test | Input | Expected Output | Purpose |
|---:|---|---:|---|
| 1 | `[[0,1,1,0],[1,1,1,1]]` | 2 | Basic downward pyramids |
| 2 | `[[1,1,1],[1,1,1]]` | 2 | Both orientations |
| 3 | `[[1,1,1,1,0],[1,1,1,1,1],[1,1,1,1,1],[0,1,0,0,1]]` | 13 | Complex overlapping structures |
| 4 | `[[0]]` | 0 | Single barren cell |
| 5 | `[[1]]` | 0 | Single fertile cell |
| 6 | `[[1,1,1,1]]` | 0 | Single row |
| 7 | `[[1],[1],[1]]` | 0 | Single column |
| 8 | `[[0,0,0],[0,0,0]]` | 0 | All barren |
| 9 | `[[1,1,1],[1,1,1],[1,1,1]]` | 4 | Dense small grid |
| 10 | `[[1,0,1],[1,1,1],[1,1,1]]` | 2 | Broken upper support |
| 11 | `[[1,1,1],[0,1,0],[1,1,1]]` | 2 | Separate downward and inverse pyramids around the center row |

---

## Common Mistakes

### Mistake 1: Counting Single Cells

Incorrect:

```java
ans += dp[r][c];
```

The DP value includes height one.

Correct:

```java
ans += dp[r][c] - 1;
```

### Mistake 2: Using the Wrong Traversal Direction

For normal pyramids, the current row depends on the row below.

Process bottom to top.

For inverse pyramids, the current row depends on the row above.

Process top to bottom.

### Mistake 3: Using Maximum Instead of Minimum

Incorrect:

```java
dp[r][c] = 1 + Math.max(left, Math.max(middle, right));
```

A pyramid requires all three supporting directions.

Correct:

```java
dp[r][c] = 1 + Math.min(left, Math.min(middle, right));
```

### Mistake 4: Ignoring Out-of-Bounds Positions

Cells outside the grid are barren.

Their DP value must be zero.

Never access invalid indices.

### Mistake 5: Counting Only Normal Pyramids

The problem asks for both orientations.

Two directional passes are required.

### Mistake 6: Reusing DP Values Without Resetting

The meaning of the DP state changes between the two passes.

Use a fresh DP table or fresh rolling arrays for the inverse pass.

### Mistake 7: Checking Only the Center Cell

A fertile apex is not enough.

All three supporting positions must have sufficient DP height.

### Mistake 8: Updating a Rolling Array In Place

The current row must be calculated from the previous row.

If we overwrite `prev` while traversing columns, later cells may read values from the current row instead of the required neighboring row.

Use separate `prev` and `curr` arrays.

### Mistake 9: Counting the Same Orientation Twice

The first pass counts downward pyramids.

The second pass counts upward pyramids.

Their dependency directions must be opposite.

---

## Approach Comparison

| Feature | Approach 1: 2D DP | Approach 2: Rolling DP |
|---|---|---|
| Technique | Full DP table | Two one-dimensional arrays |
| Normal pyramids | Bottom to top | Bottom to top |
| Inverse pyramids | Top to bottom | Top to bottom |
| Time Complexity | O(m * n) | O(m * n) |
| Auxiliary Space | O(m * n) | O(n) |
| Original Grid | Unchanged | Unchanged |
| Implementation | Easier to visualize | More space-efficient |
| Best Use | Learning the recurrence | Optimized submission |

### Which Approach Should We Choose?

**Approach 1** is easier to understand because every DP value is stored.

**Approach 2** is more space-efficient because it stores only the previous and current rows.

Both have the same optimal time complexity.

---

## Interview Explanation

A concise interview explanation:

> I use dynamic programming to calculate the maximum height of a pyramid at every fertile cell. For a normal pyramid, the current cell depends on the three cells directly below it, so I process the grid from bottom to top. The transition is one plus the minimum of those three DP values. For an inverse pyramid, I process from top to bottom and use the three cells above. If a cell's maximum height is `h`, it contributes `h - 1` valid pyramids because a single cell does not count. I perform both passes and add their contributions. This takes O(m*n) time. By keeping only the previous and current DP rows, I reduce auxiliary space to O(n).

### Short Interview Version

1. Count downward pyramids with bottom-up DP.
2. Count upward pyramids with top-down DP.
3. At each fertile cell, use one plus the minimum of three supporting DP values.
4. Add `dp - 1` because height one is invalid.
5. Use rolling arrays to optimize memory.

### Complexity to State

```text
Time Complexity:  O(m * n)
Space Complexity: O(n) with rolling arrays
```

---

## Follow-Up Questions

### 1. Why do we need two passes?

A normal pyramid expands downward, while an inverse pyramid expands upward. Their DP dependencies are in opposite directions.

### 2. Why is the minimum of three neighboring values used?

All three supporting positions must be able to support the same height. The smallest value is the limiting factor.

### 3. Why do we add `dp - 1`?

A DP value of `h` represents all heights from one through `h`. Height one is not valid, so the number of valid pyramids is `h - 1`.

### 4. Why do we process normal pyramids from bottom to top?

The recurrence depends on the row below, which must already be calculated.

### 5. Why do we process inverse pyramids from top to bottom?

The recurrence depends on the row above, which must already be calculated.

### 6. Can we solve this with O(n) space?

Yes. The recurrence only depends on one adjacent row, so two rolling arrays are sufficient.

### 7. Can we modify the original grid to store DP values?

It is possible to use the grid as storage for one directional pass, but the second pass still needs the original binary values. A separate representation or restoration would be required. Rolling arrays are simpler and preserve the input.

### 8. What happens at the grid boundary?

Any supporting position outside the grid is treated as barren, so its DP value is zero.

### 9. Can a cell contribute more than one pyramid?

Yes. If its maximum valid height is `h`, it contributes `h - 1` pyramids of different heights.

### 10. Is this a greedy problem?

No. It is a dynamic programming problem because each cell reuses the maximum heights computed for neighboring cells.

### 11. Does the order of columns matter?

No. The current row depends only on the previous row, not on other values in the current row.

### 12. Why are separate current and previous arrays needed?

They prevent current-row updates from interfering with values that still need to be read from the previous row.

---

## Related Concepts

### 1. Dynamic Programming on Grids

The answer at a cell is computed using previously calculated neighboring states.

### 2. Bottom-Up DP

Normal pyramids are processed from the bottom row toward the top.

### 3. Top-Down Traversal

Inverse pyramids are processed from the top row toward the bottom.

### 4. Rolling Array Optimization

Only the previous row and current row are retained.

### 5. Matrix Traversal

The grid is traversed row by row.

### 6. Minimum-Based State Transition

The smallest supporting DP value determines the maximum structure height.

### 7. Counting by Maximum Height

One DP state can represent several valid structures, allowing us to count them without explicitly generating every pyramid.

---

## Complexity Summary

Let:

- `m` = number of rows.
- `n` = number of columns.

| Approach | Time Complexity | Auxiliary Space | Notes |
|---|---:|---:|---|
| Brute Force | Higher than O(m*n) | O(1) | Rechecks many cells |
| Two-Dimensional DP | O(m*n) | O(m*n) | Easy to understand |
| Rolling Array DP | O(m*n) | O(n) | Space optimized |

### Optimal Complexity

\[
\boxed{\text{Time Complexity: }O(mn)}
\]

\[
\boxed{\text{Auxiliary Space: }O(n)}
\]

The rolling-array solution processes every cell a constant number of times and stores only two rows of DP values.

---

## Recommended Solution

<badge>Recommended</badge>

**Approach 2: Space-Optimized Dynamic Programming**

Why?

- It processes every cell only twice.
- It counts both pyramid orientations.
- It avoids repeated scanning of pyramid regions.
- It uses only two one-dimensional arrays.
- It achieves O(m*n) time and O(n) auxiliary space.

### Recommended Java Code

```java
class Solution {

    // Approach-2 (Space-Optimized DP - Rolling Arrays)
    // T.C: O(m * n)
    // S.C: O(n)

    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;

        // Normal pyramids: bottom to top.
        int[] prev = new int[n];

        for (int r = m - 1; r >= 0; r--) {
            int[] curr = new int[n];

            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                int left = c > 0 ? prev[c - 1] : 0;
                int middle = prev[c];
                int right = c + 1 < n ? prev[c + 1] : 0;

                curr[c] = 1 + Math.min(left,
                                Math.min(middle, right));

                ans += curr[c] - 1;
            }

            prev = curr;
        }

        // Inverse pyramids: top to bottom.
        prev = new int[n];

        for (int r = 0; r < m; r++) {
            int[] curr = new int[n];

            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                int left = c > 0 ? prev[c - 1] : 0;
                int middle = prev[c];
                int right = c + 1 < n ? prev[c + 1] : 0;

                curr[c] = 1 + Math.min(left,
                                Math.min(middle, right));

                ans += curr[c] - 1;
            }

            prev = curr;
        }

        return ans;
    }
}
```

---

## Key Takeaways

- The problem asks us to count both normal and inverse pyramids.
- A valid pyramid must contain at least two rows.
- Normal pyramids depend on the row below.
- Inverse pyramids depend on the row above.
- The DP transition uses the minimum of three neighboring values.
- Every fertile cell contributes `dp - 1` valid structures.
- Two directional passes are sufficient.
- Rolling arrays reduce space from O(m*n) to O(n).
- The optimal solution runs in **O(m*n) time and O(n) auxiliary space**.

---

## Final Verdict

| Category | Result |
|---|---|
| Best Approach | Space-Optimized Dynamic Programming |
| Main Technique | Grid DP + Rolling Arrays |
| Time Complexity | O(m * n) |
| Auxiliary Space | O(n) |
| Difficulty | Hard |

**Core Formula — Normal Pyramid:**

\[
dp[r][c]=1+\min(dp[r+1][c-1],dp[r+1][c],dp[r+1][c+1])
\]

**Core Formula — Inverse Pyramid:**

\[
dp[r][c]=1+\min(dp[r-1][c-1],dp[r-1][c],dp[r-1][c+1])
\]

**Contribution of Each Fertile Cell:**

\[
\boxed{dp[r][c]-1}
\]

**Problem:** [2088. Count Fertile Pyramids in a Land](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/)

---

## Reference

- [Official LeetCode Problem](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/)
- [LeetCode Hints and Editorial](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/editorial/)
