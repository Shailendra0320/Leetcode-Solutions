# 3568. Minimum Moves to Clean the Classroom

[![LeetCode](https://img.shields.io/badge/LeetCode-3568-orange?logo=leetcode)](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/)
[![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/)
[![Topic](https://img.shields.io/badge/Topic-BFS%20%7C%20Bitmask%20%7C%20Grid-blue)](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## 1. Problem Overview

You are given an `m x n` grid called `classroom`. Each cell contains one of the following characters:

| Character | Meaning |
|---|---|
| `S` | Starting position of the student |
| `L` | Litter that must be collected |
| `R` | Reset area that restores energy to its maximum |
| `X` | Obstacle that cannot be crossed |
| `.` | Empty cell |

You are also given an integer `energy`, representing the student's maximum energy capacity.

The student starts at `S` with full energy. Moving to an adjacent cell (up, down, left, or right) costs one unit of energy.

When the student enters a reset cell `R`, their energy is restored to the maximum capacity. A reset cell can be used any number of times.

Return the **minimum number of moves required to collect all litter**. If collecting all litter is impossible, return `-1`.

**Problem link:** [LeetCode 3568 — Minimum Moves to Clean the Classroom](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/)

**Difficulty:** Medium

**Primary topics:** Breadth-First Search, Bitmask, Grid, State-Space Search, Shortest Path, Pruning.

---

## 2. Important Rules

1. The student starts at the unique `S` cell with `energy` units.
2. A move can be made only to one of the four adjacent cells.
3. Every move costs exactly one unit of energy.
4. Cells containing `X` are blocked.
5. Entering an `L` cell collects that litter permanently.
6. Entering an `R` cell restores energy to the maximum value.
7. Reset cells may be visited repeatedly.
8. The task is complete when every `L` cell has been collected.
9. If no valid route collects all litter, return `-1`.

**Important energy detail:** If a move reduces energy to zero on a non-reset cell, the student cannot make another move from there. However, litter on that cell is collected as part of the move, so completion must be checked even if the remaining energy is zero.

---

## 3. Examples

### Example 1

**Input**
```text
classroom = ["S.", "XL"]
energy = 2
```

**Output**
```text
2
```

**Explanation**

- The student starts at `(0, 0)` with 2 units of energy.
- Move 1: `(0, 0)` → `(0, 1)`, leaving 1 unit of energy.
- Move 2: `(0, 1)` → `(1, 1)` and collects the litter.

The obstacle at `(1, 0)` prevents moving directly downward.

### Example 2

**Input**
```text
classroom = ["LS", "RL"]
energy = 4
```

**Output**
```text
3
```

**Explanation**

- The student starts at `(0, 1)` with 4 units of energy.
- Move 1: `(0, 1)` → `(0, 0)` and collects the first litter.
- Move 2: `(0, 0)` → `(1, 0)`, entering `R` and restoring energy to 4.
- Move 3: `(1, 0)` → `(1, 1)` and collects the second litter.

### Example 3

**Input**
```text
classroom = ["L.S", "RXL"]
energy = 3
```

**Output**
```text
-1
```

**Explanation**

No valid path collects all litter because the obstacles and energy restrictions prevent reaching every litter cell.

---

## 4. Constraints

- `1 <= m == classroom.length <= 20`
- `1 <= n == classroom[i].length <= 20`
- `classroom[i][j]` is one of `'S'`, `'L'`, `'R'`, `'X'`, or `'.'`.
- `1 <= energy <= 50`
- Exactly one starting cell `S` exists.
- There are at most 10 litter cells `L`.

### Why these constraints matter

There can be up to `20 * 20 = 400` grid cells, but at most 10 litter cells.

The small litter count makes bitmasking practical:

\[
2^{10} = 1024
\]

A bitmask can represent every possible combination of collected litter.

---

## 5. Core Observations

### 5.1 Ordinary grid BFS is not sufficient

In a normal grid shortest-path problem, the current position is enough to identify a state.

Here, reaching the same cell can represent different situations:

- The student may have collected different litter.
- The student may have different remaining energy.

Therefore, the state must contain more information than just `(row, column)`.

A complete BFS state is:

\[
(row,\ col,\ energyLeft,\ mask)
\]

### 5.2 BFS guarantees the minimum number of moves

Every move costs exactly one step.

BFS explores states in non-decreasing order of distance:

- First all states reachable in 0 moves.
- Then all states reachable in 1 move.
- Then all states reachable in 2 moves.
- And so on.

Therefore, the first state in which all litter has been collected gives the minimum number of moves.

### 5.3 Use bitmasking to track collected litter

Assign every litter cell a unique ID from `0` to `L - 1`, where `L` is the number of litter cells.

For each litter ID `id`, its bit is:

\[
1 << id
\]

When the student enters a litter cell, mark it as collected:

\[
mask = mask \;|\; (1 << id)
\]

All litter is collected when:

\[
mask = (1 << L) - 1
\]

For `L = 3`, the target mask is:

```text
111 (binary) = 7
```

### 5.4 Energy changes depend on the destination cell

When moving from the current cell to a neighboring cell:

- If the destination is `R`, next energy becomes the maximum `energy`.
- Otherwise, next energy becomes `currentEnergy - 1`.

The move itself always counts as one move, including a move onto a reset cell.

### 5.5 A state must remember energy

The same `(row, col, mask)` can be reached with different energy values.

For example:

```text
State A: (2, 3, mask = 011, energy = 1)
State B: (2, 3, mask = 011, energy = 5)
```

State B is more useful because the student has the same position and has collected the same litter, but has more energy available.

This observation leads to the optimized BFS approach.

---

## 6. Bitmask Illustration

Suppose there are three litter cells:

```text
Litter ID:       0    1    2
Bit position:    0    1    2
```

| Collected litter | Binary mask | Decimal mask |
|---|---:|---:|
| None | `000` | 0 |
| Litter 0 | `001` | 1 |
| Litter 1 | `010` | 2 |
| Litter 2 | `100` | 4 |
| 0 and 1 | `011` | 3 |
| 0 and 2 | `101` | 5 |
| 1 and 2 | `110` | 6 |
| All | `111` | 7 |

The target mask is:

\[
targetMask = (1 << L) - 1
\]

When `mask == targetMask`, every litter item has been collected.

---

## 7. Approach 1 — BFS with Complete State Tracking

<details>
<summary><strong>Intuition</strong></summary>

Use BFS over the complete state `(row, col, remainingEnergy, collectedMask)`.

Two visits to the same cell are considered different if their energy or collected-litter mask differs.

A four-dimensional visited structure records whether a complete state has already been explored. This prevents repeated processing of the exact same situation.

Because BFS explores one move at a time, the first state with the target mask is guaranteed to use the minimum number of moves.
</details>

### 7.1 Algorithm

1. Scan the grid:
   - Find the starting coordinates `S`.
   - Assign a unique ID to each `L` cell.
2. If there are no litter cells, return `0`.
3. Set:
   - `targetMask = (1 << litterCount) - 1`
   - Initial mask to `0`.
   - Initial energy to `energy`.
4. Add the initial state `(startRow, startCol, energy, 0, 0)` to the BFS queue. The last value represents the number of moves.
5. While the queue is not empty:
   - Remove the front state.
   - If its mask equals `targetMask`, return its move count.
   - If its remaining energy is zero, do not expand it.
   - Explore the four neighboring cells.
   - Skip out-of-bounds cells and obstacles.
   - Update energy based on the destination cell.
   - Update the mask if the destination is litter.
   - If the resulting complete state has not been visited, mark it and enqueue it.
6. If the queue becomes empty, return `-1`.

### 7.2 State Definition

\[
State = (r,\ c,\ e,\ mask,\ steps)
\]

| Field | Meaning |
|---|---|
| `r` | Current row |
| `c` | Current column |
| `e` | Remaining energy |
| `mask` | Collected litter bitmask |
| `steps` | Moves made so far |

### 7.3 BFS Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Scan grid: find S and assign IDs to L cells]
    B --> C{Any litter?}
    C -- No --> D[Return 0]
    C -- Yes --> E[Initialize queue and visited states]
    E --> F{Queue empty?}
    F -- Yes --> G[Return -1]
    F -- No --> H[Pop front BFS state]
    H --> I{All litter collected?}
    I -- Yes --> J[Return steps]
    I -- No --> K{Energy equals zero?}
    K -- Yes --> F
    K -- No --> L[Explore four neighboring cells]
    L --> M{Neighbor valid and not X?}
    M -- No --> L
    M -- Yes --> N[Update energy and litter mask]
    N --> O{Complete state already visited?}
    O -- Yes --> L
    O -- No --> P[Mark visited and enqueue with steps + 1]
    P --> L
```

### 7.4 Java — Complete-State BFS

```java
import java.util.*;

class Solution {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int[][] litterId = new int[m][n];
        for (int[] row : litterId) {
            Arrays.fill(row, -1);
        }

        int startRow = 0;
        int startCol = 0;
        int litterCount = 0;

        // Find the start and assign IDs to litter cells.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = classroom[i].charAt(j);

                if (ch == 'S') {
                    startRow = i;
                    startCol = j;
                } else if (ch == 'L') {
                    litterId[i][j] = litterCount++;
                }
            }
        }

        if (litterCount == 0) {
            return 0;
        }

        int targetMask = (1 << litterCount) - 1;

        // visited[row][col][remainingEnergy][mask]
        boolean[][][][] visited =
            new boolean[m][n][energy + 1][1 << litterCount];

        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[] {startRow, startCol, energy, 0, 0});
        visited[startRow][startCol][energy][0] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            int[] state = queue.poll();

            int r = state[0];
            int c = state[1];
            int remainingEnergy = state[2];
            int mask = state[3];
            int steps = state[4];

            if (mask == targetMask) {
                return steps;
            }

            if (remainingEnergy == 0) {
                continue;
            }

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                char nextCell = classroom[nr].charAt(nc);

                if (nextCell == 'X') {
                    continue;
                }

                int nextEnergy =
                    (nextCell == 'R') ? energy : remainingEnergy - 1;

                int nextMask = mask;

                if (nextCell == 'L') {
                    nextMask |= (1 << litterId[nr][nc]);
                }

                if (!visited[nr][nc][nextEnergy][nextMask]) {
                    visited[nr][nc][nextEnergy][nextMask] = true;

                    queue.offer(new int[] {
                        nr, nc, nextEnergy, nextMask, steps + 1
                    });
                }
            }
        }

        return -1;
    }
}
```

### 7.5 C++ — Complete-State BFS

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    int minMoves(vector<string>& classroom, int energy) {
        int m = classroom.size();
        int n = classroom[0].size();

        vector<vector<int>> litterId(m, vector<int>(n, -1));

        int startRow = 0;
        int startCol = 0;
        int litterCount = 0;

        // Find the start and assign IDs to litter cells.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (classroom[i][j] == 'S') {
                    startRow = i;
                    startCol = j;
                } else if (classroom[i][j] == 'L') {
                    litterId[i][j] = litterCount++;
                }
            }
        }

        if (litterCount == 0) {
            return 0;
        }

        int targetMask = (1 << litterCount) - 1;

        // visited[row][col][remainingEnergy][mask]
        vector<vector<vector<vector<bool>>>> visited(
            m,
            vector<vector<vector<bool>>>(
                n,
                vector<vector<bool>>(
                    energy + 1,
                    vector<bool>(1 << litterCount, false)
                )
            )
        );

        // State: {row, col, remainingEnergy, mask, steps}
        queue<array<int, 5>> q;

        q.push({startRow, startCol, energy, 0, 0});
        visited[startRow][startCol][energy][0] = true;

        int dr[] = {-1, 1, 0, 0};
        int dc[] = {0, 0, -1, 1};

        while (!q.empty()) {
            auto [r, c, remainingEnergy, mask, steps] = q.front();
            q.pop();

            if (mask == targetMask) {
                return steps;
            }

            if (remainingEnergy == 0) {
                continue;
            }

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                char nextCell = classroom[nr][nc];

                if (nextCell == 'X') {
                    continue;
                }

                int nextEnergy =
                    (nextCell == 'R') ? energy : remainingEnergy - 1;

                int nextMask = mask;

                if (nextCell == 'L') {
                    nextMask |= (1 << litterId[nr][nc]);
                }

                if (!visited[nr][nc][nextEnergy][nextMask]) {
                    visited[nr][nc][nextEnergy][nextMask] = true;

                    q.push({
                        nr, nc, nextEnergy, nextMask, steps + 1
                    });
                }
            }
        }

        return -1;
    }
};
```

