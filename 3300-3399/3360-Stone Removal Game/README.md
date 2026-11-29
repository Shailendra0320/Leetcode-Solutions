# 3360. Stone Removal Game — Simulation & Mathematical Parity

<p align="center">
  <a href="https://github.com/Shailendra0320">
    <img src="https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github" alt="GitHub">
  </a>
  <a href="https://leetcode.com/u/Shailu03/">
    <img src="https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode" alt="LeetCode Main">
  </a>
  <a href="https://leetcode.com/u/ShailendraLeetcode03/">
    <img src="https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode" alt="LeetCode Alternate">
  </a>
  <a href="https://shailendra0320.github.io/shailendra-portfolio/">
    <img src="https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome" alt="Portfolio">
  </a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-3360-FFA116?logo=leetcode" alt="LeetCode 3360">
  <img src="https://img.shields.io/badge/Difficulty-Easy-00B8A3" alt="Easy">
  <img src="https://img.shields.io/badge/Topic-Math%20%7C%20Simulation-blue" alt="Math and Simulation">
  <img src="https://img.shields.io/badge/Language-Java%20%7C%20C++%20%7C%20Python-informational" alt="Languages">
</p>

---

## Problem Details

- **Problem:** [3360. Stone Removal Game](https://leetcode.com/problems/stone-removal-game/)
- **Difficulty:** Easy
- **Topics:** Math, Simulation, Game Theory
- **Companies:** Not specified
- **Function:** `canAliceWin(int n)` / `canAliceWin(n: int)`
- **Input:** An integer `n`, representing the initial number of stones.
- **Output:** `true` if Alice wins; otherwise, `false`.

## Problem Statement

Alice and Bob are playing a game with a pile containing `n` stones. Alice always makes the first move, and the players alternate turns.

The rules are:

1. Alice must remove exactly **10 stones** on her first turn.
2. On every subsequent turn, the current player must remove exactly **one fewer stone** than the number removed on the previous turn.
3. A player who cannot remove the required number of stones loses immediately.

Return `true` if Alice wins the game; otherwise, return `false`.

The required number of stones to remove follows a fixed sequence:

`10, 9, 8, 7, 6, 5, 4, 3, 2, 1`

There are no choices or alternative moves. Each turn has exactly one required move.

## Examples

### Example 1

**Input:**
```text
n = 12
```

**Output:**
```text
true
```

**Explanation:**

- Alice removes 10 stones. The pile now contains 2 stones.
- Bob must remove 9 stones, but only 2 stones remain.
- Bob cannot make the required move and loses.

Therefore, Alice wins.

### Example 2

**Input:**
```text
n = 1
```

**Output:**
```text
false
```

**Explanation:**

- Alice must remove exactly 10 stones.
- Only 1 stone is available.
- Alice cannot make her first move and loses immediately.

Therefore, Alice does not win.

## Constraints

```text
1 <= n <= 50
```

---

## Understanding the Game

The game is deterministic: the required number of stones is fixed before the game starts.

| Turn | Player | Required stones |
|---:|---|---:|
| 1 | Alice | 10 |
| 2 | Bob | 9 |
| 3 | Alice | 8 |
| 4 | Bob | 7 |
| 5 | Alice | 6 |
| 6 | Bob | 5 |
| 7 | Alice | 4 |
| 8 | Bob | 3 |
| 9 | Alice | 2 |
| 10 | Bob | 1 |

After every successful move:

- The remaining pile decreases by the required number of stones.
- The next required removal decreases by one.
- The turn changes to the other player.

The first player who has fewer stones than the required move loses.

### Key Observations

1. Alice always starts with a required move of 10.
2. The required move decreases by exactly one after every successful turn.
3. A move is possible when `n >= move`.
4. If `n < move`, the current player loses immediately.
5. Since the required moves are only from 10 down to 1, at most 10 moves can be performed.
6. We do not need recursion, dynamic programming, or any additional data structure.

---

# Approach 1: Turn-by-Turn Simulation

## Intuition

The most direct way to solve the problem is to simulate the exact game.

We maintain three variables:

- `remaining`: the number of stones currently in the pile.
- `move`: the number of stones that must be removed on the current turn.
- `aliceTurn`: whether it is currently Alice's turn.

Initially:

```text
remaining = n
move = 10
aliceTurn = true
```

For every turn:

1. Check whether the current player can remove `move` stones.
2. If `remaining < move`, the current player loses.
   - If it is Alice's turn, return `false`.
   - If it is Bob's turn, return `true`.
3. Otherwise, subtract `move` from `remaining`.
4. Decrease `move` by one.
5. Switch the current player.

The process ends as soon as a player cannot make the required move.

## Algorithm

1. Initialize `move = 10`.
2. Initialize `aliceTurn = true`.
3. While `move > 0`:
   - If `remaining < move`, return `!aliceTurn`.
   - Subtract `move` from `remaining`.
   - Decrease `move` by one.
   - Toggle `aliceTurn`.
4. Return `false` if all positive required moves were completed. In the given constraints, this final return is only a defensive fallback; the loop's normal losing turn is detected before it ends.

## Pseudocode

```text
function canAliceWin(n):
    move = 10
    aliceTurn = true

    while move > 0:
        if n < move:
            return NOT aliceTurn

        n = n - move
        move = move - 1
        aliceTurn = NOT aliceTurn

    return false
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[remaining = n, move = 10]
    B --> C[aliceTurn = true]
    C --> D{move > 0?}
    D -- No --> H([Return false])
    D -- Yes --> E{remaining >= move?}
    E -- No --> F[Current player cannot move]
    F --> G([Return NOT aliceTurn])
    E -- Yes --> I[remaining -= move]
    I --> J[move -= 1]
    J --> K[aliceTurn = NOT aliceTurn]
    K --> D
```

## Dry Run 1: `n = 12`

Initial state:

```text
remaining = 12
move = 10
aliceTurn = true
```

| Turn | Player | Required move | Remaining before | Action | Remaining after |
|---:|---|---:|---:|---|---:|
| 1 | Alice | 10 | 12 | Removes 10 | 2 |
| 2 | Bob | 9 | 2 | Cannot remove 9 | 2 |

At the second turn:

```text
remaining = 2
move = 9
aliceTurn = false
```

The condition `remaining < move` is true.

The algorithm returns:

```text
!aliceTurn = true
```

**Result: `true` — Alice wins.**

## Dry Run 2: `n = 1`

Initial state:

```text
remaining = 1
move = 10
aliceTurn = true
```

| Turn | Player | Required move | Remaining before | Action |
|---:|---|---:|---:|---|
| 1 | Alice | 10 | 1 | Cannot remove 10 |

Alice cannot make her first move.

The algorithm returns:

```text
!aliceTurn = false
```

**Result: `false` — Alice loses.**

## Correctness Proof

We prove that the simulation returns the correct winner.

**Invariant:** At the beginning of every iteration:

- `remaining` equals the actual number of stones in the pile.
- `move` equals the exact number of stones required on the current turn.
- `aliceTurn` correctly identifies the player whose turn it is.

**Initialization:**

Initially, the pile contains `n` stones, Alice moves first, and her required removal is 10. Therefore, all three parts of the invariant hold.

**Maintenance:**

If `remaining >= move`, the current player can legally perform the required move. The algorithm subtracts exactly `move` stones, decreases the next required removal by one, and switches players. These operations match the game rules, so the invariant remains true.

**Termination:**

If `remaining < move`, the current player cannot make the required move and loses. The algorithm returns `!aliceTurn`, which is `true` exactly when the current player is Bob. Therefore, the returned value correctly indicates whether Alice wins.

Since `move` decreases after every successful turn and starts at 10, the loop cannot continue indefinitely.

Hence, the algorithm correctly determines the winner.

## Complexity Analysis

Let `k` be the number of successful moves.

- **Time Complexity:** `O(k)`, because each successful turn is processed once. Since `k <= 10`, this is `O(1)`.
- **Space Complexity:** `O(1)`, because only a fixed number of variables are used.

---

# Approach 2: Optimized Simulation Using Move Parity

## Intuition

We can simplify the first approach by observing that we do not need to track whose turn it is explicitly.

The required move sequence is:

```text
10, 9, 8, 7, 6, 5, 4, 3, 2, 1
```

Notice the relationship between the required move and the current player:

- Even `move` values correspond to Alice's turns: `10, 8, 6, 4, 2`.
- Odd `move` values correspond to Bob's turns: `9, 7, 5, 3, 1`.

Therefore, when the current player cannot make a move:

- If `move` is even, it is Alice's turn, so Alice loses.
- If `move` is odd, it is Bob's turn, so Alice wins.

We only need two variables:

- `n`: remaining stones.
- `move`: required stones for the current turn.

## Algorithm

1. Initialize `move = 10`.
2. While `n >= move`:
   - Remove `move` stones from the pile.
   - Decrease `move` by one.
3. When the loop stops, the current player cannot make the required move.
4. Return `move % 2 == 1`.
   - Odd `move`: Bob cannot move, so Alice wins.
   - Even `move`: Alice cannot move, so Alice loses.

## Pseudocode

```text
function canAliceWin(n):
    move = 10

    while n >= move:
        n = n - move
        move = move - 1

    return move % 2 == 1
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[move = 10]
    B --> C{n >= move?}
    C -- Yes --> D[n = n - move]
    D --> E[move = move - 1]
    E --> C
    C -- No --> F{move is odd?}
    F -- Yes --> G([Return true])
    F -- No --> H([Return false])
```

## Dry Run 1: `n = 12`

Initial state:

```text
n = 12
move = 10
```

| Iteration | `n` before | `move` | Condition | `n` after |
|---:|---:|---:|---|---:|
| 1 | 12 | 10 | `12 >= 10` | 2 |
| 2 | 2 | 9 | `2 >= 9` is false | 2 |

The loop stops with:

```text
move = 9
```

Since 9 is odd:

```text
9 % 2 == 1
```

The algorithm returns `true`.

**Result: Alice wins.**

## Dry Run 2: `n = 1`

Initial state:

```text
n = 1
move = 10
```

| Iteration | `n` before | `move` | Condition |
|---:|---:|---:|---|
| 1 | 1 | 10 | `1 >= 10` is false |

The loop stops immediately.

```text
move = 10
```

Since 10 is even:

```text
10 % 2 == 1
```

is false.

**Result: Alice loses.**

## Dry Run 3: `n = 19`

Initial state:

```text
n = 19
move = 10
```

| Turn | Player | Required move | Remaining before | Remaining after |
|---:|---|---:|---:|---:|
| 1 | Alice | 10 | 19 | 9 |
| 2 | Bob | 9 | 9 | 0 |
| 3 | Alice | 8 | 0 | Cannot move |

The loop successfully processes moves 10 and 9. It then stops at `move = 8`.

Since 8 is even, Alice is the player who cannot move.

**Result: `false`.**

## Correctness Proof

The required move begins at 10 and decreases by exactly one after every successful turn.

Because Alice starts first, she is responsible for every even required move, while Bob is responsible for every odd required move.

The loop continues only when the current player has enough stones to complete the required move. Therefore, when the loop terminates, the current player is exactly the player who cannot make the next required move.

There are two possibilities:

1. `move` is odd: Bob is unable to move, so Alice wins.
2. `move` is even: Alice is unable to move, so Alice loses.

Thus, checking `move % 2 == 1` returns the correct winner.

## Complexity Analysis

- **Time Complexity:** `O(k)`, where `k` is the number of successful moves. Since at most 10 moves can be completed, the complexity is `O(1)`.
- **Space Complexity:** `O(1)`, because only two integer variables are used.

---

# Java Solutions

## Approach 1 — Turn-by-Turn Simulation

```java
//Approach-1 (Turn-by-Turn Simulation)
//T.C: O(1)
//S.C: O(1)

class Solution {
    public boolean canAliceWin(int n) {
        int move = 10;
        boolean aliceTurn = true;

        while (move > 0) {
            if (n < move) {
                return !aliceTurn;
            }

            n -= move;
            move--;
            aliceTurn = !aliceTurn;
        }

        return false;
    }
}
```

## Approach 2 — Optimized Simulation Using Move Parity

```java
//Approach-2 (Optimized Simulation + Move Parity)
//T.C: O(1)
//S.C: O(1)

class Solution {
    public boolean canAliceWin(int n) {
        int move = 10;

        while (n >= move) {
            n -= move;
            move--;
        }

        return move % 2 == 1;
    }
}
```

---

# C++ Solutions

## Approach 1 — Turn-by-Turn Simulation

```cpp
//Approach-1 (Turn-by-Turn Simulation)
//T.C: O(1)
//S.C: O(1)

class Solution {
public:
    bool canAliceWin(int n) {
        int move = 10;
        bool aliceTurn = true;

        while (move > 0) {
            if (n < move) {
                return !aliceTurn;
            }

            n -= move;
            move--;
            aliceTurn = !aliceTurn;
        }

        return false;
    }
};
```

## Approach 2 — Optimized Simulation Using Move Parity

```cpp
//Approach-2 (Optimized Simulation + Move Parity)
//T.C: O(1)
//S.C: O(1)

class Solution {
public:
    bool canAliceWin(int n) {
        int move = 10;

        while (n >= move) {
            n -= move;
            move--;
        }

        return move % 2 == 1;
    }
};
```

---

# Python Solutions

## Approach 1 — Turn-by-Turn Simulation

```python
#Approach-1 (Turn-by-Turn Simulation)
#T.C: O(1)
#S.C: O(1)

class Solution:
    def canAliceWin(self, n: int) -> bool:
        move = 10
        alice_turn = True

        while move > 0:
            if n < move:
                return not alice_turn

            n -= move
            move -= 1
            alice_turn = not alice_turn

        return False
```

## Approach 2 — Optimized Simulation Using Move Parity

```python
#Approach-2 (Optimized Simulation + Move Parity)
#T.C: O(1)
#S.C: O(1)

class Solution:
    def canAliceWin(self, n: int) -> bool:
        move = 10

        while n >= move:
            n -= move
            move -= 1

        return move % 2 == 1
```

---

# Approach Comparison

| Feature | Approach 1: Turn-by-Turn | Approach 2: Move Parity |
|---|---|---|
| Technique | Direct simulation | Simulation + parity |
| Tracks current player | Yes | No |
| Tracks remaining stones | Yes | Yes |
| Tracks required move | Yes | Yes |
| Uses boolean flag | Yes | No |
| Time Complexity | `O(1)` | `O(1)` |
| Space Complexity | `O(1)` | `O(1)` |
| Main advantage | Explicitly follows the game | Shorter and simpler |

## Which Approach Is Better?

**Approach 2 — Optimized Simulation Using Move Parity** is the recommended solution.

It removes the need for a separate player-tracking variable. The parity of the next required move already tells us whose turn it is:

- Odd move → Bob.
- Even move → Alice.

Both approaches are optimal in asymptotic complexity, but Approach 2 is shorter and easier to implement.

---

# Important Test Cases

| Input `n` | Expected Output | Explanation |
|---:|---|---|
| 1 | `false` | Alice cannot remove 10 stones |
| 9 | `false` | Alice cannot make the first move |
| 10 | `true` | Alice removes all 10 stones; Bob cannot move |
| 12 | `true` | Bob cannot remove 9 stones |
| 18 | `true` | Alice removes 10; Bob cannot remove 9 |
| 19 | `false` | Alice removes 10, Bob removes 9, Alice cannot move |
| 20 | `false` | Alice removes 10 and Bob removes 9; Alice cannot remove 8 |
| 27 | `true` | Bob cannot remove the next required 7 stones |
| 28 | `true` | Bob cannot remove the next required 7 stones |
| 50 | `true` | After seven successful moves, Bob cannot remove the next 3 stones |

**Important correction for boundary cases:** For `n = 20`, the moves are 10, then 9, leaving 1 stone. Alice is next required to remove 8 and cannot, so the correct output is `false`. For `n = 27`, moves 10, 9, and 8 leave 0 stones; Bob is next required to remove 7 and cannot, so the correct output is `true`. For `n = 28`, moves 10, 9, and 8 leave 1 stone; Bob cannot remove 7, so the correct output is `true`.

## Additional Boundary Tests

```text
n = 1   -> false
n = 9   -> false
n = 10  -> true
n = 18  -> true
n = 19  -> false
n = 20  -> false
n = 26  -> false
n = 27  -> true
n = 28  -> true
n = 50  -> true
```

---

# Edge Cases

### 1. Fewer Than 10 Stones

When `n < 10`, Alice cannot make the first move.

```text
n = 9
Output = false
```

### 2. Exactly 10 Stones

Alice can remove all 10 stones. Bob cannot make his required move of 9.

```text
n = 10
Output = true
```

### 3. Exactly 19 Stones

Alice removes 10 and Bob removes 9. The pile becomes empty, so Alice cannot make her next required move of 8.

```text
n = 19
Output = false
```

### 4. Maximum Constraint

The maximum input is 50. The simulation still performs no more than 10 successful moves.

```text
n = 50
Output = false
```

---

# Common Mistakes

1. **Starting with 9 instead of 10:** Alice's first move must remove exactly 10 stones.
2. **Decreasing the move before subtracting it:** The current move must be subtracted first; only then should the next required move decrease.
3. **Using `n > move` instead of `n >= move`:** A player can legally remove all remaining stones when both values are equal.
4. **Returning the wrong parity:** When the loop stops, an odd `move` means Bob is stuck and Alice wins.
5. **Tracking the wrong player:** Alice starts first, so she makes the moves 10, 8, 6, 4, and 2.
6. **Overcomplicating the problem:** No DP, recursion, sorting, or extra data structures are needed.

---

# Interview Explanation

"We need to determine whether Alice wins a game where the required number of stones decreases by one after every turn, starting at 10.

Since every move is predetermined, I simulate the game. I subtract the current required move from the remaining stones whenever the move is possible, then decrease the required move.

When the remaining stones are insufficient, the current player loses.

We can optimize this by observing that Alice always plays on even required moves and Bob always plays on odd required moves. Therefore, once the simulation stops, the parity of the next required move directly determines the winner.

The algorithm takes constant time and constant extra space because there are at most 10 successful moves."

---

# Key Takeaways

- This is a deterministic game, so direct simulation is sufficient.
- The required moves form a decreasing sequence from 10 to 1.
- A player loses when the remaining stones are fewer than the required move.
- Turn parity eliminates the need to track the current player explicitly.
- Both implementations use `O(1)` time and `O(1)` space under the fixed constraint.

## Final Recommendation

Use **Approach 2 — Optimized Simulation Using Move Parity** for the LeetCode submission. It is concise, easy to explain, and optimal.

---

## Repository Structure

```text
C:\Leetcode_Solutions
│
└── 3300-3399
    │
    └── 3360-Stone Removal Game
        │
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```

## VS Code Folder Creation Commands

```powershell
cd C:\Leetcode_Solutions

mkdir "3300-3399"
cd "3300-3399"

mkdir "3360-Stone Removal Game"
cd "3360-Stone Removal Game"

ni README.md
ni Solution.java
ni Solution.cpp
ni Solution.py

code .
```

## GitHub Upload Commands

```powershell
cd C:\Leetcode_Solutions

git status

git add "3300-3399/3360-Stone Removal Game"

git status

git commit -m "Add solutions for LeetCode 3360"

git push origin main
```

---

<p align="center">
  <b>LeetCode 3360 — Stone Removal Game</b><br>
  <i>Simulate the moves, use parity to identify the losing player, and keep the solution simple.</i>
</p>
