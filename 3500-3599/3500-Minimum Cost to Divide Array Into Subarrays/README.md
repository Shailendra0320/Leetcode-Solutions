<div align="center">

# 3500. Minimum Cost to Divide Array Into Subarrays

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

**Hard · Dynamic Programming · Prefix Sum · Convex Hull Trick**

</div>

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Examples](#3-examples)
4. [Constraints](#4-constraints)
5. [Important Observations](#5-important-observations)
6. [Mathematical Formulation](#6-mathematical-formulation)
7. [Approach 1 — Prefix Sum + Dynamic Programming](#7-approach-1--prefix-sum--dynamic-programming)
8. [Approach 2 — Dynamic Programming + Convex Hull Trick](#8-approach-2--dynamic-programming--convex-hull-trick)
9. [Complete Java Solutions](#9-complete-java-solutions)
10. [Complete C++ Solutions](#10-complete-c-solutions)
11. [Complete Python Solutions](#11-complete-python-solutions)
12. [Dry Run](#12-dry-run)
13. [Correctness Proof](#13-correctness-proof)
14. [Complexity Comparison](#14-complexity-comparison)
15. [Edge Cases](#15-edge-cases)
16. [Common Mistakes](#16-common-mistakes)
17. [Interview Explanation](#17-interview-explanation)
18. [Key Takeaways](#18-key-takeaways)

---

## 1. Problem Overview

You are given two arrays:

- `nums`: values used to determine the prefix contribution of each subarray.
- `cost`: weights whose sum over a subarray determines its multiplier.
- `k`: a fixed additional charge that depends on the subarray's position in the partition.

You must divide the entire array into contiguous, non-empty subarrays while minimizing the sum of their costs.

The challenge is that the cost of a subarray depends not only on its own elements, but also on:

- The prefix sum of `nums` through the subarray's right endpoint.
- The subarray's one-based position in the partition.
- The sum of `cost` inside that subarray.

A direct state that tracks both the current position and the number of already-created subarrays leads to an unnecessarily large DP. The key observation is that the `k * numberOfSubarrays` contribution can be redistributed across the `cost` values. This removes the partition-count dimension.

We will develop two solutions:

1. **Prefix Sum + Dynamic Programming:** straightforward and easy to understand, with `O(n^2)` time.
2. **Dynamic Programming + Convex Hull Trick:** uses monotonic prefix sums to optimize transitions to `O(n)` time.

---

## 2. Problem Statement

Given two integer arrays `nums` and `cost` of equal length, and an integer `k`, split `nums` into contiguous non-empty subarrays.

If a subarray is the `i-th` subarray in the partition and covers indices `[l, r]`, its cost is:

\[
\left(\sum_{x=0}^{r} nums[x] + k \cdot i\right)
\cdot
\left(\sum_{x=l}^{r} cost[x]\right)
\]

The subarray index `i` is one-based.

Return the minimum possible sum of the costs of all subarrays.

**Important:** The `nums` contribution is a prefix sum beginning at index `0`, not merely the sum of the current subarray.

---

## 3. Examples

### Example 1

**Input:**

```text
nums = [3,1,4]
cost = [4,6,6]
k = 1
```

**Output:**

```text
110
```

**Explanation:**

One optimal partition is `[3,1]` and `[4]`.

- First subarray `[3,1]`:
  - Prefix sum of `nums` through its end = `3 + 1 = 4`.
  - Subarray number = `1`.
  - Sum of its `cost` values = `4 + 6 = 10`.
  - Cost = `(4 + 1 * 1) * 10 = 50`.

- Second subarray `[4]`:
  - Prefix sum of `nums` through its end = `3 + 1 + 4 = 8`.
  - Subarray number = `2`.
  - Sum of its `cost` values = `6`.
  - Cost = `(8 + 1 * 2) * 6 = 60`.

Total:

\[
50 + 60 = 110
\]

### Example 2

**Input:**

```text
nums = [4,8,5,1,14,2,2,12,1]
cost = [7,2,8,4,2,2,1,1,2]
k = 7
```

**Output:**

```text
985
```

**Explanation:**

One optimal partition is:

```text
[4,8,5,1] | [14,2,2] | [12,1]
```

The three subarray costs are:

- First subarray: `525`
- Second subarray: `250`
- Third subarray: `210`

Therefore:

\[
525 + 250 + 210 = 985
\]

---

## 4. Constraints

```text
1 <= nums.length <= 1000
cost.length == nums.length
1 <= nums[i], cost[i] <= 1000
1 <= k <= 1000
```

### Constraint observations

- `n` is at most `1000`, so an `O(n^2)` DP is practical.
- All input values are positive.
- Prefix sums are increasing.
- The answer can exceed the 32-bit signed integer range.
- Use `long` in Java, `long long` in C++, and Python's integer type.

---

## 5. Important Observations

### Observation 1: Every subarray is contiguous

A partition is completely determined by its cut positions. If a subarray ends at index `r`, the next subarray must begin at `r + 1`.

### Observation 2: Prefix sums make segment sums constant-time

Define:

\[
S[i] = \sum_{x=0}^{i-1} nums[x]
\]

\[
C[i] = \sum_{x=0}^{i-1} cost[x]
\]

Both arrays have length `n + 1`, and:

\[
S[0] = C[0] = 0
\]

For a segment `[l, r]`:

\[
\sum_{x=0}^{r} nums[x] = S[r+1]
\]

\[
\sum_{x=l}^{r} cost[x] = C[r+1] - C[l]
\]

### Observation 3: The subarray number is the difficult part

A direct recurrence might track how many subarrays have already been formed. That would create a second DP dimension.

Instead, we can charge the `k` contribution in a different way.

### Observation 4: Redistribute the `k` contribution

Suppose a partition has `m` subarrays. Consider an element at index `x`, belonging to the `t-th` subarray.

That element's `cost[x]` is multiplied by `k * t` in the original expression.

Equivalently, its `cost[x]` receives an additional charge of `k` once for every subarray that starts at or before `x`.

There are exactly `t` such subarrays: the first subarray and each later subarray up to the one containing `x`.

Therefore, instead of charging `k * t * cost[x]` inside the `t-th` segment, we can charge `k * cost[x]` to every segment-start decision whose starting index is at or before `x`.

For a segment beginning at index `l`, this contribution is:

\[
k \cdot \sum_{x=l}^{n-1} cost[x]
\]

That is:

\[
k \cdot (C[n] - C[l])
\]

This transformation removes the need to explicitly track the segment number.

---

## 6. Mathematical Formulation

Let:

- `S[i]` = prefix sum of `nums` before index `i`.
- `C[i]` = prefix sum of `cost` before index `i`.
- `n` = array length.

Consider choosing the first subarray of a suffix beginning at index `i` and ending at index `j - 1`.

Its ordinary `nums` contribution is:

\[
S[j]
\]

Its `cost` sum is:

\[
C[j] - C[i]
\]

After redistributing the `k` contribution, the charge associated with starting this segment at `i` is:

\[
k(C[n] - C[i])
\]

Define:

\[
dp[i] = \text{minimum cost to partition the suffix } nums[i \ldots n-1]
\]

The base case is:

\[
dp[n] = 0
\]

If the first segment of the suffix `[i, n-1]` ends at `j-1`, the remaining suffix starts at `j`.

Thus:

\[
dp[i] =
\min_{i < j \le n}
\left[
S[j](C[j]-C[i])
+
k(C[n]-C[i])
+
dp[j]
\right]
\]

This recurrence is the foundation of both approaches.

### Why is this equivalent to the original cost?

For a fixed partition, an element in the `t-th` segment belongs to the suffix of exactly `t` segment starts.

Each such segment start contributes `k * cost[x]` through its suffix-cost charge. Therefore, the total additional charge on that element is exactly:

\[
k \cdot t \cdot cost[x]
\]

This is precisely the original `k * i` part of the segment cost.

---

## 7. Approach 1 — Prefix Sum + Dynamic Programming

<badge color="success">Recommended for clarity</badge>

### Intuition

We process suffixes from right to left.

At position `i`, try every possible ending position for the first segment of the remaining suffix.

If the segment ends just before `j`, then:

- Its `nums` prefix contribution is `S[j]`.
- Its `cost` sum is `C[j] - C[i]`.
- Its redistributed `k` contribution is `k * (C[n] - C[i])`.
- The remaining optimal cost is `dp[j]`.

Take the minimum over all possible `j`.

### DP State

\[
dp[i] = \text{minimum cost to divide the suffix starting at } i
\]

### Base Case

\[
dp[n] = 0
\]

An empty suffix requires no subarrays and has zero cost.

### Transition

\[
dp[i] =
\min_{j=i+1}^{n}
\left(
S[j](C[j]-C[i])
+
k(C[n]-C[i])
+
dp[j]
\right)
\]

### Iteration Order

Compute:

```text
dp[n] = 0

for i = n - 1 down to 0:
    try every j from i + 1 to n
```

Every state `dp[j]` is already calculated because `j > i`.

### Algorithm

1. Build the prefix sum array `S` for `nums`.
2. Build the prefix sum array `C` for `cost`.
3. Initialize `dp[n] = 0`.
4. Iterate `i` from `n - 1` down to `0`.
5. For each `i`, iterate `j` from `i + 1` to `n`.
6. Calculate the cost of choosing `[i, j - 1]` as the first segment.
7. Update `dp[i]` with the minimum transition.
8. Return `dp[0]`.

### Pseudocode

```text
S = prefix sums of nums
C = prefix sums of cost

dp[n] = 0

for i from n - 1 down to 0:
    dp[i] = infinity

    for j from i + 1 to n:
        segmentCost =
            S[j] * (C[j] - C[i])
            + k * (C[n] - C[i])

        dp[i] = min(dp[i], segmentCost + dp[j])

return dp[0]
```

### Complexity Analysis

There are `n` DP states.

For each state, we examine at most `n` possible next boundaries.

- **Time Complexity:** `O(n^2)`
- **Space Complexity:** `O(n)` for prefix sums and DP.

Since `n <= 1000`, this approach is efficient enough for the given constraints.

---

## 8. Approach 2 — Dynamic Programming + Convex Hull Trick

<badge color="success">Optimal time complexity</badge>

For a second formulation, define:

\[
f[i] = \text{minimum cost to partition the prefix } nums[0 \ldots i-1]
\]

The first `i` elements are partitioned into some number of segments. The final segment starts at index `p` and ends at `i-1`.

After redistributing the `k` contribution, the transition is:

\[
f[i] =
\min_{0 \le p < i}
\left[
f[p] + S[i](C[i]-C[p]) + k(C[n]-C[p])
\right]
\]

Expand and group the terms:

\[
f[i] =
S[i]C[i] + kC[n]
+
\min_{0 \le p < i}
\left[
-C[p]S[i] + f[p] - kC[p]
\right]
\]

For every previous boundary `p`, define a line:

\[
m_p = -C[p]
\]

\[
b_p = f[p] - kC[p]
\]

Then:

\[
f[i] = S[i]C[i] + kC[n] + \min_{p<i}(m_p S[i] + b_p)
\]

This is a minimum line-query problem.

### Why Convex Hull Trick works

All values in `nums` and `cost` are positive.

Therefore:

- `S[i]` is strictly increasing.
- `C[i]` is strictly increasing.
- As we process `i` from left to right, inserted slopes `-C[p]` are strictly decreasing.
- Query coordinates `S[i]` are strictly increasing.

Both line insertion and query order are monotonic. We can maintain a convex hull with a moving pointer and remove obsolete lines from the back.

This gives amortized constant time per insertion and query.

### Line representation

A line is:

\[
y = mx + b
\]

For a previous partition boundary `p`:

```text
slope     = -C[p]
intercept = f[p] - k * C[p]
```

At position `i`, query the minimum line at:

```text
x = S[i]
```

Then:

```text
f[i] = S[i] * C[i] + k * C[n] + minimumLineValue
```

### Algorithm

1. Build prefix sums `S` and `C`.
2. Set `f[0] = 0`.
3. Insert the line for boundary `p = 0`: `(slope = 0, intercept = 0)`.
4. Process `i` from `1` to `n`.
5. Query the hull at `x = S[i]`.
6. Calculate `f[i]`.
7. Insert the line for boundary `p = i`.
8. Remove obsolete lines using cross multiplication.
9. Return `f[n]`.

### Monotonic hull maintenance

For three lines with slopes in decreasing order:

\[
m_1 > m_2 > m_3
\]

The middle line is unnecessary when:

\[
(b_3-b_1)(m_1-m_2)
\le
(b_2-b_1)(m_1-m_3)
\]

This comparison uses integer cross multiplication instead of floating-point intersection coordinates.

### Complexity Analysis

Each line is inserted once and removed at most once. The query pointer only moves forward.

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(n)`

This is the optimal approach for the problem.

---

## 9. Complete Java Solutions

### Approach 1 — Prefix Sum + Dynamic Programming

**T.C:** `O(n^2)`  
**S.C:** `O(n)`

```java
import java.util.*;

class Solution {

    // Approach-1 (Prefix Sum + Dynamic Programming)
    // T.C: O(n^2)
    // S.C: O(n)

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);

        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j <= n; j++) {

                long segmentCost =
                    prefixNums[j] * (prefixCost[j] - prefixCost[i])
                    + (long) k * (prefixCost[n] - prefixCost[i]);

                dp[i] = Math.min(dp[i], segmentCost + dp[j]);
            }
        }

        return dp[0];
    }
}
```

### Approach 2 — DP + Convex Hull Trick

**T.C:** `O(n)`  
**S.C:** `O(n)`

```java
import java.util.*;

class Solution2 {

    // Approach-2 (Dynamic Programming + Convex Hull Trick)
    // T.C: O(n)
    // S.C: O(n)

    static class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long value(long x) {
            return m * x + b;
        }
    }

    private boolean obsolete(Line a, Line b, Line c) {
        return (c.b - a.b) * (a.m - b.m)
             <= (b.b - a.b) * (a.m - c.m);
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        ArrayList<Line> hull = new ArrayList<>();
        hull.add(new Line(0, 0)); // p = 0

        int head = 0;

        for (int i = 1; i <= n; i++) {
            long x = prefixNums[i];

            while (head + 1 < hull.size()
                    && hull.get(head + 1).value(x)
                    <= hull.get(head).value(x)) {
                head++;
            }

            dp[i] = prefixNums[i] * prefixCost[i]
                    + (long) k * prefixCost[n]
                    + hull.get(head).value(x);

            Line next = new Line(
                -prefixCost[i],
                dp[i] - (long) k * prefixCost[i]
            );

            while (hull.size() - head >= 2
                    && obsolete(
                        hull.get(hull.size() - 2),
                        hull.get(hull.size() - 1),
                        next
                    )) {
                hull.remove(hull.size() - 1);
            }

            hull.add(next);
        }

        return dp[n];
    }
}
```

**Submission note:** Submit either `Solution` or `Solution2` after renaming the selected class to `Solution`.

---

## 10. Complete C++ Solutions

### Approach 1 — Prefix Sum + Dynamic Programming

**T.C:** `O(n^2)`  
**S.C:** `O(n)`

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Prefix Sum + Dynamic Programming)
    // T.C: O(n^2)
    // S.C: O(n)

    long long minimumCost(vector<int>& nums,
                          vector<int>& cost,
                          int k) {

        int n = nums.size();

        vector<long long> prefixNums(n + 1, 0);
        vector<long long> prefixCost(n + 1, 0);

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        vector<long long> dp(n + 1, LLONG_MAX);
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j <= n; j++) {

                long long segmentCost =
                    prefixNums[j] * (prefixCost[j] - prefixCost[i])
                    + 1LL * k * (prefixCost[n] - prefixCost[i]);

                dp[i] = min(dp[i], segmentCost + dp[j]);
            }
        }

        return dp[0];
    }
};
```

### Approach 2 — DP + Convex Hull Trick

**T.C:** `O(n)`  
**S.C:** `O(n)`

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution2 {

    struct Line {
        long long m, b;

        long long value(long long x) const {
            return m * x + b;
        }
    };

    bool obsolete(const Line& a,
                  const Line& b,
                  const Line& c) {

        return (c.b - a.b) * (a.m - b.m)
             <= (b.b - a.b) * (a.m - c.m);
    }

public:

    // Approach-2 (Dynamic Programming + Convex Hull Trick)
    // T.C: O(n)
    // S.C: O(n)

    long long minimumCost(vector<int>& nums,
                          vector<int>& cost,
                          int k) {

        int n = nums.size();

        vector<long long> prefixNums(n + 1, 0);
        vector<long long> prefixCost(n + 1, 0);

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        vector<long long> dp(n + 1, 0);
        vector<Line> hull;

        hull.push_back({0, 0}); // p = 0
        int head = 0;

        for (int i = 1; i <= n; i++) {
            long long x = prefixNums[i];

            while (head + 1 < (int)hull.size() &&
                   hull[head + 1].value(x) <= hull[head].value(x)) {
                head++;
            }

            dp[i] = prefixNums[i] * prefixCost[i]
                    + 1LL * k * prefixCost[n]
                    + hull[head].value(x);

            Line next = {
                -prefixCost[i],
                dp[i] - 1LL * k * prefixCost[i]
            };

            while ((int)hull.size() - head >= 2 &&
                   obsolete(hull[hull.size() - 2],
                            hull[hull.size() - 1],
                            next)) {
                hull.pop_back();
            }

            hull.push_back(next);
        }

        return dp[n];
    }
};
```

**Submission note:** Submit either `Solution` or `Solution2` after renaming the selected class to `Solution`.

---

## 11. Complete Python Solutions

### Approach 1 — Prefix Sum + Dynamic Programming

**T.C:** `O(n^2)`  
**S.C:** `O(n)`

```python
from typing import List

class Solution:

    # Approach-1 (Prefix Sum + Dynamic Programming)
    # T.C: O(n^2)
    # S.C: O(n)

    def minimumCost(
        self,
        nums: List[int],
        cost: List[int],
        k: int
    ) -> int:

        n = len(nums)

        prefix_nums = [0] * (n + 1)
        prefix_cost = [0] * (n + 1)

        for i in range(n):
            prefix_nums[i + 1] = prefix_nums[i] + nums[i]
            prefix_cost[i + 1] = prefix_cost[i] + cost[i]

        dp = [float("inf")] * (n + 1)
        dp[n] = 0

        for i in range(n - 1, -1, -1):
            for j in range(i + 1, n + 1):

                segment_cost = (
                    prefix_nums[j] * (prefix_cost[j] - prefix_cost[i])
                    + k * (prefix_cost[n] - prefix_cost[i])
                )

                dp[i] = min(dp[i], segment_cost + dp[j])

        return dp[0]
```

### Approach 2 — DP + Convex Hull Trick

**T.C:** `O(n)`  
**S.C:** `O(n)`

```python
from typing import List

class Solution2:

    # Approach-2 (Dynamic Programming + Convex Hull Trick)
    # T.C: O(n)
    # S.C: O(n)

    def minimumCost(
        self,
        nums: List[int],
        cost: List[int],
        k: int
    ) -> int:

        n = len(nums)

        prefix_nums = [0] * (n + 1)
        prefix_cost = [0] * (n + 1)

        for i in range(n):
            prefix_nums[i + 1] = prefix_nums[i] + nums[i]
            prefix_cost[i + 1] = prefix_cost[i] + cost[i]

        dp = [0] * (n + 1)

        # Each line is represented as (slope, intercept).
        hull = [(0, 0)]  # p = 0
        head = 0

        def value(line, x):
            return line[0] * x + line[1]

        def obsolete(a, b, c):
            return (
                (c[1] - a[1]) * (a[0] - b[0])
                <=
                (b[1] - a[1]) * (a[0] - c[0])
            )

        for i in range(1, n + 1):
            x = prefix_nums[i]

            while (
                head + 1 < len(hull)
                and value(hull[head + 1], x) <= value(hull[head], x)
            ):
                head += 1

            dp[i] = (
                prefix_nums[i] * prefix_cost[i]
                + k * prefix_cost[n]
                + value(hull[head], x)
            )

            new_line = (
                -prefix_cost[i],
                dp[i] - k * prefix_cost[i]
            )

            while (
                len(hull) - head >= 2
                and obsolete(hull[-2], hull[-1], new_line)
            ):
                hull.pop()

            hull.append(new_line)

        return dp[n]
```

**Submission note:** Submit either `Solution` or `Solution2` after renaming the selected class to `Solution`.

---

## 12. Dry Run

Consider Example 1:

```text
nums = [3, 1, 4]
cost = [4, 6, 6]
k = 1
```

### Step 1: Build prefix sums

| Index | `S[i]` | `C[i]` |
|---:|---:|---:|
| 0 | 0 | 0 |
| 1 | 3 | 4 |
| 2 | 4 | 10 |
| 3 | 8 | 16 |

### Step 2: Calculate suffix DP

Base case:

\[
dp[3] = 0
\]

For `i = 2`:

Only `j = 3` is possible.

\[
dp[2] = 8(16-10) + 1(16-10) + 0
\]

\[
dp[2] = 48 + 6 = 54
\]

For `i = 1`:

Try `j = 2`:

\[
4(10-4) + 1(16-4) + 54
= 24 + 12 + 54 = 90
\]

Try `j = 3`:

\[
8(16-4) + 1(16-4) + 0
= 96 + 12 = 108
\]

Therefore:

\[
dp[1] = 90
\]

For `i = 0`:

Try `j = 1`:

\[
3(4-0) + 1(16-0) + 90
= 12 + 16 + 90 = 118
\]

Try `j = 2`:

\[
4(10-0) + 1(16-0) + 54
= 40 + 16 + 54 = 110
\]

Try `j = 3`:

\[
8(16-0) + 1(16-0) + 0
= 128 + 16 = 144
\]

Therefore:

\[
dp[0] = \min(118, 110, 144) = 110
\]

### DP Table

| State | Minimum cost |
|---|---:|
| `dp[0]` | 110 |
| `dp[1]` | 90 |
| `dp[2]` | 54 |
| `dp[3]` | 0 |

**Final Answer:**

```text
110
```

The optimal partition is:

```text
[3, 1] | [4]
```

---

## 13. Correctness Proof

We prove that the DP recurrence returns the minimum possible partition cost.

### Lemma 1: The redistributed `k` contribution is equivalent to the original contribution

Consider an element at index `x` in the `t-th` subarray.

Exactly `t` subarrays begin at or before `x`. The redistributed charge adds `k * cost[x]` once for every such segment start.

Thus, the total additional charge for this element is:

\[
t \cdot k \cdot cost[x]
\]

This equals its contribution in the original formula, where the segment multiplier contains `k * t`.

Therefore, the redistributed formulation has exactly the same total cost as the original formulation for every fixed partition.

### Lemma 2: Every valid partition is represented by a DP transition

For a suffix beginning at `i`, every valid partition has a unique first segment `[i, j-1]`, where `i < j <= n`.

After that segment, the remaining elements form the suffix beginning at `j`.

The recurrence considers every such `j`, so it considers the first segment of every possible partition.

### Lemma 3: `dp[i]` is optimal if all later states are optimal

Assume that `dp[j]` is optimal for every `j > i`.

For any possible first segment `[i, j-1]`, the recurrence adds:

- The exact redistributed cost of that segment.
- The optimal cost `dp[j]` of partitioning the remaining suffix.

By Lemma 2, every valid partition is considered. Taking the minimum therefore selects the minimum possible cost for suffix `i`.

### Theorem

The base state `dp[n] = 0` is optimal because an empty suffix has no cost.

By processing states from right to left and applying Lemma 3, every state is optimal. In particular, `dp[0]` is the minimum cost to divide the complete array.

The Convex Hull Trick implementation evaluates the same recurrence while preserving the minimum over all candidate transitions. Therefore, both approaches return the correct answer.

---

## 14. Complexity Comparison

| Approach | Time Complexity | Space Complexity | Main Technique |
|---|---:|---:|---|
| Prefix Sum + DP | `O(n^2)` | `O(n)` | Suffix DP |
| DP + Convex Hull Trick | `O(n)` | `O(n)` | Monotonic CHT |

### Which approach should you use?

- Use **Approach 1** when you want the simplest implementation and an easy-to-explain recurrence.
- Use **Approach 2** when you want the optimal linear-time solution and are comfortable with Convex Hull Trick.

Because `n <= 1000`, the quadratic DP is already practical. The linear-time solution is a useful advanced optimization.

---

## 15. Edge Cases

### Case 1: Only one element

```text
nums = [5]
cost = [3]
k = 2
```

Only one subarray is possible.

\[
(5 + 2 \cdot 1) \cdot 3 = 21
\]

### Case 2: Every element is its own subarray

This is one valid partition. The DP considers it by repeatedly selecting the next index as the segment boundary.

### Case 3: The entire array is one subarray

This is also considered by the transition `j = n` from state `i = 0`.

### Case 4: Large values

Prefix sums and products can become large. Use 64-bit arithmetic in Java and C++.

### Case 5: Equal candidate line values

The hull query uses `<=` when advancing the pointer. If two consecutive lines have the same value at the current query point, either one gives the same result.

---

## 16. Common Mistakes

1. **Using the current segment's `nums` sum instead of the prefix sum.**  
   The formula uses `nums[0] + ... + nums[r]`.

2. **Using a zero-based subarray number.**  
   The original problem uses one-based indexing. The redistribution derivation avoids tracking this number explicitly.

3. **Forgetting the suffix cost term.**  
   The transformed transition must include `k * (C[n] - C[i])`.

4. **Using `C[j] - C[i]` incorrectly.**  
   This is the sum of `cost` in `[i, j-1]`.

5. **Initializing `dp[n]` incorrectly.**  
   The empty suffix has cost zero.

6. **Using 32-bit integer arithmetic.**  
   Products of prefix sums can exceed the `int` range.

7. **Applying the Convex Hull Trick without checking monotonicity.**  
   The linear deque optimization relies on positive input values, which make both prefix sums strictly increasing.

8. **Using floating-point intersections.**  
   Cross multiplication with integer arithmetic avoids precision problems.

9. **Inserting the wrong line.**  
   For state `j`, the line is:
   - Slope: `-(S[j] + k)`
   - Intercept: `dp[j] + S[j] * C[j]`

10. **Mixing the two DP formulations.**  
    The suffix recurrence and the line transformation must use the same prefix-sum indexing.

---

## 17. Interview Explanation

A concise way to explain this solution:

> I first use prefix sums for both arrays so that any segment's cost can be calculated in constant time. The direct DP defines `dp[i]` as the minimum cost to partition the suffix starting at `i`. A transition chooses the end of the first segment and adds the optimal cost of the remaining suffix.
>
> The challenge is the subarray index in the original cost formula. I remove that extra dimension by redistributing the `k` contribution: every segment starting at index `i` pays `k` times the sum of all remaining `cost` values. This gives an `O(n^2)` suffix DP.
>
> To optimize it, I expand the recurrence and express each possible next boundary as a line. Since all input values are positive, the prefix sums are monotonic, so line slopes and query coordinates are also monotonic. A monotonic Convex Hull Trick reduces the DP to `O(n)` time.

---

## 18. Key Takeaways

- Prefix sums turn repeated segment-sum calculations into `O(1)` operations.
- A carefully chosen DP state can eliminate an otherwise necessary dimension.
- The segment-index multiplier can be redistributed over suffix cost sums.
- The resulting suffix DP has a simple `O(n^2)` recurrence.
- Algebraic expansion reveals a line-query optimization.
- Monotonic prefix sums allow a deque-based Convex Hull Trick.
- Use 64-bit arithmetic for all prefix products and DP values.

### Final Recommendation

For understanding and explaining the problem, start with **Approach 1: Prefix Sum + DP**.

For the most efficient implementation, use **Approach 2: DP + Convex Hull Trick**, which runs in `O(n)` time and `O(n)` space.

---

**Problem:** [LeetCode 3500 — Minimum Cost to Divide Array Into Subarrays](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/)  
**Difficulty:** Hard  
**Primary Topics:** Array, Dynamic Programming, Prefix Sum, Convex Hull Trick