### 7.6 Python — Complete-State BFS

```python
from collections import deque
from typing import List

class Solution:
    def minMoves(self, classroom: List[str], energy: int) -> int:
        m, n = len(classroom), len(classroom[0])

        litter_id = [[-1] * n for _ in range(m)]

        start_row = start_col = 0
        litter_count = 0

        # Find the start and assign IDs to litter cells.
        for i in range(m):
            for j in range(n):
                if classroom[i][j] == "S":
                    start_row, start_col = i, j
                elif classroom[i][j] == "L":
                    litter_id[i][j] = litter_count
                    litter_count += 1

        if litter_count == 0:
            return 0

        target_mask = (1 << litter_count) - 1

        # visited[row][col][remaining_energy][mask]
        visited = [
            [
                [
                    [False] * (1 << litter_count)
                    for _ in range(energy + 1)
                ]
                for _ in range(n)
            ]
            for _ in range(m)
        ]

        q = deque([(start_row, start_col, energy, 0, 0)])
        visited[start_row][start_col][energy][0] = True

        directions = [(-1, 0), (1, 0), (0, -1), (0, 1)]

        while q:
            r, c, remaining_energy, mask, steps = q.popleft()

            if mask == target_mask:
                return steps

            if remaining_energy == 0:
                continue

            for dr, dc in directions:
                nr, nc = r + dr, c + dc

                if not (0 <= nr < m and 0 <= nc < n):
                    continue

                next_cell = classroom[nr][nc]

                if next_cell == "X":
                    continue

                next_energy = (
                    energy if next_cell == "R"
                    else remaining_energy - 1
                )

                next_mask = mask

                if next_cell == "L":
                    next_mask |= 1 << litter_id[nr][nc]

                if not visited[nr][nc][next_energy][next_mask]:
                    visited[nr][nc][next_energy][next_mask] = True

                    q.append((
                        nr, nc, next_energy, next_mask, steps + 1
                    ))

        return -1
```

