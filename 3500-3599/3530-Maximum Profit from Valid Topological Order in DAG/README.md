# LeetCode Solutions

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-181717?style=for-the-badge&logo=github)](https://github.com/Shailendra0320)
[![LeetCode
Main](https://img.shields.io/badge/LeetCode-Main-orange?style=for-the-badge&logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode
Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?style=for-the-badge&logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit%20Website-blue?style=for-the-badge&logo=google-chrome)](https://shailendra0320.github.io/shailendra-portfolio/)
:::

------------------------------------------------------------------------

# [3530. Maximum Profit from Valid Topological Order in DAG](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/)

![LeetCode](https://img.shields.io/badge/LeetCode-3530-orange?style=flat-square&logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red?style=flat-square)
![Topics](https://img.shields.io/badge/Topics-Graph%20%7C%20Bitmask%20DP%20%7C%20Topological%20Sort-blue?style=flat-square)

------------------------------------------------------------------------

## 📌 Table of Contents

1.  [Problem Overview](#-problem-overview)
2.  [Problem Statement](#-problem-statement)
3.  [Examples](#-examples)
4.  [Constraints](#-constraints)
5.  [Understanding the Problem](#-understanding-the-problem)
6.  [Key Observations](#-key-observations)
7.  [Why Brute Force Is Not Feasible](#-why-brute-force-is-not-feasible)
8.  [Bitmask Fundamentals](#-bitmask-fundamentals)
9.  [Approach 1: Bottom-Up Bitmask
    DP](#-approach-1-bottom-up-bitmask-dp)
10. [Approach 2: Top-Down Bitmask DP with
    Memoization](#-approach-2-top-down-bitmask-dp-with-memoization)
11. [Approach Comparison](#-approach-comparison)
12. [Visual Explanation](#-visual-explanation)
13. [Detailed Dry Run](#-detailed-dry-run)
14. [Correctness Proof](#-correctness-proof)
15. [Complexity Analysis](#-complexity-analysis)
16. [Edge Cases](#-edge-cases)
17. [Common Mistakes](#-common-mistakes)
18. [Frequently Asked Questions](#-frequently-asked-questions)
19. [Interview Explanation](#-interview-explanation)
20. [Key Takeaways](#-key-takeaways)

------------------------------------------------------------------------

## 🔍 Problem Overview

  Property           Description
  ------------------ ----------------------------------------------------
  Problem Number     3530
  Problem Name       Maximum Profit from Valid Topological Order in DAG
  Difficulty         Hard
  Platform           LeetCode
  Primary Topics     Dynamic Programming, Graph Theory
  Secondary Topics   Bit Manipulation, Bitmask DP, Topological Sort
  Main Technique     DP over Subsets
  Time Complexity    O(n × 2ⁿ)
  Space Complexity   O(2ⁿ)

------------------------------------------------------------------------

## 📝 Problem Statement

You are given a Directed Acyclic Graph (DAG) with `n` nodes numbered
from `0` to `n - 1`.

The graph is represented by a 2D array `edges`, where:

``` text
edges[i] = [u, v]
```

This represents a directed edge from node `u` to node `v`. Therefore,
node `u` must appear before node `v` in every valid topological
ordering.

Each node has an associated value stored in `score`:

``` text
score[i]
```

You must process all nodes in a valid topological order. Each node
receives a 1-based position.

The contribution of a node is:

\[ Contribution(v)=score\[v\]`\times `{=tex}position\[v\] \]

The total profit is:

\[
Profit=`\sum`{=tex}\_{v=0}\^{n-1}score\[v\]`\times `{=tex}position\[v\]
\]

Return the **maximum possible profit** among all valid topological
orderings.

For every edge `u → v`, node `u` must be processed before node `v`. We
cannot use an arbitrary permutation; every dependency must be respected.

------------------------------------------------------------------------

## 💡 Examples

### Example 1

**Input:**

``` text
n = 2
edges = [[0,1]]
score = [2,3]
```

**Output:**

``` text
8
```

**Explanation:**

Because of `0 → 1`, node `0` must be processed before node `1`.

The only valid ordering is `[0, 1]`.

    Node   Position   Score   Calculation   Profit
  ------ ---------- ------- ------------- --------
       0          1       2         2 × 1        2
       1          2       3         3 × 2        6

\[ 2+6=`\boxed{8}`{=tex} \]

### Example 2

**Input:**

``` text
n = 3
edges = [[0,1],[0,2]]
score = [1,6,3]
```

**Output:**

``` text
25
```

**Explanation:**

Node `0` must appear before nodes `1` and `2`, but there is no
dependency between `1` and `2`.

Two valid orders are:

``` text
[0, 1, 2]
[0, 2, 1]
```

For `[0, 1, 2]`:

\[ 1`\times1`{=tex}+6`\times2`{=tex}+3`\times3`{=tex}=22 \]

For `[0, 2, 1]`:

\[ 1`\times1`{=tex}+3`\times2`{=tex}+6`\times3`{=tex}=25 \]

Therefore:

\[ `\boxed{25}`{=tex} \]

The higher-scoring node is placed later, as far as the dependencies
allow.

------------------------------------------------------------------------

## ⚙️ Constraints

\[ 1`\leq `{=tex}n=score.length`\leq22`{=tex} \]

\[ 1`\leq `{=tex}score\[i\]`\leq10`{=tex}\^5 \]

\[ 0`\leq `{=tex}edges.length`\leq`{=tex}`\frac{n(n-1)}{2}`{=tex} \]

Additional conditions:

-   `edges[i] = [u, v]` represents `u → v`.
-   `0 <= u, v < n`.
-   `u != v`.
-   The graph is guaranteed to be a DAG.
-   There are no duplicate edges.

### Why Is `n <= 22` Important?

The number of subsets is:

\[ 2\^n \]

At the maximum constraint:

\[ 2\^{22}=4,194,304 \]

This is large, but suitable for an optimized O(n × 2ⁿ) bitmask DP.

------------------------------------------------------------------------

## 🧠 Understanding the Problem

A normal topological sort finds one valid ordering. This problem asks
for the ordering with the maximum weighted position sum.

### Step 1: Understand Dependencies

For an edge:

``` text
u → v
```

node `u` must be processed before node `v`.

For example:

``` text
       0
      / \
     1   2
```

Node `0` must come first. After that, nodes `1` and `2` are both
available, and we can choose their order.

### Step 2: Understand the Profit

A node contributes its score multiplied by its position.

    Score   Position   Contribution
  ------- ---------- --------------
       10          1             10
       10          2             20
       10          3             30
       10          4             40

A larger score generally benefits from a later position. But
dependencies may force a high-scoring node to appear earlier.

Therefore, sorting nodes by score is not sufficient.

### Step 3: Identify What Must Be Remembered

At any point, we need to know:

1.  Which nodes have already been processed?
2.  Which remaining nodes are currently available?
3.  What is the maximum profit achieved for this situation?

The crucial observation is that **the set of processed nodes is enough
to determine which nodes are available next**. We do not need to
remember the exact order of the already processed nodes.

This leads to Bitmask DP.

------------------------------------------------------------------------

## 🔑 Key Observations

### 1. The Number of Nodes Is Small

Since `n <= 22`, represent a subset of nodes using an integer bitmask.

### 2. The Next Position Depends on the Number of Processed Nodes

If `mask` represents the processed nodes:

\[ position=popcount(mask)+1 \]

For example, `mask = 10101` has three set bits. Three nodes have been
processed, so the next node receives position `4`.

### 3. Store Prerequisites as Bitmasks

For every node `v`, maintain `pre[v]`, containing all nodes that must be
processed before `v`.

For every edge `u → v`:

``` cpp
pre[v] |= (1 << u);
```

Node `v` is available when:

-   It has not already been processed.
-   Every prerequisite is already in `mask`.

The prerequisite check is:

``` cpp
(mask & pre[v]) == pre[v]
```

### 4. The Processed Set Is a Complete DP State

Different valid orders can reach the same set of processed nodes. Their
future choices and next position are identical.

Only the maximum profit for that set needs to be retained.

### 5. Maximize, Do Not Merely Reach

Multiple valid paths can reach the same mask. Always retain the largest
profit:

``` cpp
dp[nextMask] = max(dp[nextMask], newProfit);
```

------------------------------------------------------------------------

## ❌ Why Brute Force Is Not Feasible

Generating every permutation requires:

\[ O(n!) \]

For `n = 22`, this is far too large.

Checking each permutation for topological validity makes the approach
even more expensive.

Instead, group partial orders by their processed-node set.

There are only:

\[ 2\^n \]

possible sets, and we can compute the best profit for each set with DP.

------------------------------------------------------------------------

## 🧩 Bitmask Fundamentals

A bitmask is an integer used to represent a set.

For three nodes:

    Node Bit
  ------ -----
       0 001
       1 010
       2 100

Suppose nodes `0` and `2` have been processed:

``` text
mask = 101
```

-   Bit 0 is set: node 0 is processed.
-   Bit 1 is clear: node 1 is not processed.
-   Bit 2 is set: node 2 is processed.

### Important Bit Operations

  -----------------------------------------------------------------------------
  Operation               Expression                    Meaning
  ----------------------- ----------------------------- -----------------------
  Set a bit               `mask \| (1 << i)`            Mark node `i` processed

  Check a bit             `mask & (1 << i)`             Check whether node `i`
                                                        is processed

  Count set bits          `popcount(mask)`              Count processed nodes

  Check prerequisites     `(mask & pre[i]) == pre[i]`   All prerequisites are
                                                        processed

  Add a node              `mask \| (1 << i)`            Generate next state
  -----------------------------------------------------------------------------

### Full Mask

When all nodes are processed:

\[ FULL=(1\<\<n)-1 \]

For `n = 3`:

``` text
FULL = 111
```

The final answer is the DP value at this mask.

------------------------------------------------------------------------

# 🚀 Approach 1: Bottom-Up Bitmask DP

`<sub>`{=html}Recommended approach`</sub>`{=html}

## 1. How to Think About the Problem

Ask: **What information do we need after processing some nodes?**

We need:

-   The set of processed nodes.
-   The maximum profit obtained by reaching that set.

Define:

\[
dp\[mask\]=`\text{maximum profit after processing exactly the nodes in mask}`{=tex}
\]

Initially, no node is processed:

\[ dp\[0\]=0 \]

All other states are initially unreachable.

For each reachable state, try every unprocessed node whose prerequisites
have already been satisfied.

If node `v` is selected next:

\[ position=popcount(mask)+1 \]

Its contribution is:

\[ score\[v\]`\times `{=tex}position \]

The next state is:

\[ nextMask=mask\|(1\<\<v) \]

Transition:

\[ `\boxed{
dp[nextMask]=\max(dp[nextMask],dp[mask]+score[v]\times(position))
}`{=tex} \]

The final answer is:

\[ `\boxed{dp[(1<<n)-1]}`{=tex} \]

## 2. Algorithm

### Step 1: Build Prerequisite Bitmasks

``` cpp
vector<int> pre(n, 0);

for (auto& edge : edges) {
    int u = edge[0];
    int v = edge[1];

    pre[v] |= (1 << u);
}
```

### Step 2: Initialize DP

``` cpp
int totalMasks = 1 << n;

vector<int> dp(totalMasks, -1);
dp[0] = 0;
```

`-1` represents an unreachable state. All valid profits are
non-negative.

### Step 3: Iterate Through All Masks

``` cpp
for (int mask = 0; mask < totalMasks; mask++)
```

Skip unreachable states:

``` cpp
if (dp[mask] == -1) {
    continue;
}
```

### Step 4: Calculate the Next Position

``` cpp
int position = __builtin_popcount((unsigned)mask) + 1;
```

### Step 5: Try Every Unprocessed Node

Skip a node that is already selected:

``` cpp
if (mask & (1 << v)) {
    continue;
}
```

Check that all prerequisites are selected:

``` cpp
if ((mask & pre[v]) != pre[v]) {
    continue;
}
```

### Step 6: Update the Next State

``` cpp
int nextMask = mask | (1 << v);

dp[nextMask] = max(
    dp[nextMask],
    dp[mask] + score[v] * position
);
```

### Step 7: Return the Full State

``` cpp
return dp[totalMasks - 1];
```

## 3. DP State and Transition

**State:**

\[
dp\[mask\]=`\text{best profit after processing the subset represented by mask}`{=tex}
\]

**Base case:**

\[ dp\[0\]=0 \]

**Eligibility conditions:**

\[ (mask&(1\<\<v))=0 \]

\[ (mask&pre\[v\])=pre\[v\] \]

**Transition:**

\[ dp\[mask\|(1\<\<v)\] = `\max`{=tex}`\left`{=tex}(
dp\[mask\|(1\<\<v)\],
dp\[mask\]+score\[v\]`\times`{=tex}(popcount(mask)+1) `\right`{=tex}) \]

**Final state:**

\[ `\boxed{dp[(1<<n)-1]}`{=tex} \]

## 4. C++ Code

``` cpp
// Approach-1 (Bottom-Up Bitmask Dynamic Programming)
// T.C : O(n * 2^n)
// S.C : O(2^n)

class Solution {
public:
    int maxProfit(int n, vector<vector<int>>& edges, vector<int>& score) {

        // Build prerequisite bitmasks.
        vector<int> pre(n, 0);

        for (auto& edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        // Initialize DP.
        int totalMasks = 1 << n;

        vector<int> dp(totalMasks, -1);
        dp[0] = 0;

        // Process every subset.
        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Next available 1-based position.
            int position = __builtin_popcount((unsigned)mask) + 1;

            // Try selecting every available node.
            for (int v = 0; v < n; v++) {

                // Already processed.
                if (mask & (1 << v)) {
                    continue;
                }

                // Not all prerequisites are processed.
                if ((mask & pre[v]) != pre[v]) {
                    continue;
                }

                int nextMask = mask | (1 << v);

                int newProfit = dp[mask] + score[v] * position;

                dp[nextMask] = max(dp[nextMask], newProfit);
            }
        }

        return dp[totalMasks - 1];
    }
};
```

## 5. Why Bottom-Up DP Works

Every transition changes exactly one unset bit into a set bit.

Therefore, the number of processed nodes increases by one, and the
resulting mask is numerically greater than the current mask.

Iterating masks in increasing order ensures that a state is processed
after all states that can lead to it.

For each state, we retain the best profit among all valid ways of
reaching it. Any inferior way of reaching the same state can be
discarded because future choices depend only on the processed set.

------------------------------------------------------------------------

# ⚡ Approach 2: Top-Down Bitmask DP with Memoization

## 1. How to Think About the Problem

Approach 1 builds subsets iteratively. We can express the same decision
process recursively.

Define:

\[ solve(mask) \]

as the maximum additional profit obtainable after the nodes in `mask`
have already been processed.

If all nodes have been processed:

\[ solve(FULL)=0 \]

Otherwise, try every unprocessed node whose prerequisites are satisfied.

The next position is:

\[ popcount(mask)+1 \]

For every valid next node `v`:

\[ solve(mask)= `\max`{=tex}\_v `\left`{=tex}(
score\[v\]`\times`{=tex}(popcount(mask)+1) + solve(mask\|(1\<\<v))
`\right`{=tex}) \]

Memoization ensures each mask is computed only once.

## 2. Algorithm

1.  Build the prerequisite bitmask for every node.
2.  Create a memoization array of size `2^n`.
3.  Start recursion with `solve(0)`.
4.  If the full mask is reached, return zero.
5.  If the state is already memoized, return its stored value.
6.  Try every available node and calculate its contribution.
7.  Store and return the maximum result.

## 3. C++ Code

``` cpp
// Approach-2 (Top-Down Bitmask DP + Memoization)
// T.C : O(n * 2^n)
// S.C : O(2^n + n)

class SolutionMemo {
private:
    int n;
    int full;
    vector<int> pre;
    vector<int> memo;
    vector<int> score;

    int solve(int mask) {

        // All nodes have been processed.
        if (mask == full) {
            return 0;
        }

        // Return an already computed state.
        if (memo[mask] != -1) {
            return memo[mask];
        }

        int position = __builtin_popcount((unsigned)mask) + 1;
        int best = 0;

        // Try every unprocessed node.
        for (int v = 0; v < n; v++) {

            if (mask & (1 << v)) {
                continue;
            }

            // Check all prerequisites.
            if ((mask & pre[v]) != pre[v]) {
                continue;
            }

            int nextMask = mask | (1 << v);

            int currentProfit =
                score[v] * position + solve(nextMask);

            best = max(best, currentProfit);
        }

        return memo[mask] = best;
    }

public:
    int maxProfit(int n, vector<vector<int>>& edges, vector<int>& score) {

        this->n = n;
        this->score = score;

        full = (1 << n) - 1;

        // Build prerequisite masks.
        pre.assign(n, 0);

        for (auto& edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        memo.assign(1 << n, -1);

        return solve(0);
    }
};
```

## 4. Why Top-Down DP Works

The processed set determines:

-   Which nodes remain.
-   Which remaining nodes are available.
-   The next position.

Therefore, the future maximum profit depends only on `mask`, not on the
order used to reach it.

Memoization stores the answer for every state and prevents repeated
calculations.

Because the input is a DAG, a valid topological ordering exists and the
recursion can reach the full mask.

------------------------------------------------------------------------

# 📊 Approach Comparison

  -----------------------------------------------------------------------
  Criteria                Approach 1              Approach 2
  ----------------------- ----------------------- -----------------------
  Technique               Bottom-Up Bitmask DP    Top-Down Bitmask DP

  Processing Style        Iterative               Recursive

  State                   Processed node set      Processed node set

  Transition              Add an available node   Choose an available
                                                  node

  Storage                 DP array                Memo array

  Time Complexity         O(n × 2ⁿ)               O(n × 2ⁿ)

  Space Complexity        O(2ⁿ)                   O(2ⁿ + n)

  Main Advantage          No recursion overhead   Natural recursive
                                                  formulation
  -----------------------------------------------------------------------

### Which Approach Should Be Preferred?

**Approach 1 --- Bottom-Up Bitmask DP** is recommended because:

1.  It avoids recursive function-call overhead.
2.  It uses a direct iterative transition.
3.  The progression of subsets is easy to follow.
4.  It has a straightforward implementation.
5.  It uses O(2ⁿ) DP storage.

Approach 2 is useful for understanding the recurrence and practicing
memoized recursion.

------------------------------------------------------------------------

# 🎨 Visual Explanation

Consider:

``` text
n = 3
edges = [[0,1],[0,2]]
score = [1,6,3]
```

The graph:

``` text
       0
      / \
     1   2
```

### Initial State

``` text
mask = 000
processed nodes = {}
position = 1
profit = 0
```

Only node `0` is available.

Select node `0`:

``` text
mask = 001
processed nodes = {0}
next position = 2
profit = 1
```

Now nodes `1` and `2` are available.

### Choice 1: Select Node 1 First

Node `1` receives position `2`:

\[ 6`\times2`{=tex}=12 \]

Node `2` receives position `3`:

\[ 3`\times3`{=tex}=9 \]

Total:

\[ 1+12+9=22 \]

### Choice 2: Select Node 2 First

Node `2` receives position `2`:

\[ 3`\times2`{=tex}=6 \]

Node `1` receives position `3`:

\[ 6`\times3`{=tex}=18 \]

Total:

\[ 1+6+18=`\boxed{25}`{=tex} \]

The second ordering gives the maximum profit.

------------------------------------------------------------------------

# 🧪 Detailed Dry Run

Input:

``` text
n = 3
edges = [[0,1],[0,2]]
score = [1,6,3]
```

### Step 1: Build Prerequisite Masks

For edge `0 → 1`:

``` text
pre[1] = 001
```

For edge `0 → 2`:

``` text
pre[2] = 001
```

    Node Prerequisites   Mask
  ------ --------------- ------
       0 None            000
       1 0               001
       2 0               001

### Step 2: Initialize DP

There are:

\[ 2\^3=8 \]

possible masks.

``` text
dp[000] = 0
All other states = -1
```

### Step 3: Process Mask `000`

Processed nodes: `{}`

Next position:

\[ popcount(000)+1=1 \]

Only node `0` is available.

Select node `0`:

\[ profit=0+(1`\times1`{=tex})=1 \]

New mask:

``` text
001
```

Update:

``` text
dp[001] = 1
```

### Step 4: Process Mask `001`

Processed nodes: `{0}`

Next position:

\[ popcount(001)+1=2 \]

Available nodes: `1` and `2`.

**Select node 1:**

\[ profit=1+(6`\times2`{=tex})=13 \]

New mask `011`:

``` text
dp[011] = 13
```

**Select node 2:**

\[ profit=1+(3`\times2`{=tex})=7 \]

New mask `101`:

``` text
dp[101] = 7
```

### Step 5: Process Mask `011`

Processed nodes: `{0,1}`

Only node `2` remains.

Position:

\[ popcount(011)+1=3 \]

\[ profit=13+(3`\times3`{=tex})=22 \]

Update:

``` text
dp[111] = 22
```

### Step 6: Process Mask `101`

Processed nodes: `{0,2}`

Only node `1` remains.

Position:

\[ popcount(101)+1=3 \]

\[ profit=7+(6`\times3`{=tex})=25 \]

Update:

``` text
dp[111] = max(22,25) = 25
```

### Step 7: Final DP Result

  Mask    Processed Nodes     Maximum Profit
  ------- ----------------- ----------------
  `000`   `{}`                             0
  `001`   `{0}`                            1
  `011`   `{0,1}`                         13
  `101`   `{0,2}`                          7
  `111`   `{0,1,2}`                   **25**

Final answer:

\[ `\boxed{25}`{=tex} \]

------------------------------------------------------------------------

# 🧭 DP State Transition Diagram

``` mermaid
flowchart TD
    A["mask = 000<br/>profit = 0"] --> B["Select node 0<br/>position = 1"]
    B --> C["mask = 001<br/>profit = 1"]
    C --> D["Select node 1<br/>position = 2"]
    C --> E["Select node 2<br/>position = 2"]
    D --> F["mask = 011<br/>profit = 13"]
    E --> G["mask = 101<br/>profit = 7"]
    F --> H["Select node 2<br/>position = 3<br/>profit = 22"]
    G --> I["Select node 1<br/>position = 3<br/>profit = 25"]
    H --> J["mask = 111<br/>best = 25"]
    I --> J
```

Both paths reach the same final state. DP retains the maximum:

\[ dp\[111\]=`\max`{=tex}(22,25)=25 \]

------------------------------------------------------------------------

# ✅ Correctness Proof

We prove that the bottom-up Bitmask DP returns the maximum profit among
all valid topological orderings.

### Lemma 1: Every DP Transition Preserves Topological Validity

A transition adds node `v` only if:

1.  `v` has not already been processed.
2.  Every predecessor of `v` is already included in `mask`.

Therefore, every edge entering `v` comes from a node that has already
been processed.

Adding `v` next cannot violate a dependency.

Since the empty ordering is valid, every ordering represented by a
reachable DP state is valid.

### Lemma 2: Every Valid Topological Ordering Can Be Represented by DP Transitions

Consider any valid topological ordering.

Its first node must have no unprocessed predecessors, so the DP can
select it from the empty mask.

After selecting the first `k` nodes, the next node in the valid ordering
must have all its predecessors among those already selected.

Therefore, the DP can select that node next.

Repeating this argument shows that every valid topological ordering
corresponds to a sequence of valid DP transitions.

### Lemma 3: DP Stores the Maximum Profit for Every Processed Set

Initially, the empty mask has profit zero, which is optimal.

Assume the property holds for a state `mask`.

Every valid next node is considered. Its contribution is calculated
using the correct position:

\[ popcount(mask)+1 \]

The DP updates the resulting state with the maximum profit among all
ways of reaching it.

Therefore, the best profit is retained for every state.

By induction, this property holds for all reachable masks.

### Theorem

The full mask represents all nodes being processed.

Every valid topological ordering is represented by a DP path, and the DP
retains the maximum profit among all paths reaching each state.

Therefore:

\[ `\boxed{dp[(1<<n)-1]}`{=tex} \]

is the maximum possible profit among all valid topological orderings.

Hence, the algorithm is correct.

------------------------------------------------------------------------

# ⏱️ Complexity Analysis

Let:

-   `n` = number of nodes.
-   `m` = number of edges.
-   `2ⁿ` = number of possible subsets.

### 1. Building Prerequisite Masks

Every edge is processed once:

\[ O(n+m) \]

Since:

\[ m`\leq`{=tex}`\frac{n(n-1)}{2}`{=tex} \]

the preprocessing takes at most O(n²).

### 2. DP State Count

There are:

\[ 2\^n \]

possible masks.

### 3. Transitions Per State

For each mask, we examine at most `n` nodes.

Each eligibility check uses constant-time bitwise operations.

Therefore:

\[ O(n) \]

work per state.

### Overall Time Complexity

\[ O(n+m+n`\times2`{=tex}\^n) \]

The DP dominates:

\[ `\boxed{O(n\times2^n)}`{=tex} \]

### Overall Space Complexity

The DP array stores `2ⁿ` values, and the prerequisite array stores `n`
integers:

\[ O(2\^n+n) \]

The DP array dominates:

\[ `\boxed{O(2^n)}`{=tex} \]

------------------------------------------------------------------------

# 🧩 Edge Cases

  ----------------------------------------------------------------------------
  Case            Graph         Scores          Expected Result Explanation
  --------------- ------------- ------------- ----------------- --------------
  Single node     No edges      `[5]`                         5 Only one
                                                                possible
                                                                ordering

  Simple chain    `0 → 1 → 2`   `[2,3,4]`                    20 Only one valid
                                                                ordering

  No dependencies No edges      `[1,2,3]`                    14 Best order is
                                                                ascending
                                                                scores

  Multiple        `0 → 1`,      `[1,6,3]`                    25 Place node 2
  available nodes `0 → 2`                                       before node 1

  Independent     No edges      `[5,1,4]`                    27 Best order is
  nodes                                                         `[1,2,0]`

  Multiple        `0 → 2`,      `[2,5,3]`                    19 Node 2 must
  prerequisites   `1 → 2`                                       appear after
                                                                both
                                                                predecessors
  ----------------------------------------------------------------------------

------------------------------------------------------------------------

# ⚠️ Common Mistakes

### 1. Using Ordinary Topological Sort Only

Kahn's algorithm can produce a valid ordering, but an arbitrary valid
ordering may not maximize profit.

**Correction:** Use Bitmask DP to explore all valid choices while
retaining the best result for each subset.

### 2. Sorting Nodes by Score

A high-scoring node benefits from a later position, but dependencies may
force it to appear earlier.

**Correction:** Always check prerequisite masks before selecting a node.

### 3. Reversing the Prerequisite Direction

For an edge:

``` text
u → v
```

node `u` is a prerequisite of `v`.

Correct:

``` cpp
pre[v] |= (1 << u);
```

Incorrect:

``` cpp
pre[u] |= (1 << v);
```

### 4. Forgetting the 1-Based Position

The first node receives position `1`, not `0`.

Correct:

``` cpp
int position = __builtin_popcount((unsigned)mask) + 1;
```

### 5. Checking Only Whether a Node Has an Incoming Edge

A node with multiple predecessors is available only after all of them
have been processed.

Correct:

``` cpp
(mask & pre[v]) == pre[v]
```

### 6. Incorrect DP Initialization

If all states start at zero, unreachable states may incorrectly
participate in transitions.

Correct:

``` cpp
vector<int> dp(1 << n, -1);
dp[0] = 0;
```

### 7. Forgetting to Maximize

Multiple valid orders can reach the same mask.

Correct:

``` cpp
dp[nextMask] = max(dp[nextMask], newProfit);
```

### 8. Incorrect Final Mask

The final mask must have all `n` bits set:

``` cpp
int full = (1 << n) - 1;
```

------------------------------------------------------------------------

# ❓ Frequently Asked Questions

### Q1. Why is Bitmask DP suitable?

Because `n <= 22`, the number of subsets is manageable. A bitmask
compactly represents the processed nodes.

### Q2. Why do we not store the complete topological order in the DP state?

The set of processed nodes determines which remaining nodes are
available. The exact order of previously processed nodes does not affect
future eligibility or positions.

### Q3. Why is the next position `popcount(mask) + 1`?

Every set bit represents one processed node. If `k` nodes have been
processed, the next node occupies position `k + 1`.

### Q4. Why store prerequisites instead of only indegrees?

An indegree array is useful for ordinary topological sorting. Here, we
need to check whether all predecessors of a particular node belong to
the current processed set.

The prerequisite bitmask makes this check efficient:

``` cpp
(mask & pre[v]) == pre[v]
```

### Q5. Can we use `int` for the answer?

The maximum possible profit is bounded by:

\[ 10\^5`\times`{=tex}(1+2+`\cdots`{=tex}+22) \]

\[ =10\^5`\times253`{=tex}=25,300,000 \]

This fits in a signed 32-bit integer.

### Q6. Why use `-1` for unvisited DP states?

All node scores are positive, so every valid partial profit is
non-negative. Thus, `-1` safely indicates an unreachable or uncomputed
state.

### Q7. Why does increasing-mask iteration work?

Every transition changes one unset bit to a set bit. The resulting mask
is numerically larger than the original mask, so it will be processed
later.

### Q8. Is this a shortest-path problem?

It can be viewed as a maximum-weight path problem on a state graph:

-   Each bitmask is a state.
-   Each valid node selection is a directed transition.
-   The transition weight is `score[node] × position`.

Because every transition adds one node, the state graph is acyclic.
Bitmask DP calculates the maximum path value.

------------------------------------------------------------------------

# 🎤 Interview Explanation

"We are given a DAG and a score for each node. We need to find a valid
topological ordering that maximizes the sum of each node's score
multiplied by its 1-based position.

A normal topological sort is not enough because multiple valid choices
may exist, and different choices can produce different profits.

Since the number of nodes is at most 22, I use Bitmask Dynamic
Programming.

Each bit in a mask indicates whether the corresponding node has already
been processed.

I precompute a prerequisite bitmask for every node. A node can be
selected if it has not been processed and all its prerequisite bits are
already set in the current mask.

I define `dp[mask]` as the maximum profit obtainable after processing
exactly the nodes represented by that mask.

The next position is `popcount(mask) + 1`. If I select node `v`, I add
`score[v] * position` and update the new mask.

Finally, the answer is the DP value for the mask containing all nodes.

The time complexity is O(n × 2ⁿ), and the space complexity is O(2ⁿ)."

------------------------------------------------------------------------

# 🏆 Key Takeaways

  Concept                Role in the Solution
  ---------------------- -----------------------------------------------
  Graph Theory           Represents node dependencies
  Topological Ordering   Ensures every prerequisite is processed first
  Bitmask DP             Represents processed-node subsets
  Bit Manipulation       Checks node availability efficiently
  Dynamic Programming    Retains the maximum profit for each subset

### Pattern Recognition

Whenever a problem contains:

-   A small number of elements, usually around 20.
-   A requirement to choose an ordering or sequence.
-   Dependency constraints between elements.
-   A cost or profit depending on the current position.
-   Many ways to reach the same selected subset.

Consider:

\[ `\boxed{\text{Bitmask Dynamic Programming}}`{=tex} \]

A useful state definition is:

\[ `\boxed{dp[mask]=\text{Best answer for the selected subset}}`{=tex}
\]

The next position is often:

\[ `\boxed{popcount(mask)+1}`{=tex} \]

### Final Complexity

\[ `\boxed{\text{Time: }O(n\times2^n)}`{=tex} \]

\[ `\boxed{\text{Space: }O(2^n)}`{=tex} \]

**Recommended Solution:** Bottom-Up Bitmask Dynamic Programming.

------------------------------------------------------------------------

⭐ If you found this explanation useful, consider giving this repository
a star!

**Happy Coding! 🚀**
