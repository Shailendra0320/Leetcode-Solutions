<div align="center">

# 2256. Minimum Average Difference

### Prefix Sum · Running Sums · Array · Integer Division

[![LeetCode](https://img.shields.io/badge/LeetCode-2256-orange?logo=leetcode)](https://leetcode.com/problems/minimum-average-difference/)
[![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)](https://leetcode.com/problems/minimum-average-difference/)
[![Topic](https://img.shields.io/badge/Topic-Prefix%20Sum-blue)](https://leetcode.com/tag/prefix-sum/)
[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)

[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

**Find the index whose left and right integer averages have the smallest absolute difference.**

</div>

---

## Table of Contents

- [Problem Overview](#problem-overview)
- [Problem Statement](#problem-statement)
- [Examples](#examples)
- [Constraints](#constraints)
- [Understanding the Average Difference](#understanding-the-average-difference)
- [Important Observations](#important-observations)
- [Approach 1: Brute Force](#approach-1-brute-force)
- [Approach 2: Prefix Sum and Suffix Sum Arrays](#approach-2-prefix-sum-and-suffix-sum-arrays)
- [Approach 3: Optimized Running Prefix and Suffix Sums](#approach-3-optimized-running-prefix-and-suffix-sums)
- [Algorithm Walkthrough](#algorithm-walkthrough)
- [Dry Run](#dry-run)
- [Flowcharts](#flowcharts)
- [Correctness Proof](#correctness-proof)
- [Complexity Comparison](#complexity-comparison)
- [Edge Cases](#edge-cases)
- [Common Mistakes](#common-mistakes)
- [Why 64-bit Integers Are Necessary](#why-64-bit-integers-are-necessary)
- [Java Solutions](#java-solutions)
- [C++ Solutions](#c-solutions)
- [Python Solutions](#python-solutions)
- [Interview Explanation](#interview-explanation)
- [Key Takeaways](#key-takeaways)
- [Related Topics](#related-topics)
- [References](#references)

---

## Problem Overview

| Property | Value |
|---|---|
| Problem Number | 2256 |
| Problem Name | Minimum Average Difference |
| Difficulty | Medium |
| Main Pattern | Prefix Sum |
| Secondary Pattern | Running Sum |
| Data Structure | Array |
| Time Complexity (optimal) | `O(n)` |
| Auxiliary Space (optimal) | `O(1)` |

## Problem Statement

You are given a **0-indexed integer array** `nums` of length `n`.

For every index `i`, calculate the average difference:

1. Find the average of the first `i + 1` elements, from index `0` through index `i`.
2. Find the average of the remaining `n - i - 1` elements, from index `i + 1` through the last index.
3. Both averages must be rounded down using integer division.
4. Calculate the absolute difference between these two averages.

Return the index that produces the minimum average difference.

If multiple indices have the same minimum average difference, return the **smallest index**.

### Important Definition

The average of an empty array is considered to be `0`.

Therefore, when `i == n - 1`, the right-side average is `0`.

## Examples

### Example 1

**Input:**

```text
nums = [2,5,3,9,5,3]
```

**Output:**

```text
3
```

**Explanation:**

| Index | Left elements | Left sum | Left average | Right elements | Right sum | Right average | Difference |
|---:|---|---:|---:|---|---:|---:|---:|
| 0 | `[2]` | 2 | 2 | `[5,3,9,5,3]` | 25 | 5 | 3 |
| 1 | `[2,5]` | 7 | 3 | `[3,9,5,3]` | 20 | 5 | 2 |
| 2 | `[2,5,3]` | 10 | 3 | `[9,5,3]` | 17 | 5 | 2 |
| 3 | `[2,5,3,9]` | 19 | 4 | `[5,3]` | 8 | 4 | **0** |
| 4 | `[2,5,3,9,5]` | 24 | 4 | `[3]` | 3 | 3 | 1 |
| 5 | `[2,5,3,9,5,3]` | 27 | 4 | `[]` | 0 | 0 | 4 |

The minimum difference is `0`, achieved at index `3`.

**Answer: `3`**

### Example 2

**Input:**

```text
nums = [0]
```

**Output:**

```text
0
```

**Explanation:**

There is only one index.

- Left average = `0 / 1 = 0`
- Right average = `0`, because the right side is empty.
- Difference = `|0 - 0| = 0`

**Answer: `0`**

### Example 3

Consider:

```text
nums = [4, 4, 4, 4]
```

The averages are:

| Index | Left average | Right average | Difference |
|---:|---:|---:|---:|
| 0 | 4 | 4 | 0 |
| 1 | 4 | 4 | 0 |
| 2 | 4 | 4 | 0 |
| 3 | 4 | 0 | 4 |

The minimum difference is `0`. It occurs at indices `0`, `1`, and `2`.

Because the smallest index must be returned, the answer is `0`.

## Constraints

```text
1 <= nums.length <= 10^5
0 <= nums[i] <= 10^5
```

The maximum possible total sum is:

```text
10^5 * 10^5 = 10^10
```

This is larger than the maximum value supported by a signed 32-bit integer. Use a 64-bit integer for sums.

---

## Understanding the Average Difference

For an array of length `n`, consider an index `i`.

The left part contains:

```text
nums[0], nums[1], ..., nums[i]
```

Its number of elements is:

```text
i + 1
```

The right part contains:

```text
nums[i + 1], nums[i + 2], ..., nums[n - 1]
```

Its number of elements is:

```text
n - i - 1
```

Let:

- `leftSum` = sum of elements from index `0` through `i`.
- `rightSum` = sum of elements from index `i + 1` through `n - 1`.

Then:

```text
leftAverage  = leftSum / (i + 1)
rightAverage = rightSum / (n - i - 1)
```

The division is integer division, so the fractional part is discarded.

The average difference is:

```text
difference = abs(leftAverage - rightAverage)
```

For the final index, the right side is empty:

```text
rightAverage = 0
```

The task is to find the index with the smallest `difference`.

---

## Important Observations

### 1. Recalculating sums repeatedly is unnecessary

A direct solution may calculate the left and right sums from scratch for every index.

That repeats a large amount of work.

Instead, maintain running sums.

### 2. The total sum gives the right sum

Let:

```text
totalSum = sum(nums)
```

After including `nums[i]` in the left side:

```text
leftSum += nums[i]
```

The right side is simply:

```text
rightSum = totalSum - leftSum
```

No separate suffix traversal is needed.

### 3. Integer division is mandatory

For example:

```text
7 / 2 = 3
10 / 3 = 3
19 / 4 = 4
```

Do not use floating-point division.

### 4. Update the answer only for a strictly smaller difference

Use:

```text
if difference < minimumDifference
```

Do not use `<=`.

Because indices are processed from left to right, keeping the existing answer when differences tie automatically preserves the smallest index.

### 5. The last index must be processed

At the last index, the right side contains no elements.

Its average is defined as `0`, so the final index is a valid candidate.

---

# Approach 1: Brute Force

## Intuition

For every possible index `i`:

1. Calculate the sum of the left part.
2. Calculate the sum of the right part.
3. Calculate both integer averages.
4. Calculate their absolute difference.
5. Update the best index if this difference is smaller.

This approach follows the definition directly.

## Algorithm

1. Initialize `minimumDifference` to a very large value.
2. Initialize `answer = 0`.
3. Iterate over every index `i`.
4. Calculate `leftSum` by traversing indices `0` through `i`.
5. Calculate `rightSum` by traversing indices `i + 1` through `n - 1`.
6. Calculate the integer averages.
7. Calculate the absolute difference.
8. Update the answer when the difference is strictly smaller.
9. Return the answer.

## Pseudocode

```text
function minimumAverageDifference(nums):

    n = length(nums)
    minimumDifference = infinity
    answer = 0

    for i from 0 to n - 1:

        leftSum = 0
        rightSum = 0

        for j from 0 to i:
            leftSum += nums[j]

        for j from i + 1 to n - 1:
            rightSum += nums[j]

        leftAverage = leftSum / (i + 1)

        if i == n - 1:
            rightAverage = 0
        else:
            rightAverage = rightSum / (n - i - 1)

        difference = abs(leftAverage - rightAverage)

        if difference < minimumDifference:
            minimumDifference = difference
            answer = i

    return answer
```

## Complexity Analysis

For each of the `n` indices, we may traverse almost the entire array.

| Complexity | Value | Reason |
|---|---|---|
| Time | `O(n^2)` | Two sum calculations for every index |
| Auxiliary Space | `O(1)` | Only a few variables |

**Why is it inefficient?**

The same elements are added repeatedly. We can eliminate this repeated work with prefix and suffix sums.

---

# Approach 2: Prefix Sum and Suffix Sum Arrays

## Intuition

Precompute two arrays:

- `prefix[i]` stores the sum of elements from index `0` through `i`.
- `suffix[i]` stores the sum of elements from index `i` through `n - 1`.

This makes the sum of either side available in constant time.

For index `i`:

```text
leftSum = prefix[i]
```

If `i` is not the final index:

```text
rightSum = suffix[i + 1]
```

Then calculate the two integer averages and their absolute difference.

## Prefix Sum Construction

```text
prefix[0] = nums[0]

prefix[i] = prefix[i - 1] + nums[i]
```

## Suffix Sum Construction

```text
suffix[n - 1] = nums[n - 1]

suffix[i] = suffix[i + 1] + nums[i]
```

## Algorithm

1. Build the prefix sum array.
2. Build the suffix sum array.
3. Initialize the minimum difference and answer.
4. Traverse every index.
5. Read the left sum from `prefix[i]`.
6. Read the right sum from `suffix[i + 1]`, or use `0` at the last index.
7. Calculate the integer averages.
8. Calculate their absolute difference.
9. Update the answer only when a strictly smaller difference is found.
10. Return the answer.

## Pseudocode

```text
function minimumAverageDifference(nums):

    n = length(nums)

    prefix = array of size n
    suffix = array of size n

    prefix[0] = nums[0]

    for i from 1 to n - 1:
        prefix[i] = prefix[i - 1] + nums[i]

    suffix[n - 1] = nums[n - 1]

    for i from n - 2 down to 0:
        suffix[i] = suffix[i + 1] + nums[i]

    minimumDifference = infinity
    answer = 0

    for i from 0 to n - 1:

        leftSum = prefix[i]

        if i == n - 1:
            rightSum = 0
            rightAverage = 0
        else:
            rightSum = suffix[i + 1]
            rightAverage = rightSum / (n - i - 1)

        leftAverage = leftSum / (i + 1)

        difference = abs(leftAverage - rightAverage)

        if difference < minimumDifference:
            minimumDifference = difference
            answer = i

    return answer
```

## Complexity Analysis

| Complexity | Value | Reason |
|---|---|---|
| Time | `O(n)` | Build both arrays and scan once |
| Auxiliary Space | `O(n)` | Prefix and suffix arrays |

This is much faster than brute force, but the two arrays can be eliminated.

---

# Approach 3: Optimized Running Prefix and Suffix Sums

<sub>Recommended approach</sub>

## Intuition

We do not actually need to store every prefix sum or suffix sum.

Only two running values are required:

- `leftSum`: sum of elements already included in the left portion.
- `rightSum`: sum of elements remaining in the right portion.

First calculate the total sum of the array:

```text
rightSum = totalSum
```

Then process the array from left to right.

At each index:

1. Add the current element to `leftSum`.
2. Remove the current element from `rightSum`.
3. Calculate the left average.
4. Calculate the right average, using `0` for an empty right side.
5. Calculate the absolute difference.
6. Update the answer if the difference is strictly smaller.

## Core Formula

```text
totalSum = sum(nums)

leftSum = 0
rightSum = totalSum

for i from 0 to n - 1:

    leftSum += nums[i]
    rightSum -= nums[i]

    leftAverage = leftSum / (i + 1)

    if i == n - 1:
        rightAverage = 0
    else:
        rightAverage = rightSum / (n - i - 1)

    difference = abs(leftAverage - rightAverage)
```

## Algorithm

1. Calculate the total sum using a 64-bit integer.
2. Initialize `leftSum = 0`.
3. Initialize `rightSum = totalSum`.
4. Initialize `minimumDifference` to the maximum possible value.
5. Initialize `answer = 0`.
6. Traverse the array from left to right.
7. Add `nums[i]` to `leftSum`.
8. Subtract `nums[i]` from `rightSum`.
9. Calculate the left average using integer division.
10. If the right side is empty, assign its average as `0`.
11. Otherwise, calculate the right average using integer division.
12. Calculate the absolute difference.
13. Update the answer only if the difference is strictly smaller.
14. Return the answer.

## Pseudocode

```text
function minimumAverageDifference(nums):

    n = length(nums)

    totalSum = sum(nums)

    leftSum = 0
    rightSum = totalSum

    minimumDifference = infinity
    answer = 0

    for i from 0 to n - 1:

        leftSum += nums[i]
        rightSum -= nums[i]

        leftAverage = leftSum / (i + 1)

        if i == n - 1:
            rightAverage = 0
        else:
            rightAverage = rightSum / (n - i - 1)

        difference = abs(leftAverage - rightAverage)

        if difference < minimumDifference:
            minimumDifference = difference
            answer = i

    return answer
```

## Complexity Analysis

| Complexity | Value | Reason |
|---|---|---|
| Time | `O(n)` | One pass to calculate total sum and one pass to evaluate indices |
| Auxiliary Space | `O(1)` | Only running sums and answer variables |

The array is traversed a constant number of times, so the overall time complexity remains linear.

---

# Algorithm Walkthrough

Consider:

```text
nums = [2, 5, 3, 9, 5, 3]
```

First calculate:

```text
totalSum = 2 + 5 + 3 + 9 + 5 + 3
         = 27
```

Initialize:

```text
leftSum = 0
rightSum = 27
```

At index `0`:

```text
leftSum = 0 + 2 = 2
rightSum = 27 - 2 = 25

leftAverage = 2 / 1 = 2
rightAverage = 25 / 5 = 5

difference = |2 - 5| = 3
```

At index `1`:

```text
leftSum = 2 + 5 = 7
rightSum = 25 - 5 = 20

leftAverage = 7 / 2 = 3
rightAverage = 20 / 4 = 5

difference = |3 - 5| = 2
```

At index `2`:

```text
leftSum = 7 + 3 = 10
rightSum = 20 - 3 = 17

leftAverage = 10 / 3 = 3
rightAverage = 17 / 3 = 5

difference = |3 - 5| = 2
```

At index `3`:

```text
leftSum = 10 + 9 = 19
rightSum = 17 - 9 = 8

leftAverage = 19 / 4 = 4
rightAverage = 8 / 2 = 4

difference = |4 - 4| = 0
```

At index `4`:

```text
leftSum = 19 + 5 = 24
rightSum = 8 - 5 = 3

leftAverage = 24 / 5 = 4
rightAverage = 3 / 1 = 3

difference = |4 - 3| = 1
```

At index `5`:

```text
leftSum = 24 + 3 = 27
rightSum = 3 - 3 = 0

leftAverage = 27 / 6 = 4
rightAverage = 0

difference = |4 - 0| = 4
```

Final answer:

```text
3
```

---

# Dry Run

## Complete Dry Run Table

Input:

```text
nums = [2, 5, 3, 9, 5, 3]
```

Initial values:

```text
totalSum = 27
leftSum = 0
rightSum = 27
minimumDifference = infinity
answer = 0
```

| i | nums[i] | leftSum | rightSum | Left Avg | Right Avg | Difference | Best Index |
|---:|---:|---:|---:|---:|---:|---:|---:|
| 0 | 2 | 2 | 25 | 2 | 5 | 3 | 0 |
| 1 | 5 | 7 | 20 | 3 | 5 | 2 | 1 |
| 2 | 3 | 10 | 17 | 3 | 5 | 2 | 1 |
| 3 | 9 | 19 | 8 | 4 | 4 | **0** | **3** |
| 4 | 5 | 24 | 3 | 4 | 3 | 1 | 3 |
| 5 | 3 | 27 | 0 | 4 | 0 | 4 | 3 |

Notice at index `2`, the difference is also `2`, but the answer is not updated because it is not smaller than the current minimum.

The final minimum difference is `0`, at index `3`.

---

# Flowcharts

## Approach 1: Brute Force

```mermaid
flowchart TD
    A([Start]) --> B[Read nums]
    B --> C[Initialize minimum difference and answer]
    C --> D[Select index i]
    D --> E[Calculate left sum from scratch]
    E --> F[Calculate right sum from scratch]
    F --> G[Calculate integer averages]
    G --> H[Calculate absolute difference]
    H --> I{Difference smaller?}
    I -- Yes --> J[Update minimum and answer]
    I -- No --> K{More indices?}
    J --> K
    K -- Yes --> D
    K -- No --> L[Return answer]
    L --> M([End])
```

## Approach 2: Prefix and Suffix Arrays

```mermaid
flowchart TD
    A([Start]) --> B[Read nums]
    B --> C[Build prefix sum array]
    C --> D[Build suffix sum array]
    D --> E[Initialize minimum and answer]
    E --> F[Select index i]
    F --> G[Read left and right sums]
    G --> H[Calculate integer averages]
    H --> I[Calculate absolute difference]
    I --> J{Difference smaller?}
    J -- Yes --> K[Update minimum and answer]
    J -- No --> L{More indices?}
    K --> L
    L -- Yes --> F
    L -- No --> M[Return answer]
    M --> N([End])
```

## Approach 3: Optimized Running Sums

```mermaid
flowchart TD
    A([Start]) --> B[Read nums]
    B --> C[Calculate total sum]
    C --> D[Initialize leftSum = 0]
    D --> E[Initialize rightSum = totalSum]
    E --> F[Initialize minimum and answer]
    F --> G[Select index i]
    G --> H[Add nums[i] to leftSum]
    H --> I[Subtract nums[i] from rightSum]
    I --> J[Calculate left average]
    J --> K{Is i the last index?}
    K -- Yes --> L[Set right average to 0]
    K -- No --> M[Calculate right average]
    L --> N[Calculate absolute difference]
    M --> N
    N --> O{Difference smaller?}
    O -- Yes --> P[Update minimum and answer]
    O -- No --> Q{More indices?}
    P --> Q
    Q -- Yes --> G
    Q -- No --> R[Return answer]
    R --> S([End])
```

---

# Correctness Proof

We prove that the optimized running-sum algorithm returns the smallest index with the minimum average difference.

### Lemma 1: `leftSum` is correct at every index

Initially, `leftSum = 0`.

Before evaluating index `i`, the algorithm adds `nums[i]` to `leftSum`.

Therefore, after the update:

```text
leftSum = nums[0] + nums[1] + ... + nums[i]
```

This is exactly the sum of the first `i + 1` elements.

Hence, the left sum is correct.

### Lemma 2: `rightSum` is correct at every index

Initially:

```text
rightSum = totalSum
```

At every index `i`, the algorithm subtracts `nums[i]`.

After processing index `i`:

```text
rightSum = totalSum - (nums[0] + ... + nums[i])
```

Therefore:

```text
rightSum = nums[i + 1] + ... + nums[n - 1]
```

This is exactly the sum of the remaining elements.

At the final index, the right sum becomes `0`, correctly representing an empty right portion.

Hence, the right sum is correct.

### Lemma 3: The calculated difference is correct

By Lemmas 1 and 2, the algorithm has the correct left and right sums.

It divides the left sum by `i + 1` and the right sum by `n - i - 1`, using integer division.

For the final index, it correctly uses a right average of `0`.

Thus, the calculated absolute difference is exactly the average difference defined by the problem.

### Theorem: The algorithm returns the required index

The algorithm evaluates every index from `0` through `n - 1`.

It maintains the smallest difference found so far and updates the answer only when a strictly smaller difference is encountered.

Because indices are processed in increasing order, equal differences never replace an earlier index.

Therefore, after all indices are processed, `answer` is the smallest index having the globally minimum average difference.

Hence, the algorithm is correct.

---

# Complexity Comparison

Let `n` be the length of the input array.

| Approach | Technique | Time Complexity | Auxiliary Space |
|---|---|---:|---:|
| Approach 1 | Brute Force | `O(n^2)` | `O(1)` |
| Approach 2 | Prefix + Suffix Arrays | `O(n)` | `O(n)` |
| Approach 3 | Running Prefix + Suffix Sums | `O(n)` | `O(1)` |

## Best Approach

**Approach 3 — Optimized Running Prefix and Suffix Sums**

Reasons:

- Processes the array in linear time.
- Avoids repeated sum calculations.
- Does not require prefix or suffix arrays.
- Uses constant auxiliary space.
- Handles the empty right portion correctly.
- Preserves the smallest index when differences tie.

---

# Edge Cases

## 1. Single Element

```text
nums = [0]
Output = 0
```

The only possible index is returned.

## 2. Single Non-Zero Element

```text
nums = [100]
Output = 0
```

Left average is `100`; right average is `0`.

## 3. All Elements Are Zero

```text
nums = [0, 0, 0, 0]
Output = 0
```

Every average difference is zero. The smallest index is returned.

## 4. All Elements Are Equal

```text
nums = [5, 5, 5, 5]
Output = 0
```

The first three indices have zero difference. The smallest is `0`.

## 5. Minimum Difference at the Last Index

```text
nums = [10, 0, 0]
```

The algorithm must evaluate the last index with a right average of zero.

## 6. Multiple Indices Have the Same Minimum

```text
nums = [2, 5, 3, 9, 5, 3]
```

Indices `1` and `2` both have difference `2`. The algorithm keeps the earlier candidate unless a strictly smaller difference is found.

## 7. Large Input Values

```text
nums = [100000, 100000, 100000, ...]
```

The total sum can exceed the 32-bit integer range. Use `long` in Java and C++, and Python's integer type is already arbitrary precision.

---

# Common Mistakes

### Mistake 1: Using `int` for the total sum in Java or C++

The maximum sum can reach `10^10`.

Incorrect:

```java
int totalSum = 0;
```

Correct:

```java
long totalSum = 0L;
```

### Mistake 2: Dividing by zero

At the last index:

```text
n - i - 1 = 0
```

Do not divide by this value.

Correct:

```text
if i == n - 1:
    rightAverage = 0
```

### Mistake 3: Using floating-point averages

Incorrect:

```text
leftAverage = leftSum / (double)(i + 1)
```

The problem requires floor-rounded integer averages. Use integer division.

### Mistake 4: Updating on equal differences

Incorrect:

```text
if difference <= minimumDifference
```

This may replace the smallest index with a later index.

Correct:

```text
if difference < minimumDifference
```

### Mistake 5: Forgetting to remove the current element from the right sum

The current element belongs to the left part at index `i`, not the right part.

Correct order:

```text
leftSum += nums[i]
rightSum -= nums[i]
```

### Mistake 6: Returning the minimum difference instead of its index

The required output is the index, not the difference.

---

# Why 64-bit Integers Are Necessary

Given:

```text
n <= 100000
nums[i] <= 100000
```

The maximum sum is:

```text
100000 * 100000 = 10000000000
```

A signed 32-bit integer can store only up to:

```text
2147483647
```

Therefore, the sum may overflow a 32-bit integer.

Use:

| Language | Recommended Type |
|---|---|
| Java | `long` |
| C++ | `long long` |
| Python | `int` |

The averages and final difference fit within a 32-bit integer, but the sums must use a 64-bit type in Java and C++.

---

# Java Solutions

## Approach 1 — Brute Force

```java
class Solution {

    // Approach-1 (Brute Force)
    // T.C: O(n^2)
    // S.C: O(1)

    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            long leftSum = 0;
            long rightSum = 0;

            for (int j = 0; j <= i; j++) {
                leftSum += nums[j];
            }

            for (int j = i + 1; j < n; j++) {
                rightSum += nums[j];
            }

            long leftAvg = leftSum / (i + 1);

            long rightAvg = (i == n - 1)
                    ? 0
                    : rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
```

## Approach 2 — Prefix Sum and Suffix Sum Arrays

```java
class Solution {

    // Approach-2 (Prefix Sum + Suffix Sum Arrays)
    // T.C: O(n)
    // S.C: O(n)

    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n];
        long[] suffix = new long[n];

        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        suffix[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            long leftAvg = prefix[i] / (i + 1);

            long rightAvg = (i == n - 1)
                    ? 0
                    : suffix[i + 1] / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
```

## Approach 3 — Optimized Running Sums

```java
class Solution {

    // Approach-3 (Optimized Prefix Sum + Suffix Sum)
    // T.C: O(n)
    // S.C: O(1)

    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long rightSum = totalSum;

        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightAvg = (i == n - 1)
                    ? 0
                    : rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
```

---

# C++ Solutions

## Approach 1 — Brute Force

```cpp
class Solution {
public:

    // Approach-1 (Brute Force)
    // T.C: O(n^2)
    // S.C: O(1)

    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();

        long long minDiff = LLONG_MAX;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            long long leftSum = 0;
            long long rightSum = 0;

            for (int j = 0; j <= i; j++) {
                leftSum += nums[j];
            }

            for (int j = i + 1; j < n; j++) {
                rightSum += nums[j];
            }

            long long leftAvg = leftSum / (i + 1);

            long long rightAvg = (i == n - 1)
                    ? 0
                    : rightSum / (n - i - 1);

            long long diff = abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
};
```

## Approach 2 — Prefix Sum and Suffix Sum Arrays

```cpp
class Solution {
public:

    // Approach-2 (Prefix Sum + Suffix Sum Arrays)
    // T.C: O(n)
    // S.C: O(n)

    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();

        vector<long long> prefix(n);
        vector<long long> suffix(n);

        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        suffix[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        long long minDiff = LLONG_MAX;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            long long leftAvg = prefix[i] / (i + 1);

            long long rightAvg = (i == n - 1)
                    ? 0
                    : suffix[i + 1] / (n - i - 1);

            long long diff = abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
};
```

## Approach 3 — Optimized Running Sums

```cpp
class Solution {
public:

    // Approach-3 (Optimized Prefix Sum + Suffix Sum)
    // T.C: O(n)
    // S.C: O(1)

    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();

        long long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long long leftSum = 0;
        long long rightSum = totalSum;

        long long minDiff = LLONG_MAX;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            rightSum -= nums[i];

            long long leftAvg = leftSum / (i + 1);

            long long rightAvg = (i == n - 1)
                    ? 0
                    : rightSum / (n - i - 1);

            long long diff = abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
};
```

---

# Python Solutions

## Approach 1 — Brute Force

```python
class Solution:

    # Approach-1 (Brute Force)
    # T.C: O(n^2)
    # S.C: O(1)

    def minimumAverageDifference(self, nums: list[int]) -> int:
        n = len(nums)

        min_diff = float('inf')
        answer = 0

        for i in range(n):
            left_sum = 0
            right_sum = 0

            for j in range(i + 1):
                left_sum += nums[j]

            for j in range(i + 1, n):
                right_sum += nums[j]

            left_avg = left_sum // (i + 1)

            right_avg = (
                0 if i == n - 1
                else right_sum // (n - i - 1)
            )

            diff = abs(left_avg - right_avg)

            if diff < min_diff:
                min_diff = diff
                answer = i

        return answer
```

## Approach 2 — Prefix Sum and Suffix Sum Arrays

```python
class Solution:

    # Approach-2 (Prefix Sum + Suffix Sum Arrays)
    # T.C: O(n)
    # S.C: O(n)

    def minimumAverageDifference(self, nums: list[int]) -> int:
        n = len(nums)

        prefix = [0] * n
        suffix = [0] * n

        prefix[0] = nums[0]

        for i in range(1, n):
            prefix[i] = prefix[i - 1] + nums[i]

        suffix[n - 1] = nums[n - 1]

        for i in range(n - 2, -1, -1):
            suffix[i] = suffix[i + 1] + nums[i]

        min_diff = float('inf')
        answer = 0

        for i in range(n):
            left_avg = prefix[i] // (i + 1)

            right_avg = (
                0 if i == n - 1
                else suffix[i + 1] // (n - i - 1)
            )

            diff = abs(left_avg - right_avg)

            if diff < min_diff:
                min_diff = diff
                answer = i

        return answer
```

## Approach 3 — Optimized Running Sums

```python
class Solution:

    # Approach-3 (Optimized Prefix Sum + Suffix Sum)
    # T.C: O(n)
    # S.C: O(1)

    def minimumAverageDifference(self, nums: list[int]) -> int:
        n = len(nums)

        total_sum = sum(nums)

        left_sum = 0
        right_sum = total_sum

        min_diff = float('inf')
        answer = 0

        for i in range(n):
            left_sum += nums[i]
            right_sum -= nums[i]

            left_avg = left_sum // (i + 1)

            right_avg = (
                0 if i == n - 1
                else right_sum // (n - i - 1)
            )

            diff = abs(left_avg - right_avg)

            if diff < min_diff:
                min_diff = diff
                answer = i

        return answer
```

---

# Interview Explanation

A concise way to explain the optimal solution:

> I need to find the index where the absolute difference between the integer average of the prefix and the integer average of the remaining suffix is minimum.
>
> Recalculating both sums for every index would take quadratic time. I can optimize this using running sums.
>
> First, I calculate the total sum of the array and store it as the initial right sum. Then I traverse the array once, adding each current element to the left sum and subtracting it from the right sum.
>
> At each index, I calculate both averages using integer division. If the current index is the last index, I use zero for the right average because the right portion is empty.
>
> I calculate the absolute difference and update the answer only when the difference is strictly smaller. This also ensures that ties retain the smallest index.
>
> The total time complexity is `O(n)`, and the auxiliary space complexity is `O(1)`.

## Key Takeaways

1. Prefix sums help avoid repeated range-sum calculations.
2. A total sum can be used to derive a suffix sum.
3. Running sums can eliminate the need for extra arrays.
4. Integer division must be used exactly as specified.
5. Empty suffixes need explicit handling.
6. Strict comparison preserves the earliest index.
7. Use 64-bit integers for potentially large sums.
8. The optimal solution is `O(n)` time and `O(1)` auxiliary space.

## Related Topics

- [Array](https://leetcode.com/tag/array/)
- [Prefix Sum](https://leetcode.com/tag/prefix-sum/)
- [Running Sum](https://leetcode.com/tag/prefix-sum/)
- [Data Structures](https://leetcode.com/tag/data-structure/)

## References

- [LeetCode 2256 — Minimum Average Difference](https://leetcode.com/problems/minimum-average-difference/)
- [LeetCode Prefix Sum Problems](https://leetcode.com/tag/prefix-sum/)

---

<div align="center">

**If this solution helped you, consider giving the repository a ⭐**

[GitHub](https://github.com/Shailendra0320) · [LeetCode](https://leetcode.com/u/Shailu03/) · [Portfolio](https://shailendra0320.github.io/shailendra-portfolio/)

</div>