### 7.7 Complexity Analysis

Let:

- `m` = number of rows
- `n` = number of columns
- `E` = maximum energy
- `L` = number of litter cells
- `N = m * n`

The number of possible complete states is bounded by:

\[
m \times n \times (E+1) \times 2^L
\]

Each state explores at most four neighbors.

- **Time Complexity:** `O(m × n × E × 2^L)`
- **Space Complexity:** `O(m × n × E × 2^L)`

The grid scan takes `O(m × n)` and is dominated by the BFS bound.

---

## 8. Approach 2 — Optimized BFS with Best-Energy Pruning

<badge color="success">Recommended</badge>

<details>
<summary><strong>Intuition</strong></summary>

For a fixed position and collected-litter mask, reaching the same state with more remaining energy is never worse than reaching it with less energy.

For example:

```text
State A: (row = 2, col = 3, mask = 101, energy = 2)
State B: (row = 2, col = 3, mask = 101, energy = 5)
```

State B has the same position and collected litter, but more energy. It can perform every continuation that State A can perform, and possibly more.

Instead of storing a boolean for every possible energy value, store:

`bestEnergy[row][col][mask]`

This records the highest energy with which that position and litter mask have been reached. Enqueue a new state only if its remaining energy is strictly greater than the recorded value.

BFS still processes states in non-decreasing number of moves, so the first completed state popped from the queue is optimal. A later arrival with higher energy can still be explored, because it may unlock paths that a lower-energy arrival cannot take.
</details>

