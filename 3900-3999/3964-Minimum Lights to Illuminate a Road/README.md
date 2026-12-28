<div align="center">

# LeetCode Solutions

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-181717?style=for-the-badge&logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?style=for-the-badge&logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?style=for-the-badge&logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit%20Website-blue?style=for-the-badge&logo=google-chrome)](https://shailendra0320.github.io/shailendra-portfolio/)

</div>

---

# [3964. Minimum Lights to Illuminate a Road](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/)

![LeetCode](https://img.shields.io/badge/LeetCode-3964-orange?style=flat-square&logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow?style=flat-square)
![Topics](https://img.shields.io/badge/Topics-Array%20%7C%20Prefix%20Sum%20%7C%20Greedy-blue?style=flat-square)

------------------------------------------------------------------------

## 📌 Table of Contents

1.  [Problem Overview](#-problem-overview)
2.  [Problem Statement](#-problem-statement)
3.  [Examples](#-examples)
4.  [Constraints](#-constraints)
5.  [Understanding the Problem](#-understanding-the-problem)
6.  [Key Observations](#-key-observations)
7.  [Approach 1: Difference Array + Prefix Sum + Greedy
    Counting](#-approach-1-difference-array--prefix-sum--greedy-counting)
8.  [Approach 2: Difference Array + Greedy
    Placement](#-approach-2-difference-array--greedy-placement)
9.  [Approach Comparison](#-approach-comparison)
10. [Visual Explanation](#-visual-explanation)
11. [Dry Run](#-dry-run)
12. [Correctness Proof](#-correctness-proof)
13. [Complexity Analysis](#-complexity-analysis)
14. [Edge Cases](#-edge-cases)
15. [Common Mistakes](#-common-mistakes)
16. [Frequently Asked Questions](#-frequently-asked-questions)
17. [Interview Explanation](#-interview-explanation)
18. [Key Takeaways](#-key-takeaways)

------------------------------------------------------------------------

## 🔍 Problem Overview

  Property           Description
  ------------------ -------------------------------------
  Problem Number     3964
  Problem Name       Minimum Lights to Illuminate a Road
  Difficulty         Medium
  Platform           LeetCode
  Primary Topics     Array, Prefix Sum, Greedy
  Secondary Topics   Difference Array, Range Updates
  Time Complexity    O(n)
  Space Complexity   O(n)

------------------------------------------------------------------------

## 📝 Problem Statement

You are given an integer array `lights` of length `n`, representing
positions from `0` to `n - 1` on a road.

For every position `i`:

-   If `lights[i] = v`, where `v > 0`, there is a working bulb at
    position `i`.
-   This bulb illuminates every position from `max(0, i - v)` to
    `min(n - 1, i + v)`, inclusive.
-   If `lights[i] = 0`, there is no working bulb at that position.

A position is considered visible if at least one working bulb
illuminates it.

You are allowed to install additional bulbs at any position `j`.

Each additional bulb illuminates:

\[ \[`\max`{=tex}(0,j-1),`\min`{=tex}(n-1,j+1)\] \]

Return the minimum number of additional bulbs required to make every
position on the road visible.

------------------------------------------------------------------------

## 💡 Examples

### Example 1

**Input:**

``` text
lights = [0,0,0,0]
```

**Output:**

``` text
2
```

**Explanation:**

Initially, no position is illuminated.

We can install:

-   One additional bulb at position `1`, illuminating `[0, 1, 2]`.
-   One additional bulb at position `3`, illuminating `[2, 3]`.

All positions become visible using two additional bulbs.

### Example 2

**Input:**

``` text
lights = [0,0,0,2,0]
```

**Output:**

``` text
1
```

**Explanation:**

The existing bulb at position `3` has radius `2`.

Its illumination range is:

\[ \[`\max`{=tex}(0,3-2),`\min`{=tex}(4,3+2)\]=\[1,4\] \]

Only position `0` remains unilluminated.

Installing one additional bulb at position `1` illuminates `[0,1,2]`.

Therefore, the minimum number of additional bulbs required is `1`.

------------------------------------------------------------------------

## ⚙️ Constraints

\[ 1 `\leq `{=tex}n = lights.length `\leq 10`{=tex}\^5 \]

\[ 0 `\leq `{=tex}lights\[i\] `\leq `{=tex}n \]

An O(n²) solution is not suitable for the maximum input size. We aim for
O(n).

------------------------------------------------------------------------

## 🧠 Understanding the Problem

The problem can be divided into two smaller tasks.

**Task 1: Find positions already illuminated.**

Every existing bulb covers a continuous interval. We need to combine the
coverage of all existing bulbs efficiently.

**Task 2: Illuminate the remaining positions.**

An additional bulb covers at most three consecutive positions:

\[ \[j-1,j,j+1\] \]

Once existing coverage is known, we only need to cover the remaining
dark positions using as few additional bulbs as possible.

This leads to two techniques:

1.  Difference Array + Prefix Sum for calculating existing coverage.
2.  Greedy for minimizing additional bulbs.

------------------------------------------------------------------------

## 🔑 Key Observations

### 1. Existing Bulbs Illuminate Continuous Ranges

For a bulb at position `i` with radius `v`:

\[ L=`\max`{=tex}(0,i-v) \]

\[ R=`\min`{=tex}(n-1,i+v) \]

### 2. Difference Array Supports Efficient Range Updates

For an inclusive interval `[L, R]`, apply:

``` text
diff[L]++
diff[R + 1]--
```

After processing all bulbs, calculate the prefix sum. A positive running
coverage means the position is already illuminated.

### 3. Additional Bulbs Cover Three Consecutive Positions

An additional bulb at position `j` illuminates `j - 1`, `j`, and
`j + 1`.

### 4. Dark Segments Can Be Processed Independently

A maximal consecutive segment of dark positions can be covered
independently of the other dark segments. Existing illuminated positions
separate these segments sufficiently that one additional bulb cannot
cover dark positions on both sides.

### 5. Minimum Bulbs for a Dark Segment

For a dark segment of length `len`:

\[
MinimumBulbs=`\left`{=tex}`\lceil`{=tex}`\frac{len}{3}`{=tex}`\right`{=tex}`\rceil`{=tex}
\]

Using integer arithmetic:

\[ `\boxed{MinimumBulbs=\frac{len+2}{3}}`{=tex} \]

    Dark Segment Length   Minimum Additional Bulbs
  --------------------- --------------------------
                      1                          1
                      2                          1
                      3                          1
                      4                          2
                      5                          2
                      6                          2
                      7                          3
                      8                          3
                      9                          3

------------------------------------------------------------------------

# 🚀 Approach 1: Difference Array + Prefix Sum + Greedy Counting

`<sub>`{=html}Recommended approach`</sub>`{=html}

## 1. How to Think About the Problem

Each existing bulb illuminates a range. Marking every position inside
every range individually can be inefficient.

Instead, recognize that this is a range-update problem. A Difference
Array records each interval using two updates.

After calculating the coverage of every position, count consecutive dark
positions. Whenever a dark segment ends, add the minimum number of bulbs
required:

\[
`\left`{=tex}`\lceil`{=tex}`\frac{len}{3}`{=tex}`\right`{=tex}`\rceil`{=tex}
\]

## 2. Algorithm

### Step 1: Initialize the Difference Array

``` java
int[] diff = new int[n + 1];
```

The extra position allows updates at `r + 1`, including when the
interval reaches the end of the road.

### Step 2: Process Existing Bulbs

For each working bulb:

``` java
int v = lights[i];

if (v > 0) {
    int l = Math.max(0, i - v);
    int r = Math.min(n - 1, i + v);

    diff[l]++;
    diff[r + 1]--;
}
```

### Step 3: Calculate Prefix Sum

Maintain a running coverage:

``` java
coverage += diff[i];
```

-   `coverage > 0`: the position is illuminated.
-   `coverage == 0`: the position is dark.

### Step 4: Count Consecutive Dark Positions

Maintain `len`, the current dark segment length.

-   If the position is dark, increment `len`.
-   If it is illuminated, process the completed segment and reset `len`.

``` java
ans += (len + 2) / 3;
len = 0;
```

### Step 5: Process the Final Dark Segment

Use a sentinel at index `n` so a dark segment reaching the end is also
processed.

``` java
diff[n]++;
```

## 3. Difference Array Visualization

Suppose an existing bulb illuminates `[2, 5]` on a road of length `7`.

``` text
Position:  0  1  2  3  4  5  6
Coverage:  -  -  L  L  L  L  -
```

Difference Array:

``` text
Index:     0  1  2  3  4  5  6
diff:      0  0  1  0  0  0 -1
```

Prefix Sum:

``` text
Index:     0  1  2  3  4  5  6
Coverage:  0  0  1  1  1  1  0
```

## 4. Java Code

``` java
// Approach-1 (Difference Array + Prefix Sum + Greedy Counting)
// T.C : O(n)
// S.C : O(n)

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        // Sentinel to process the final dark segment.
        diff[n]++;

        int coverage = 0;
        int len = 0;
        int ans = 0;

        for (int i = 0; i <= n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}
```

## 5. Complexity Analysis

**Time Complexity: O(n)**

-   Building the Difference Array: O(n).
-   Calculating prefix sums and processing dark segments: O(n).

**Space Complexity: O(n)**

The Difference Array requires O(n) additional space.

------------------------------------------------------------------------

# ⚡ Approach 2: Difference Array + Greedy Placement

## 1. How to Think About the Problem

Instead of calculating the length of every dark segment, directly
simulate the optimal placement of additional bulbs.

Consider the leftmost position that is not illuminated.

We should place a bulb so that it covers this position and as many
positions to its right as possible.

If the leftmost uncovered position is `i`, placing a bulb at `i + 1`
covers:

\[ \[i,i+1,i+2\] \]

If `i` is the final road position, placing the bulb at `i` covers it.

This greedy placement covers the maximum possible number of consecutive
uncovered positions.

## 2. Algorithm

1.  Build the Difference Array for existing bulbs.
2.  Calculate prefix coverage while traversing the road.
3.  Maintain `nextFree`, the first position not covered by previously
    installed additional bulbs.
4.  If `coverage == 0` and `i >= nextFree`, install a bulb.
5.  Increment the answer and update `nextFree = i + 3`.
6.  Continue until every position has been processed.

## 3. Java Code

``` java
// Approach-2 (Difference Array + Greedy Placement)
// T.C : O(n)
// S.C : O(n)

class SolutionGreedy {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int coverage = 0;
        int nextFree = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0 && i >= nextFree) {
                ans++;
                nextFree = i + 3;
            }
        }

        return ans;
    }
}
```

## 4. Complexity Analysis

**Time Complexity: O(n)**

-   Difference Array construction: O(n).
-   Prefix Sum and Greedy traversal: O(n).

**Space Complexity: O(n)**

The Difference Array requires O(n) additional space.

------------------------------------------------------------------------

# 📊 Approach Comparison

  -----------------------------------------------------------------------
  Criteria                Approach 1              Approach 2
  ----------------------- ----------------------- -----------------------
  Main Technique          Difference Array +      Difference Array +
                          Prefix Sum              Greedy

  Dark Positions          Count consecutive       Handle first uncovered
                          segments                position

  Bulb Calculation        `(len + 2) / 3`         Install and skip three
                                                  positions

  Implementation          Mathematical            Simulation

  Time Complexity         O(n)                    O(n)

  Space Complexity        O(n)                    O(n)
  -----------------------------------------------------------------------

**Recommended Approach:** Approach 1. It is concise and makes the
minimum number of bulbs for each dark segment explicit.

------------------------------------------------------------------------

# 🎨 Visual Explanation

Consider:

``` text
lights = [0, 0, 0, 2, 0]
```

The existing bulb is at index `3` with radius `2`.

### Step 1: Existing Coverage

``` text
Index:       0   1   2   3   4
lights:      0   0   0   2   0
Coverage:    D   L   L   L   L
```

`D` = Dark position\
`L` = Illuminated position

### Step 2: Identify the Dark Segment

``` text
Dark segment: [0]
Length = 1
```

### Step 3: Calculate Additional Bulbs

\[
`\left`{=tex}`\lceil`{=tex}`\frac{1}{3}`{=tex}`\right`{=tex}`\rceil=1`{=tex}
\]

### Step 4: Install an Additional Bulb

Place a bulb at index `1`.

``` text
Index:       0   1   2   3   4
Coverage:    L   L   L   L   L
```

``` text
Answer = 1
```

------------------------------------------------------------------------

# 🧪 Dry Run

Consider:

``` text
lights = [0, 0, 0, 2, 0]
```

### Difference Array Construction

The existing bulb at index `3` illuminates `[1, 4]`.

Apply:

``` text
diff[1]++
diff[5]--
```

The sentinel adds one at index `5`:

``` text
diff[5]++
```

Difference Array:

``` text
Index:  0  1  2  3  4  5
diff:   0  1  0  0  0  0
```

### Prefix Sum and Segment Counting

  ------------------------------------------------------------------------------
         Index   Difference     Coverage Position       Dark Length       Answer
                                         Status                     
  ------------ ------------ ------------ ------------- ------------ ------------
             0            0            0 Dark                     1            0

             1            1            1 Illuminated              0            1

             2            0            1 Illuminated              0            1

             3            0            1 Illuminated              0            1

             4            0            1 Illuminated              0            1

             5            0            1 Sentinel                 0            1
  ------------------------------------------------------------------------------

At index `1`, the dark segment is completed.

\[ ans=ans+`\frac{1+2}{3}`{=tex}=1 \]

Final Answer:

``` text
1
```

------------------------------------------------------------------------

# ✅ Correctness Proof

### Lemma 1: The Difference Array Correctly Represents Existing Coverage

For every existing bulb, the algorithm applies a range update over its
exact illumination interval.

A Difference Array adds one at the beginning of the interval and
subtracts one immediately after its end.

Therefore, after taking prefix sums, the coverage value at every
position equals the number of existing bulbs illuminating that position.

A position is dark exactly when its coverage is zero.

### Lemma 2: A Dark Segment of Length `len` Requires at Least `ceil(len / 3)` Additional Bulbs

Every additional bulb illuminates at most three consecutive positions.

Therefore, fewer than:

\[
`\left`{=tex}`\lceil`{=tex}`\frac{len}{3}`{=tex}`\right`{=tex}`\rceil`{=tex}
\]

bulbs cannot cover the entire dark segment.

### Lemma 3: This Lower Bound Is Achievable

Divide a dark segment into consecutive groups of at most three
positions.

Place one bulb to cover each group. A group of three can be covered by
placing the bulb at its middle position; groups at the boundaries can be
covered by placing the bulb at a valid position within or adjacent to
the group.

Thus, exactly:

\[
`\left`{=tex}`\lceil`{=tex}`\frac{len}{3}`{=tex}`\right`{=tex}`\rceil`{=tex}
\]

bulbs are sufficient.

### Lemma 4: Different Dark Segments Can Be Optimized Independently

Two maximal dark segments are separated by at least one illuminated
position.

An interior illuminated position is covered by an existing bulb with
radius at least one, so its bulb also illuminates neighboring positions.
The separating illuminated region therefore prevents a single additional
bulb from reaching dark positions on both sides.

Thus, optimizing one dark segment cannot reduce the number of bulbs
required for another.

### Theorem

The algorithm correctly identifies every maximal dark segment using the
Difference Array and Prefix Sum.

For each segment, it adds the minimum possible number of additional
bulbs.

Since the segments can be optimized independently, summing their minimum
requirements produces the globally minimum number of additional bulbs.

Hence, the algorithm is correct.

------------------------------------------------------------------------

# ⏱️ Complexity Analysis

Let `n` be the length of `lights`.

  Operation                     Time Complexity
  ----------------------------- ------------------
  Initialize Difference Array   O(n)
  Process Existing Bulbs        O(n)
  Calculate Prefix Sum          O(n)
  Count Dark Segments           O(n)
  Calculate Final Answer        O(1) per segment

### Overall Time Complexity

\[ `\boxed{O(n)}`{=tex} \]

### Overall Space Complexity

\[ `\boxed{O(n)}`{=tex} \]

The algorithm uses one additional Difference Array of size `n + 1`.

------------------------------------------------------------------------

# 🧩 Edge Cases

  ------------------------------------------------------------------------
  Test Case        Input                  Expected Output Reason
  ---------------- ---------------- --------------------- ----------------
  Single dark      `[0]`                                1 One bulb is
  position                                                required

  Entire road dark `[0,0,0,0]`                          2 Four positions
                                                          need two bulbs

  All positions    `[1,1,1]`                            0 No additional
  illuminated                                             bulbs needed

  One large-radius `[3,0,0,0]`                          0 Existing bulb
  bulb                                                    covers the
                                                          entire road

  Two dark         `[0,0]`                              1 One bulb covers
  positions                                               both

  Three dark       `[0,0,0]`                            1 One bulb covers
  positions                                               all three

  Five dark        `[0,0,0,0,0]`                        2 Two bulbs are
  positions                                               sufficient

  Existing bulb at `[0,0,2]`                            0 Existing bulb
  the end                                                 covers the road
  ------------------------------------------------------------------------

------------------------------------------------------------------------

# ⚠️ Common Mistakes

1.  **Marking every position individually:** Nested loops can lead to
    O(n²). Use a Difference Array.
2.  **Forgetting to clamp the range:** Keep the interval between `0` and
    `n - 1`.
3.  **Incorrect range updates:** For inclusive `[l, r]`, use `diff[l]++`
    and `diff[r + 1]--`.
4.  **Forgetting the final dark segment:** Use a sentinel or explicitly
    process the remaining segment.
5.  **Using the wrong formula:** The required number is `(len + 2) / 3`.
6.  **Confusing existing and additional bulbs:** Existing bulbs have
    variable radii; additional bulbs have radius one.

------------------------------------------------------------------------

# ❓ Frequently Asked Questions

### Q1. Why do we use a Difference Array?

Each existing bulb illuminates a continuous interval. A Difference Array
represents each interval using only two updates.

### Q2. Why is the prefix sum necessary?

The Difference Array stores changes in coverage, not the actual coverage
at each position. The prefix sum reconstructs the number of bulbs
illuminating every position.

### Q3. Why does one additional bulb cover at most three positions?

An additional bulb at position `j` illuminates `j - 1`, `j`, and
`j + 1`.

### Q4. Why do we use `(len + 2) / 3`?

It is the integer equivalent of:

\[
`\left`{=tex}`\lceil`{=tex}`\frac{len}{3}`{=tex}`\right`{=tex}`\rceil`{=tex}
\]

### Q5. Can this problem be solved without a Difference Array?

Other interval-processing approaches are possible, but the Difference
Array provides a straightforward O(n) implementation.

### Q6. Which approach should be preferred in an interview?

Approach 1 is a good choice because it combines a standard range-update
technique with a simple greedy counting observation.

------------------------------------------------------------------------

# 🎤 Interview Explanation

"We are given a road where existing bulbs illuminate different ranges,
and we need to install the minimum number of additional bulbs to
illuminate every position.

My first observation is that each existing bulb contributes a continuous
range of coverage. Instead of marking every position in every range, I
use a Difference Array to perform range updates efficiently.

After calculating the prefix sum, I can determine whether each position
is already illuminated.

Next, I identify consecutive segments of dark positions. Since each
additional bulb illuminates at most three consecutive positions, a dark
segment of length `len` requires exactly `(len + 2) / 3` additional
bulbs.

I process every dark segment and accumulate the result.

The overall time complexity is O(n), and the auxiliary space complexity
is O(n)."

------------------------------------------------------------------------

# 🏆 Key Takeaways

  Concept            Application
  ------------------ ---------------------------------------------------
  Difference Array   Efficiently record existing bulb coverage
  Prefix Sum         Reconstruct illumination at each position
  Greedy             Minimize additional bulbs for uncovered positions

### Pattern Recognition

Whenever a problem contains:

-   Multiple range updates.
-   Overlapping intervals.
-   Positions that are already covered.
-   Consecutive uncovered segments.
-   A fixed coverage capacity for additional objects.

Consider:

\[
`\boxed{\text{Difference Array}+\text{Prefix Sum}+\text{Greedy}}`{=tex}
\]

### Final Complexity

\[ `\boxed{\text{Time: }O(n)}`{=tex} \]

\[ `\boxed{\text{Space: }O(n)}`{=tex} \]

**Recommended Solution:** Difference Array + Prefix Sum + Greedy
Counting.

------------------------------------------------------------------------

⭐ If you found this explanation useful, consider giving this repository
a star!

**Happy Coding! 🚀**