### 8.1 Algorithm

1. Scan the grid to locate `S` and assign IDs to every litter cell.
2. If there is no litter, return `0`.
3. Initialize `bestEnergy[row][col][mask]` to `-1`.
4. Set the starting state's energy to the full capacity and mask to `0`.
5. Push the starting state into the BFS queue and update its best energy.
6. For every state removed from the queue:
   - If its mask equals the target mask, return its number of moves.
   - If its energy is zero, it cannot move further.
   - Explore all four valid neighbors.
   - Update energy: reset to full on `R`; otherwise subtract one.
   - Update the mask if the destination is `L`.
   - If `nextEnergy` is greater than `bestEnergy[nr][nc][nextMask]`, update the value and enqueue the state.
7. If BFS finishes without collecting all litter, return `-1`.

### 8.2 Why the pruning is valid

Consider two arrivals at the same `(row, col, mask)`:

- Arrival A has `e1` energy.
- Arrival B has `e2` energy.
- Assume `e2 >= e1`.

Both arrivals have collected exactly the same litter and stand on the same cell. Any sequence of future moves possible from A is also possible from B, because B has at least as much energy and reset behavior is identical.

Therefore, at the same BFS distance, A is dominated by B and does not need to be explored.

BFS processes distances in increasing order. A later-distance arrival cannot be processed before an earlier-distance arrival. Thus, retaining the maximum energy seen for a position and mask is a safe pruning rule for this queue-based BFS.

### 8.3 Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Scan grid and assign litter IDs]
    B --> C{No litter?}
    C -- Yes --> D[Return 0]
    C -- No --> E[Initialize bestEnergy and BFS queue]
    E --> F{Queue empty?}
    F -- Yes --> G[Return -1]
    F -- No --> H[Pop state]
    H --> I{All litter collected?}
    I -- Yes --> J[Return current steps]
    I -- No --> K{Remaining energy is zero?}
    K -- Yes --> F
    K -- No --> L[Explore valid neighboring cells]
    L --> M[Update energy and collected mask]
    M --> N{New energy greater than recorded best?}
    N -- No --> L
    N -- Yes --> O[Update bestEnergy and enqueue]
    O --> L
```

### 8.4 Java — Optimized BFS

```java
import java.util.*;

class Solution {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int[][] litterId = new int[m][n];
        for (int[] row : litterId) {
            Arrays.fill(row, -1);
        }

        int startRow = 0;
        int startCol = 0;
        int litterCount = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = classroom[i].charAt(j);

                if (ch == 'S') {
                    startRow = i;
                    startCol = j;
                } else if (ch == 'L') {
                    litterId[i][j] = litterCount++;
                }
            }
        }

        if (litterCount == 0) {
            return 0;
        }

        int targetMask = (1 << litterCount) - 1;

        // bestEnergy[row][col][mask]
        int[][][] bestEnergy = new int[m][n][1 << litterCount];

        for (int[][] row : bestEnergy) {
            for (int[] cell : row) {
                Arrays.fill(cell, -1);
            }
        }

        // State: {row, col, remainingEnergy, mask, steps}
        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[] {startRow, startCol, energy, 0, 0});
        bestEnergy[startRow][startCol][0] = energy;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            int[] state = queue.poll();

            int r = state[0];
            int c = state[1];
            int remainingEnergy = state[2];
            int mask = state[3];
            int steps = state[4];

            // Check completion before checking remaining energy.
            if (mask == targetMask) {
                return steps;
            }

            if (remainingEnergy == 0) {
                continue;
            }

            // Skip a state made obsolete by a better-energy arrival.
            if (remainingEnergy < bestEnergy[r][c][mask]) {
                continue;
            }

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                char nextCell = classroom[nr].charAt(nc);

                if (nextCell == 'X') {
                    continue;
                }

                int nextEnergy =
                    (nextCell == 'R') ? energy : remainingEnergy - 1;

                int nextMask = mask;

                if (nextCell == 'L') {
                    nextMask |= (1 << litterId[nr][nc]);
                }

                if (nextEnergy > bestEnergy[nr][nc][nextMask]) {
                    bestEnergy[nr][nc][nextMask] = nextEnergy;

                    queue.offer(new int[] {
                        nr, nc, nextEnergy, nextMask, steps + 1
                    });
                }
            }
        }

        return -1;
    }
}
```

### 8.5 C++ — Optimized BFS

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    int minMoves(vector<string>& classroom, int energy) {
        int m = classroom.size();
        int n = classroom[0].size();

        vector<vector<int>> litterId(m, vector<int>(n, -1));

        int startRow = 0;
        int startCol = 0;
        int litterCount = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (classroom[i][j] == 'S') {
                    startRow = i;
                    startCol = j;
                } else if (classroom[i][j] == 'L') {
                    litterId[i][j] = litterCount++;
                }
            }
        }

        if (litterCount == 0) {
            return 0;
        }

        int targetMask = (1 << litterCount) - 1;

        // bestEnergy[row][col][mask]
        vector<vector<vector<int>>> bestEnergy(
            m,
            vector<vector<int>>(
                n,
                vector<int>(1 << litterCount, -1)
            )
        );

        // State: {row, col, remainingEnergy, mask, steps}
        queue<array<int, 5>> q;

        q.push({startRow, startCol, energy, 0, 0});
        bestEnergy[startRow][startCol][0] = energy;

        int dr[] = {-1, 1, 0, 0};
        int dc[] = {0, 0, -1, 1};

        while (!q.empty()) {
            auto [r, c, remainingEnergy, mask, steps] = q.front();
            q.pop();

            if (mask == targetMask) {
                return steps;
            }

            if (remainingEnergy == 0) {
                continue;
            }

            // Skip a state made obsolete by a better-energy arrival.
            if (remainingEnergy < bestEnergy[r][c][mask]) {
                continue;
            }

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                char nextCell = classroom[nr][nc];

                if (nextCell == 'X') {
                    continue;
                }

                int nextEnergy =
                    (nextCell == 'R') ? energy : remainingEnergy - 1;

                int nextMask = mask;

                if (nextCell == 'L') {
                    nextMask |= (1 << litterId[nr][nc]);
                }

                if (nextEnergy > bestEnergy[nr][nc][nextMask]) {
                    bestEnergy[nr][nc][nextMask] = nextEnergy;

                    q.push({
                        nr, nc, nextEnergy, nextMask, steps + 1
                    });
                }
            }
        }

        return -1;
    }
};
```

### 8.6 Python — Optimized BFS

```python
from collections import deque
from typing import List

class Solution:
    def minMoves(self, classroom: List[str], energy: int) -> int:
        m, n = len(classroom), len(classroom[0])

        litter_id = [[-1] * n for _ in range(m)]

        start_row = start_col = 0
        litter_count = 0

        for i in range(m):
            for j in range(n):
                if classroom[i][j] == "S":
                    start_row, start_col = i, j
                elif classroom[i][j] == "L":
                    litter_id[i][j] = litter_count
                    litter_count += 1

        if litter_count == 0:
            return 0

        target_mask = (1 << litter_count) - 1

        # best_energy[row][col][mask]
        best_energy = [
            [
                [-1] * (1 << litter_count)
                for _ in range(n)
            ]
            for _ in range(m)
        ]

        q = deque([(start_row, start_col, energy, 0, 0)])
        best_energy[start_row][start_col][0] = energy

        directions = [(-1, 0), (1, 0), (0, -1), (0, 1)]

        while q:
            r, c, remaining_energy, mask, steps = q.popleft()

            if mask == target_mask:
                return steps

            if remaining_energy == 0:
                continue

            # Skip a state made obsolete by a better-energy arrival.
            if remaining_energy < best_energy[r][c][mask]:
                continue

            for dr, dc in directions:
                nr, nc = r + dr, c + dc

                if not (0 <= nr < m and 0 <= nc < n):
                    continue

                next_cell = classroom[nr][nc]

                if next_cell == "X":
                    continue

                next_energy = (
                    energy if next_cell == "R"
                    else remaining_energy - 1
                )

                next_mask = mask

                if next_cell == "L":
                    next_mask |= 1 << litter_id[nr][nc]

                if next_energy > best_energy[nr][nc][next_mask]:
                    best_energy[nr][nc][next_mask] = next_energy

                    q.append((
                        nr, nc, next_energy, next_mask, steps + 1
                    ))

        return -1
```

### 8.7 Complexity Analysis

Let `L` be the number of litter cells and `E` be the maximum energy.

There are at most:

\[
m \times n \times 2^L
\]

distinct `(row, col, mask)` combinations.

The best-energy table requires:

- **Auxiliary Space:** `O(m × n × 2^L)`

A combination can be improved with a larger energy value more than once, up to `E + 1` possible energy levels. Therefore, a safe worst-case upper bound for processing and queue storage remains:

- **Time Complexity:** `O(m × n × E × 2^L)`
- **Queue Space (worst-case bound):** `O(m × n × E × 2^L)`
- **Best-energy table:** `O(m × n × 2^L)`

The pruning can substantially reduce the number of states explored in practice, while retaining the same conservative worst-case time bound.

---

## 9. Dry Run — BFS with Bitmask

Consider a small conceptual grid:

```text
S . L
R X L
```

Assume the energy capacity is `3`.

There are two litter cells:

```text
Litter at (0, 2) -> ID 0 -> bit 001
Litter at (1, 2) -> ID 1 -> bit 010

Target mask = 011 (binary) = 3
```

### Initial state

```text
Position = (0, 0)
Energy   = 3
Mask     = 00
Steps    = 0
```

### State transitions

From `S`, the student can move right to `(0,1)` or down to `(1,0)`.

- Moving right costs one energy.
- Moving down enters `R`, so energy is restored to `3`.

When the student enters a litter cell, its bit is set in the mask.

| Event | Position | Remaining energy | Mask | Steps |
|---|---|---:|---:|---:|
| Start | `(0,0)` | 3 | `00` | 0 |
| Enter empty cell | `(0,1)` | 2 | `00` | 1 |
| Enter first litter | `(0,2)` | 1 | `01` | 2 |

The BFS continues exploring valid states until it reaches a state whose mask is `11`.

The first such state removed from the BFS queue gives the minimum number of moves.

---

## 10. Correctness Proof

### Lemma 1: The bitmask correctly represents collected litter

Each litter cell receives a unique ID. Entering that cell sets its corresponding bit using bitwise OR.

Bits are never cleared. Therefore, the mask contains exactly the set of litter cells collected along the path.

When the mask equals `(1 << L) - 1`, all litter cells have been collected.

### Lemma 2: Every generated transition is legal

The BFS generates only four-directional adjacent moves. It rejects cells outside the grid and cells marked `X`.

For every accepted move, energy is reduced by one unless the destination is `R`, in which case it is restored to the maximum capacity. The mask is updated when the destination is `L`.

Thus, every generated transition follows the problem's movement, obstacle, energy, reset, and collection rules.

### Lemma 3: BFS processes states in non-decreasing move count

Every transition adds exactly one move. BFS uses a FIFO queue, so all states with `d` moves are processed before states with `d + 1` moves.

Therefore, the first dequeued state with the target mask has the smallest possible number of moves.

### Lemma 4: Best-energy pruning does not discard a necessary continuation

For the same position and collected-litter mask, a state with greater or equal energy can perform every continuation available to a state with less energy.

At a given BFS depth, the lower-energy state is therefore dominated by the higher-energy state. A later-depth state cannot be processed before an earlier-depth state because the queue is FIFO.

Consequently, discarding a state whose energy is no greater than the best energy already recorded for the same position and mask cannot remove a shorter valid solution.

### Theorem

By Lemmas 1 and 2, the BFS represents collected litter and legal movement correctly. By Lemma 3, the first completed state has the minimum number of moves. By Lemma 4, the optimized pruning preserves the shortest valid answer.

If BFS exhausts all reachable states without reaching the target mask, no valid route exists. Returning `-1` is therefore correct.

---

## 11. Edge Cases

| Case | Expected behavior |
|---|---|
| No litter cells | Return `0` immediately |
| One litter next to start | Collect it in one move |
| Litter blocked by obstacles | Return `-1` if no route exists |
| Energy is exactly enough to enter the final litter | Return the move count; check completion before stopping on zero energy |
| Reset cell reached | Restore energy to full capacity |
| Multiple reset cells | Every reset cell can be used |
| Same reset cell visited repeatedly | Allowed |
| Multiple litter cells | Track them with separate mask bits |
| Litter revisited after collection | Its bit remains set |
| Student reaches same cell with different masks | Treat as different states |
| Student reaches same cell and mask with different energy | Higher energy is more useful |
| Narrow one-row or one-column grid | Only valid adjacent moves are explored |

---

## 12. Common Mistakes

1. **Tracking only `(row, col)`:** This loses information about energy and collected litter.
2. **Not using a bitmask:** A simple boolean cannot represent all combinations of collected litter.
3. **Forgetting to assign unique litter IDs:** Each `L` must map to its own bit.
4. **Resetting energy on the current cell instead of the destination:** Energy is restored when the student enters `R`.
5. **Subtracting energy after entering a reset cell:** A reset cell restores energy to the full capacity.
6. **Allowing movement with zero energy:** A state with zero energy cannot expand to another cell.
7. **Checking zero energy before completion:** The student may collect the final litter on the move that consumes the last energy unit. Check the target mask first.
8. **Treating reset cells as one-time use:** They can be used repeatedly.
9. **Marking a state visited using only position and mask:** The straightforward BFS must include energy in its visited state.
10. **Using DFS for the minimum answer without distance management:** BFS is the natural shortest-path algorithm because every move has equal cost.
11. **Returning when a litter bit is set:** The task finishes only when every litter bit is set.
12. **Forgetting the no-litter case:** If there is no `L`, the answer is `0`.

---

## 13. Approach Comparison

| Feature | Complete-State BFS | Best-Energy BFS |
|---|---|---|
| State key | `(row, col, energy, mask)` | `(row, col, mask)` with energy value |
| Visited structure | 4D boolean | 3D maximum-energy table |
| Correctness | Direct exhaustive state search | Uses energy dominance |
| Time upper bound | `O(m × n × E × 2^L)` | `O(m × n × E × 2^L)` |
| Auxiliary table space | `O(m × n × E × 2^L)` | `O(m × n × 2^L)` |
| Implementation | Straightforward | Slightly more advanced |
| Practical behavior | Explores each exact state once | Can prune dominated arrivals |

### Which approach should you use?

**Recommended: Approach 2 — Optimized BFS with Best-Energy Pruning**

- It captures the key dominance observation: more energy is better when position and collected litter are identical.
- It reduces the size of the main visited/best-state table.
- It is a useful example of combining BFS with state compression and pruning.

Approach 1 is a good baseline and is often easier to reason about because every distinct energy value is represented explicitly.

---

## 14. Interview Explanation

> I model the problem as a shortest-path search over states rather than just grid cells. A state contains the current row, column, remaining energy, and a bitmask of collected litter.
>
> I assign every litter cell a unique bit. When I enter a litter cell, I set its bit. The target mask has all litter bits set.
>
> I use BFS because every move costs one step, so the first state that has collected all litter gives the minimum number of moves. When moving to a neighbor, I skip obstacles, decrease energy by one, and restore it to full capacity if the destination is a reset cell.
>
> I can optimize the visited structure by storing the maximum energy reached for each `(row, column, mask)`. An arrival with no more energy than an already recorded arrival is dominated and can be skipped.
>
> If the queue becomes empty without reaching the target mask, I return `-1`.

---

## 15. Frequently Asked Questions

### Q1. Why is BFS used instead of DFS?

The goal is to minimize the number of moves. Since every move has equal cost, BFS explores paths in increasing distance order and guarantees the shortest answer.

### Q2. Why do we need a bitmask?

There can be up to 10 litter cells. A bitmask represents every possible subset of collected litter using at most 10 bits.

### Q3. Why is the current position alone not enough?

The same cell can be reached with different remaining energy and different collected litter. Those situations have different possible futures.

### Q4. Why is energy restored when entering `R`?

The problem states that a reset area restores energy to full capacity. Therefore, the next energy is `energy`, not `remainingEnergy - 1`.

### Q5. Can a reset cell be used multiple times?

Yes. There is no restriction on how often a reset cell can be visited.

### Q6. What if energy becomes zero on a litter cell?

The litter is collected as part of entering that cell. The algorithm checks whether all litter has been collected before deciding that a zero-energy state cannot continue.

### Q7. Why does the optimized approach store maximum energy?

For the same position and collected-litter mask, having more energy cannot reduce the set of possible future moves. A lower-energy arrival is dominated when a higher-energy arrival is available at the same BFS depth or an earlier one.

### Q8. What is the maximum number of mask states?

There are at most 10 litter cells, so there are at most:

\[
2^{10} = 1024
\]

possible masks.

### Q9. What is the maximum number of complete BFS states?

A conservative upper bound is:

\[
20 \times 20 \times 51 \times 1024
\]

This corresponds to all grid positions, energy values, and litter masks.

### Q10. Why do we return `-1`?

If BFS explores every reachable state and never reaches the target mask, collecting all litter is impossible.

---

## 16. Key Takeaways

- Model complex grid problems using complete states.
- BFS is suitable when every move has equal cost and the minimum number of moves is required.
- Bitmasking efficiently tracks subsets when the number of items is small.
- Energy or resource constraints must be part of the state or tracked as a state value.
- Reset cells change the resource level based on the destination.
- Dominance pruning can reduce the number of states explored.
- Always check task completion before discarding a state that has no remaining energy.

---

## 17. Final Complexity

Let `L` be the number of litter cells and `E` the maximum energy.

### Complete-State BFS

| Metric | Complexity |
|---|---|
| Time | **O(m × n × E × 2^L)** |
| Auxiliary space | **O(m × n × E × 2^L)** |

### Best-Energy BFS

| Metric | Complexity |
|---|---|
| Time upper bound | **O(m × n × E × 2^L)** |
| Best-energy table | **O(m × n × 2^L)** |
| Queue worst-case bound | **O(m × n × E × 2^L)** |

<badge color="success">Recommended: BFS + Bitmask + Best-Energy Pruning</badge>

---

## 18. Repository Structure

```text
3500-3599/
└── 3568-Minimum Moves to Clean the Classroom/
    ├── README.md
    ├── Solution.java
    ├── Solution.cpp
    └── Solution.py
```

---

## 19. Related Concepts to Practice

- Breadth-First Search (BFS)
- Grid Shortest Path
- Bitmasking
- State Compression
- Multi-State BFS
- Resource-Constrained Shortest Path
- Dominance Pruning
- Visited-State Optimization
- Graph Traversal

---

## 20. Author

**Shailendra Vishwakarma**

- GitHub: [Shailendra0320](https://github.com/Shailendra0320)
- LeetCode Main: [Shailu03](https://leetcode.com/u/Shailu03/)
- LeetCode Alternate: [ShailendraLeetcode03](https://leetcode.com/u/ShailendraLeetcode03/)
- Portfolio: [shailendra0320.github.io/shailendra-portfolio](https://shailendra0320.github.io/shailendra-portfolio/)

---

[Back to Problem](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/) · [GitHub Profile](https://github.com/Shailendra0320)
