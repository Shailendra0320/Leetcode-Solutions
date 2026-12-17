# 3872. Longest Arithmetic Sequence After Changing at Most One Element

[![LeetCode](https://img.shields.io/badge/LeetCode-3872-orange?logo=leetcode)](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)
[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)
![Topic](https://img.shields.io/badge/Topic-Array-blue)
![Technique](https://img.shields.io/badge/Technique-Prefix%20%2B%20Suffix%20DP-success)
![Time](https://img.shields.io/badge/Time-O(n)-brightgreen)
![Space](https://img.shields.io/badge/Space-O(n)-blue)

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Examples](#3-examples)
4. [Constraints](#4-constraints)
5. [Important Definitions](#5-important-definitions)
6. [Understanding the Problem](#6-understanding-the-problem)
7. [Key Observations](#7-key-observations)
8. [Mathematical Foundation](#8-mathematical-foundation)
9. [Approach: Prefix and Suffix Decomposition](#9-approach-prefix-and-suffix-decomposition)
10. [Algorithm](#10-algorithm)
11. [Java Solution](#11-java-solution)
12. [C++ Solution](#12-c-solution)
13. [Python Solution](#13-python-solution)
14. [Dry Run 1](#14-dry-run-1)
15. [Dry Run 2](#15-dry-run-2)
16. [Dry Run 3](#16-dry-run-3)
17. [Correctness Proof](#17-correctness-proof)
18. [Complexity Analysis](#18-complexity-analysis)
19. [Edge Cases](#19-edge-cases)
20. [Common Mistakes](#20-common-mistakes)
21. [Interview Explanation](#21-interview-explanation)
22. [Revision Notes](#22-revision-notes)
23. [Related Concepts](#23-related-concepts)

---

## 1. Problem Overview

| Property | Value |
|---|---|
| Problem Number | 3872 |
| Problem Name | Longest Arithmetic Sequence After Changing at Most One Element |
| Platform | LeetCode |
| Difficulty | Medium |
| Main Data Structure | Array |
| Main Technique | Prefix and Suffix Dynamic Programming |
| Supporting Technique | Enumeration |
| Time Complexity | `O(n)` |
| Auxiliary Space Complexity | `O(n)` |

We need to find the maximum length of a **contiguous arithmetic subarray** after changing at most one element.

The replacement value can be any integer. We do not need to keep the changed value within the original array's value range.

A replacement can:
- Extend an arithmetic subarray by one element at its boundary.
- Repair a broken position and extend one side by two elements.
- Connect arithmetic subarrays on both sides of the replaced position.

The key is to preprocess the best arithmetic run ending and starting at every index. Then each possible replacement can be evaluated in constant time.

---

## 2. Problem Statement

You are given an integer array `nums`.

A **subarray** is arithmetic if the difference between consecutive elements in the subarray is constant.

You can replace at most one element in `nums` with any integer. Then, you select an arithmetic subarray from `nums`.

Return an integer denoting the maximum length of the arithmetic subarray you can select.

### Important interpretation

- A subarray must be contiguous.
- Every pair of consecutive selected elements must have the same difference.
- You may replace zero elements or one element.
- The replacement can be any integer, including a negative integer.
- You are maximizing the length of the selected arithmetic subarray, not necessarily making the entire array arithmetic.

---

## 3. Examples

### Example 1

**Input:**

```text
nums = [9, 7, 5, 10, 1]
```

**Output:**

```text
5
```

**Explanation:**

Replace `nums[3] = 10` with `3`.

The array becomes:

```text
[9, 7, 5, 3, 1]
```

The consecutive differences are:

```text
7 - 9 = -2
5 - 7 = -2
3 - 5 = -2
1 - 3 = -2
```

Every difference is `-2`. The complete array is arithmetic, so the answer is `5`.

### Example 2

**Input:**

```text
nums = [1, 2, 6, 7]
```

**Output:**

```text
3
```

**Explanation:**

Replace the first element `1` with `-2`.

The array becomes:

```text
[-2, 2, 6, 7]
```

The subarray:

```text
[-2, 2, 6]
```

has consecutive differences:

```text
2 - (-2) = 4
6 - 2 = 4
```

Its length is `3`. The complete array is not arithmetic because `7 - 6 = 1`.

---

## 4. Constraints

```text
4 <= nums.length <= 10^5
1 <= nums[i] <= 10^5
```

### Constraint analysis

- `n` can be as large as `100,000`.
- An `O(n^2)` algorithm is too slow for the maximum input size.
- We need an `O(n)` solution.
- Adjacent differences can be negative, zero, or positive.
- The replacement value is not restricted to the original value range.

---

## 5. Important Definitions

### 5.1 Subarray

A subarray is a contiguous part of an array.

For:

```text
nums = [4, 7, 10, 15, 20]
```

Examples of subarrays:

```text
[4, 7, 10]
[7, 10, 15]
[10, 15, 20]
[4, 7, 10, 15]
```

`[4, 10, 20]` is not a subarray because its elements are not contiguous.

### 5.2 Arithmetic sequence

A sequence is arithmetic when the difference between every two consecutive elements is constant.

For example:

```text
[3, 6, 9, 12, 15]
```

The common difference is `3`.

Another example:

```text
[20, 15, 10, 5]
```

The common difference is `-5`.

A sequence of length one or two is always arithmetic.

### 5.3 Common difference

For an arithmetic sequence:

```text
[a, a + d, a + 2d, a + 3d]
```

`d` is the common difference. It can be positive, negative, or zero.

### 5.4 At most one replacement

“At most one” means:
- We may leave the array unchanged.
- We may replace exactly one element.
- We cannot replace two or more elements.

---

## 6. Understanding the Problem

Consider:

```text
nums = [9, 7, 5, 10, 1]
```

Calculate adjacent differences:

```text
Index:       0   1   2   3   4
Nums:        9   7   5  10   1
Difference:    -2  -2  +5  -9
```

The difference array is:

```text
[-2, -2, 5, -9]
```

An arithmetic subarray corresponds to a consecutive run of equal differences.

The first three elements:

```text
[9, 7, 5]
```

are arithmetic because their differences are:

```text
[-2, -2]
```

The value at index `3` breaks the pattern.

If we replace `10` with `3`, the differences become:

```text
[-2, -2, -2, -2]
```

Now the complete array is arithmetic.

### Key idea

Instead of trying every possible replacement value, calculate the value required at a chosen index.

For an interior index `i`, the value that makes its two neighbors and itself arithmetic is their midpoint:

```text
nums[i] = (nums[i - 1] + nums[i + 1]) / 2
```

This replacement is an integer only when the sum of the neighbors is even, or equivalently when their difference is even.

Once this replacement is possible, prefix and suffix information tells us how much of the left and right arithmetic runs can be joined.

---

## 7. Key Observations

### Observation 1: Arithmetic subarrays are runs of equal differences

For:

```text
nums = [2, 5, 8, 11, 15, 19]
```

The adjacent differences are:

```text
[3, 3, 3, 4, 4]
```

The first four elements form an arithmetic subarray of length `4`.

The last three elements form an arithmetic subarray of length `3`.

Therefore, tracking equal consecutive differences is sufficient.

### Observation 2: A replacement can extend an existing run by one

Suppose an arithmetic subarray ends at index `i - 1`.

We can replace `nums[i]` with the next expected value:

```text
nums[i] = nums[i - 1] + d
```

where `d` is the common difference of the left run.

This extends the run by one. The same reasoning applies from the right side.

### Observation 3: A replacement can bridge two neighbors

For three values:

```text
a, x, b
```

to form an arithmetic sequence:

```text
x - a = b - x
```

Rearranging:

```text
2x = a + b
x = (a + b) / 2
```

An integer replacement exists exactly when:

```text
(a + b) % 2 == 0
```

Equivalently:

```text
(b - a) % 2 == 0
```

### Observation 4: Both sides can be joined only when their differences match

Even if the replacement connects the immediate neighbors, the longer arithmetic run on the left and the longer run on the right can be joined only if both runs use the required common difference.

### Observation 5: Prefix and suffix information makes every position check constant time

Precompute:
- The longest arithmetic subarray ending at every index.
- The longest arithmetic subarray starting at every index.

Then each replacement position can be evaluated in `O(1)` time.

---

## 8. Mathematical Foundation

Suppose we want to replace the element at index `i`.

Let:

```text
a = nums[i - 1]
b = nums[i + 1]
```

The replacement value must be the midpoint:

```text
x = (a + b) / 2
```

The required common difference is:

```text
d = (b - a) / 2
```

### Why must the difference be even?

The replacement must be an integer.

If:

```text
b - a = 7
```

then:

```text
d = 7 / 2 = 3.5
```

No integer replacement can make both adjacent differences equal.

If:

```text
b - a = 8
```

then:

```text
d = 8 / 2 = 4
```

The replacement is valid.

For example:

```text
a = 10
b = 18
```

The required replacement is:

```text
x = (10 + 18) / 2 = 14
```

The resulting sequence is:

```text
[10, 14, 18]
```

Both differences are `4`.

### Connecting the left side

Suppose the longest arithmetic subarray ending at `i - 1` has:
- Length `L`.
- Common difference `dLeft`.

If:

```text
dLeft == d
```

we can append the replacement and `nums[i + 1]`.

Candidate length:

```text
L + 2
```

### Connecting the right side

Suppose the longest arithmetic subarray starting at `i + 1` has:
- Length `R`.
- Common difference `dRight`.

If:

```text
dRight == d
```

we can prepend `nums[i - 1]` and the replacement.

Candidate length:

```text
R + 2
```

### Connecting both sides

If both sides have the required common difference:

```text
dLeft == d
dRight == d
```

we can join:
- The complete left arithmetic subarray.
- The replaced element.
- The complete right arithmetic subarray.

Candidate length:

```text
L + 1 + R
```

The additional `1` represents the replaced element.

---

## 9. Approach: Prefix and Suffix Decomposition

### Approach summary

We preprocess arithmetic subarray lengths from both directions and enumerate every possible replacement position.

- `pre[i]` stores the length and common difference of the longest arithmetic subarray ending at `i`.
- `suf[i]` stores the length and common difference of the longest arithmetic subarray starting at `i`.
- We first calculate the best answer without replacement.
- If the complete array is already arithmetic, return `n`.
- Otherwise, increasing the current answer by one is always possible by extending an existing arithmetic subarray at one of its boundaries.
- Finally, inspect every interior index and check whether replacing it can connect the left and right arithmetic runs.

### 9.1 Prefix state

Define:

```text
pre[i] = (length, difference)
```

where:
- `length` is the longest arithmetic subarray ending at index `i`.
- `difference` is its common difference.

For the first element:

```text
pre[0] = (1, 0)
```

The difference is only a placeholder because a one-element sequence has no defined common difference.

For every index `i >= 1`, calculate:

```text
d = nums[i] - nums[i - 1]
```

If:

```text
i > 1 and pre[i - 1].difference == d
```

then:

```text
pre[i].length = pre[i - 1].length + 1
pre[i].difference = d
```

Otherwise, the pair `[nums[i - 1], nums[i]]` is still arithmetic and has length two:

```text
pre[i] = (2, d)
```

### 9.2 Suffix state

Define:

```text
suf[i] = (length, difference)
```

where:
- `length` is the longest arithmetic subarray starting at index `i`.
- `difference` is its common difference.

For the final element:

```text
suf[n - 1] = (1, 0)
```

Traverse from right to left.

Calculate:

```text
d = nums[i + 1] - nums[i]
```

If:

```text
i < n - 2 and suf[i + 1].difference == d
```

then:

```text
suf[i].length = suf[i + 1].length + 1
suf[i].difference = d
```

Otherwise:

```text
suf[i] = (2, d)
```

### 9.3 Find the best answer without replacement

While constructing the prefix state, track the longest arithmetic subarray in the original array.

If its length is already `n`, the complete array is arithmetic and no answer can be larger.

Otherwise, we can always extend an existing longest arithmetic subarray by one element:
- If an element exists immediately before it, replace that element with the expected previous term.
- Otherwise, replace the element immediately after it with the expected next term.

Therefore, initialize:

```text
answer = longestOriginal + 1
```

when the original array is not entirely arithmetic.

### 9.4 Try replacing every interior element

For every index:

```text
1 <= i <= n - 2
```

Calculate:

```text
difference = nums[i + 1] - nums[i - 1]
```

If it is odd, skip this position because the required replacement is not an integer.

Otherwise:

```text
d = difference / 2
```

Now evaluate three cases.

#### Case 1: Extend the left arithmetic run

If:

```text
pre[i - 1].difference == d
```

the left run can be extended through the replaced element and the right neighbor.

Candidate:

```text
pre[i - 1].length + 2
```

#### Case 2: Extend the right arithmetic run

If:

```text
suf[i + 1].difference == d
```

the right run can be extended through the replaced element and the left neighbor.

Candidate:

```text
suf[i + 1].length + 2
```

#### Case 3: Join both arithmetic runs

If both conditions are true:

```text
pre[i - 1].difference == d
suf[i + 1].difference == d
```

both complete runs can be connected.

Candidate:

```text
pre[i - 1].length + 1 + suf[i + 1].length
```

Update the answer with the maximum candidate.

---

## 10. Algorithm

### Step-by-step algorithm

1. Let `n` be the length of `nums`.
2. Create a prefix array `pre` of size `n`.
3. Initialize `pre[0]` with length `1`.
4. Traverse from left to right:
   - Calculate the adjacent difference.
   - Extend the previous arithmetic run if the difference matches.
   - Otherwise, start a new arithmetic run of length `2`.
   - Track the longest original arithmetic subarray.
5. If the longest original arithmetic subarray has length `n`, return `n`.
6. Initialize the answer to `longestOriginal + 1`.
7. Create a suffix array `suf` of size `n`.
8. Initialize `suf[n - 1]` with length `1`.
9. Traverse from right to left and calculate suffix arithmetic runs.
10. Traverse every interior index:
    - Calculate the required midpoint difference.
    - Skip if the difference is odd.
    - Check whether the left run can be extended.
    - Check whether the right run can be extended.
    - Check whether both runs can be joined.
11. Return the maximum answer.

### Pseudocode

```text
function longestArithmetic(nums):

    n = length(nums)

    create pre[n]
    pre[0] = (1, 0)
    longestOriginal = 1

    for i from 1 to n - 1:

        d = nums[i] - nums[i - 1]

        if i > 1 and pre[i - 1].difference == d:
            pre[i] = (pre[i - 1].length + 1, d)
        else:
            pre[i] = (2, d)

        longestOriginal =
            max(longestOriginal, pre[i].length)

    if longestOriginal == n:
        return n

    answer = longestOriginal + 1

    create suf[n]
    suf[n - 1] = (1, 0)

    for i from n - 2 down to 0:

        d = nums[i + 1] - nums[i]

        if i < n - 2 and suf[i + 1].difference == d:
            suf[i] = (suf[i + 1].length + 1, d)
        else:
            suf[i] = (2, d)

    for i from 1 to n - 2:

        difference = nums[i + 1] - nums[i - 1]

        if difference is odd:
            continue

        d = difference / 2

        if pre[i - 1].difference == d:
            answer = max(answer, pre[i - 1].length + 2)

        if suf[i + 1].difference == d:
            answer = max(answer, suf[i + 1].length + 2)

        if pre[i - 1].difference == d
           and suf[i + 1].difference == d:

            answer = max(
                answer,
                pre[i - 1].length + 1 + suf[i + 1].length
            )

    return answer
```

---

## 11. Java Solution

```java
class Solution {

    // Approach-1 (Prefix + Suffix Decomposition)
    // T.C: O(n)
    // S.C: O(n)

    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // pre[i][0] = length of longest arithmetic subarray
        //             ending at index i.
        // pre[i][1] = common difference of that subarray.

        int[][] pre = new int[n][2];

        pre[0][0] = 1;
        pre[0][1] = 0;

        int longestOriginal = 1;

        // Build prefix information.
        for (int i = 1; i < n; i++) {

            int d = nums[i] - nums[i - 1];

            if (i > 1 && pre[i - 1][1] == d) {
                pre[i][0] = pre[i - 1][0] + 1;
                pre[i][1] = d;
            } else {
                pre[i][0] = 2;
                pre[i][1] = d;
            }

            longestOriginal = Math.max(
                longestOriginal,
                pre[i][0]
            );
        }

        // The complete array is already arithmetic.
        if (longestOriginal == n) {
            return n;
        }

        // Extend the original best run by one element.
        int ans = longestOriginal + 1;

        // suf[i][0] = length of longest arithmetic subarray
        //             starting at index i.
        // suf[i][1] = its common difference.

        int[][] suf = new int[n][2];

        suf[n - 1][0] = 1;
        suf[n - 1][1] = 0;

        // Build suffix information.
        for (int i = n - 2; i >= 0; i--) {

            int d = nums[i + 1] - nums[i];

            if (i < n - 2 && suf[i + 1][1] == d) {
                suf[i][0] = suf[i + 1][0] + 1;
                suf[i][1] = d;
            } else {
                suf[i][0] = 2;
                suf[i][1] = d;
            }
        }

        // Try replacing every interior element.
        for (int i = 1; i < n - 1; i++) {

            int difference = nums[i + 1] - nums[i - 1];

            // The replacement must be an integer.
            if (difference % 2 != 0) {
                continue;
            }

            int d = difference / 2;

            // Case 1: Extend the left arithmetic run.
            if (pre[i - 1][1] == d) {
                ans = Math.max(
                    ans,
                    pre[i - 1][0] + 2
                );
            }

            // Case 2: Extend the right arithmetic run.
            if (suf[i + 1][1] == d) {
                ans = Math.max(
                    ans,
                    suf[i + 1][0] + 2
                );
            }

            // Case 3: Join both arithmetic runs.
            if (pre[i - 1][1] == d &&
                suf[i + 1][1] == d) {

                ans = Math.max(
                    ans,
                    pre[i - 1][0] + 1 + suf[i + 1][0]
                );
            }
        }

        return ans;
    }
}
```

### Java implementation notes

- The method name is `longestArithmetic`.
- Prefix and suffix arrays store both length and common difference.
- `int` is sufficient under the given constraints.
- The algorithm does not modify the original input array.
- The replacement value is calculated implicitly; no modified copy is needed.

---

## 12. C++ Solution

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Prefix + Suffix Decomposition)
    // T.C: O(n)
    // S.C: O(n)

    int longestArithmetic(vector<int>& nums) {
        int n = nums.size();

        // pre[i][0] = length of longest arithmetic subarray
        //             ending at index i.
        // pre[i][1] = common difference.

        vector<array<int, 2>> pre(n);

        pre[0] = {1, 0};

        int longestOriginal = 1;

        // Build prefix information.
        for (int i = 1; i < n; i++) {

            int d = nums[i] - nums[i - 1];

            if (i > 1 && pre[i - 1][1] == d) {
                pre[i] = {pre[i - 1][0] + 1, d};
            } else {
                pre[i] = {2, d};
            }

            longestOriginal = max(
                longestOriginal,
                pre[i][0]
            );
        }

        // The complete array is already arithmetic.
        if (longestOriginal == n) {
            return n;
        }

        // Extend the original best run by one element.
        int ans = longestOriginal + 1;

        // suf[i][0] = length of longest arithmetic subarray
        //             starting at index i.
        // suf[i][1] = common difference.

        vector<array<int, 2>> suf(n);

        suf[n - 1] = {1, 0};

        // Build suffix information.
        for (int i = n - 2; i >= 0; i--) {

            int d = nums[i + 1] - nums[i];

            if (i < n - 2 && suf[i + 1][1] == d) {
                suf[i] = {suf[i + 1][0] + 1, d};
            } else {
                suf[i] = {2, d};
            }
        }

        // Try replacing every interior element.
        for (int i = 1; i < n - 1; i++) {

            int difference = nums[i + 1] - nums[i - 1];

            // The replacement must be an integer.
            if (difference % 2 != 0) {
                continue;
            }

            int d = difference / 2;

            // Case 1: Extend the left arithmetic run.
            if (pre[i - 1][1] == d) {
                ans = max(
                    ans,
                    pre[i - 1][0] + 2
                );
            }

            // Case 2: Extend the right arithmetic run.
            if (suf[i + 1][1] == d) {
                ans = max(
                    ans,
                    suf[i + 1][0] + 2
                );
            }

            // Case 3: Join both arithmetic runs.
            if (pre[i - 1][1] == d &&
                suf[i + 1][1] == d) {

                ans = max(
                    ans,
                    pre[i - 1][0] + 1 + suf[i + 1][0]
                );
            }
        }

        return ans;
    }
};
```

### C++ implementation notes

- `vector<array<int, 2>>` stores the length and common difference.
- The difference can be negative, so a signed integer type is required.
- The input vector is not modified.
- Each preprocessing and enumeration pass is linear.

---

## 13. Python Solution

```python
from typing import List


class Solution:

    # Approach-1 (Prefix + Suffix Decomposition)
    # T.C: O(n)
    # S.C: O(n)

    def longestArithmetic(self, nums: List[int]) -> int:
        n = len(nums)

        # pre[i] = [length, common_difference]
        # of the longest arithmetic subarray ending at i.

        pre = [[0, 0] for _ in range(n)]

        pre[0] = [1, 0]

        longest_original = 1

        # Build prefix information.
        for i in range(1, n):

            d = nums[i] - nums[i - 1]

            if i > 1 and pre[i - 1][1] == d:
                pre[i][0] = pre[i - 1][0] + 1
                pre[i][1] = d
            else:
                pre[i][0] = 2
                pre[i][1] = d

            longest_original = max(
                longest_original,
                pre[i][0]
            )

        # The complete array is already arithmetic.
        if longest_original == n:
            return n

        # Extend the original best run by one element.
        ans = longest_original + 1

        # suf[i] = [length, common_difference]
        # of the longest arithmetic subarray starting at i.

        suf = [[0, 0] for _ in range(n)]

        suf[n - 1] = [1, 0]

        # Build suffix information.
        for i in range(n - 2, -1, -1):

            d = nums[i + 1] - nums[i]

            if i < n - 2 and suf[i + 1][1] == d:
                suf[i][0] = suf[i + 1][0] + 1
                suf[i][1] = d
            else:
                suf[i][0] = 2
                suf[i][1] = d

        # Try replacing every interior element.
        for i in range(1, n - 1):

            difference = nums[i + 1] - nums[i - 1]

            # The replacement must be an integer.
            if difference % 2 != 0:
                continue

            d = difference // 2

            # Case 1: Extend the left arithmetic run.
            if pre[i - 1][1] == d:
                ans = max(
                    ans,
                    pre[i - 1][0] + 2
                )

            # Case 2: Extend the right arithmetic run.
            if suf[i + 1][1] == d:
                ans = max(
                    ans,
                    suf[i + 1][0] + 2
                )

            # Case 3: Join both arithmetic runs.
            if pre[i - 1][1] == d and suf[i + 1][1] == d:
                ans = max(
                    ans,
                    pre[i - 1][0] + 1 + suf[i + 1][0]
                )

        return ans
```

### Python implementation notes

- Python integers safely handle positive and negative differences.
- `// 2` is used after checking that the difference is even.
- The original list is not modified.
- Prefix and suffix states are stored as two-element lists.

---

## 14. Dry Run 1

**Input:**

```text
nums = [9, 7, 5, 10, 1]
```

### Step 1: Calculate adjacent differences

```text
nums:        [9, 7, 5, 10, 1]
differences: [-2, -2,  5, -9]
```

### Step 2: Build prefix information

`pre[i]` stores the longest arithmetic subarray ending at `i`.

| Index | Value | Difference | Prefix length | Prefix common difference |
|---:|---:|---:|---:|---:|
| 0 | 9 | — | 1 | Placeholder |
| 1 | 7 | -2 | 2 | -2 |
| 2 | 5 | -2 | 3 | -2 |
| 3 | 10 | 5 | 2 | 5 |
| 4 | 1 | -9 | 2 | -9 |

The longest original arithmetic subarray is:

```text
[9, 7, 5]
```

Its length is `3`.

Initialize:

```text
ans = 3 + 1 = 4
```

### Step 3: Build suffix information

| Index | Value | Suffix length | Suffix common difference |
|---:|---:|---:|---:|
| 0 | 9 | 2 | -2 |
| 1 | 7 | 2 | -2 |
| 2 | 5 | 2 | 5 |
| 3 | 10 | 2 | -9 |
| 4 | 1 | 1 | Placeholder |

### Step 4: Try replacing each interior element

For index `1`, the neighbors are `9` and `5`.

```text
d = (5 - 9) / 2 = -2
```

The required difference is an integer. The left and right runs cannot be joined into a longer result than the current best.

For index `2`, the neighbors are `7` and `10`.

```text
d = (10 - 7) / 2 = 1.5
```

This is not an integer, so skip the index.

For index `3`, the neighbors are `5` and `1`.

```text
d = (1 - 5) / 2 = -2
```

The prefix arithmetic run ending at index `2` has length `3` and common difference `-2`.

The left-extension candidate is:

```text
3 + 2 = 5
```

Update:

```text
ans = 5
```

The replacement is:

```text
nums[3] = 3
```

Final array:

```text
[9, 7, 5, 3, 1]
```

**Output:**

```text
5
```

---

## 15. Dry Run 2

**Input:**

```text
nums = [1, 2, 6, 7]
```

### Step 1: Differences

```text
[1, 4, 1]
```

### Step 2: Prefix information

| Index | Value | Prefix length | Common difference |
|---:|---:|---:|---:|
| 0 | 1 | 1 | Placeholder |
| 1 | 2 | 2 | 1 |
| 2 | 6 | 2 | 4 |
| 3 | 7 | 2 | 1 |

The longest original arithmetic subarray has length `2`.

Initialize:

```text
ans = 2 + 1 = 3
```

### Step 3: Suffix information

| Index | Value | Suffix length | Common difference |
|---:|---:|---:|---:|
| 0 | 1 | 2 | 1 |
| 1 | 2 | 2 | 4 |
| 2 | 6 | 2 | 1 |
| 3 | 7 | 1 | Placeholder |

### Step 4: Check the interior positions

For index `1`, the neighbors are `1` and `6`.

```text
6 - 1 = 5
```

The difference is odd, so an integer midpoint does not exist.

For index `2`, the neighbors are `2` and `7`.

```text
7 - 2 = 5
```

Again, the difference is odd.

The best answer remains `3`, achieved by replacing the first element with `-2`:

```text
[-2, 2, 6, 7]
```

The subarray:

```text
[-2, 2, 6]
```

has common difference `4`.

**Output:**

```text
3
```

---

## 16. Dry Run 3

**Input:**

```text
nums = [1, 3, 5, 9]
```

The original differences are:

```text
[2, 2, 4]
```

The longest original arithmetic subarray is:

```text
[1, 3, 5]
```

Its length is `3`.

Initialize:

```text
ans = 4
```

Replace the final element `9` with `7`:

```text
[1, 3, 5, 7]
```

The common difference is `2`.

The complete array is now arithmetic.

**Output:**

```text
4
```

---

## 17. Correctness Proof

We prove that the algorithm returns the maximum possible length of an arithmetic subarray after at most one replacement.

### Lemma 1: `pre[i]` correctly represents the longest arithmetic subarray ending at index `i`

For `i = 0`, the only subarray ending at index zero is the single element, so its length is one.

For `i >= 1`, let:

```text
d = nums[i] - nums[i - 1]
```

Any arithmetic subarray of length at least three ending at `i` must have the same difference between its final two adjacent pairs.

Therefore, it can extend the longest arithmetic subarray ending at `i - 1` exactly when the previous common difference is also `d`.

If the differences match, the length increases by one.

Otherwise, the pair `[nums[i - 1], nums[i]]` is always arithmetic and has length two.

Thus, the prefix recurrence is correct.

### Lemma 2: `suf[i]` correctly represents the longest arithmetic subarray starting at index `i`

The proof is symmetric to Lemma 1.

At the last index, the suffix length is one.

For every earlier index, compare the difference between `nums[i]` and `nums[i + 1]` with the common difference of the suffix beginning at `i + 1`.

If they match, extend the suffix by one. Otherwise, start with the pair of adjacent elements.

Therefore, the suffix recurrence is correct.

### Lemma 3: Every useful replacement at an interior index is covered by the three candidate checks

Consider replacing index `i`.

To connect the immediate neighbors, the replacement must be their midpoint:

```text
x = (nums[i - 1] + nums[i + 1]) / 2
```

This is possible as an integer only if their difference is even.

Let the required common difference be `d`.

Any arithmetic subarray containing the replaced element must:
1. Extend the left arithmetic run.
2. Extend the right arithmetic run.
3. Connect both arithmetic runs.

The algorithm checks the exact common-difference condition for each possibility and computes the corresponding maximum length using `pre` and `suf`.

Therefore, every useful interior replacement is considered.

### Lemma 4: The initial answer covers every optimal solution that does not require an interior bridge

Let the longest original arithmetic subarray have length `best`.

If `best == n`, the answer is already optimal.

Otherwise, at least one boundary outside a longest original arithmetic subarray is available. Replacing that adjacent boundary element with the expected arithmetic value extends the subarray by one.

Thus, `best + 1` is achievable.

A replacement at the first or last index can only extend an adjacent arithmetic subarray by one, and this possibility is covered by the initial answer.

### Theorem

By Lemmas 1 and 2, all prefix and suffix states are correct.

By Lemma 3, every useful interior replacement is evaluated.

By Lemma 4, the initial answer covers the unchanged array and all boundary replacements.

The algorithm takes the maximum over all these possibilities. Hence, it returns the optimal length.

---

## 18. Complexity Analysis

Let `n` be the number of elements in `nums`.

### Time complexity

| Operation | Complexity |
|---|---:|
| Build prefix information | `O(n)` |
| Build suffix information | `O(n)` |
| Enumerate replacement positions | `O(n)` |
| Each replacement check | `O(1)` |
| **Total** | **`O(n)`** |

Therefore:

```text
T.C: O(n)
```

### Space complexity

We maintain:
- A prefix array of size `n`.
- A suffix array of size `n`.

Each entry stores two integers.

Therefore:

```text
S.C: O(n)
```

The input array is not modified.

### Final complexity

| Complexity | Value |
|---|---|
| Time | `O(n)` |
| Auxiliary Space | `O(n)` |

---

## 19. Edge Cases

### Case 1: Entire array is already arithmetic

```text
nums = [2, 4, 6, 8]
```

The answer is `4`. No replacement is required.

### Case 2: All elements are equal

```text
nums = [5, 5, 5, 5]
```

The common difference is zero. The answer is `4`.

### Case 3: Negative common difference

```text
nums = [20, 15, 10, 5]
```

The common difference is `-5`. The answer is `4`.

### Case 4: Replacement at the beginning

```text
nums = [1, 2, 6, 7]
```

Replacing the first element with `-2` creates:

```text
[-2, 2, 6, 7]
```

A length-three arithmetic subarray is obtained.

### Case 5: Replacement at the end

```text
nums = [1, 3, 5, 9]
```

Replacing the last element with `7` creates:

```text
[1, 3, 5, 7]
```

The answer is `4`.

### Case 6: Odd difference between neighbors

If the neighbors are `2` and `7`, the required difference is:

```text
(7 - 2) / 2 = 2.5
```

An integer replacement cannot connect both neighbors.

### Case 7: Only one side can be extended

A replacement may extend the left run even if the right run has a different common difference.

The algorithm checks left and right candidates independently.

### Case 8: Both sides can be connected

When both prefix and suffix common differences equal the required midpoint difference, the algorithm combines both complete runs.

### Case 9: Best run is near an array boundary

A replacement at the first or last index can extend an existing run by one. This is covered by `longestOriginal + 1`.

### Case 10: Maximum input size

For `n = 100000`, the algorithm performs a constant number of passes over the array and is suitable for the constraints.

---

## 20. Common Mistakes

### Mistake 1: Solving the longest arithmetic subsequence problem

This problem asks for an arithmetic **subarray**, not a subsequence. A subarray must be contiguous.

### Mistake 2: Trying every replacement value

The replacement can be any integer, so enumerating values is unnecessary. For an interior position, the value that connects its immediate neighbors is uniquely determined by their midpoint.

### Mistake 3: Forgetting the integer midpoint condition

If the neighbor difference is odd, the required midpoint is not an integer.

Always check:

```text
difference % 2 == 0
```

before dividing.

### Mistake 4: Joining both sides without checking their common differences

Connecting the immediate neighbors is not enough. The complete left and right runs can be joined only when both common differences equal the required difference.

### Mistake 5: Forgetting one-sided extension cases

Even if both sides cannot be joined, the replacement may extend one side. Check the left and right candidates independently.

### Mistake 6: Incorrect prefix initialization

The first prefix state has length one. Every later index can always form a two-element arithmetic subarray with its previous element.

### Mistake 7: Incorrect suffix initialization

The last suffix state has length one. Every earlier index can always form a two-element arithmetic subarray with its next element.

### Mistake 8: Returning only the longest original run

One replacement can increase the answer. The initial candidate must account for extending the longest original arithmetic subarray by one.

### Mistake 9: Using an unsigned type for differences in C++

Differences can be negative. Use signed integer types.

### Mistake 10: Modifying the input array unnecessarily

The optimal solution only needs candidate lengths. There is no need to physically replace elements or create modified copies.

---

## 21. Interview Explanation

A concise explanation suitable for an interview:

> I convert the problem into tracking consecutive differences, because an arithmetic subarray is simply a contiguous run of equal adjacent differences.
>
> I build a prefix DP that stores the length and common difference of the longest arithmetic subarray ending at each index. I build a symmetric suffix DP for subarrays starting at each index.
>
> For a candidate replacement at an interior index, the replacement must be the midpoint of its two neighbors. Therefore, the difference between those neighbors must be even, and the required common difference is half that difference.
>
> If the left run has this common difference, I can append the replaced element and its right neighbor. If the right run has it, I can prepend the left neighbor and the replaced element. If both runs have it, I can join them through the replaced element.
>
> I initialize the answer with the longest original arithmetic run plus one, because a boundary element can always be changed to extend that run when the whole array is not already arithmetic.
>
> Each preprocessing pass and the final enumeration take linear time, so the total time complexity is O(n), with O(n) auxiliary space.

---

## 22. Revision Notes

### Core idea

```text
Arithmetic subarray = consecutive equal differences
```

### Prefix state

```text
pre[i] = longest arithmetic subarray ending at i
```

### Suffix state

```text
suf[i] = longest arithmetic subarray starting at i
```

### Required replacement

```text
x = (nums[i - 1] + nums[i + 1]) / 2
```

### Required common difference

```text
d = (nums[i + 1] - nums[i - 1]) / 2
```

### Integer condition

```text
(nums[i + 1] - nums[i - 1]) % 2 == 0
```

### Left extension

```text
pre[i - 1].length + 2
```

### Right extension

```text
suf[i + 1].length + 2
```

### Join both sides

```text
pre[i - 1].length + 1 + suf[i + 1].length
```

### Complexity

```text
T.C: O(n)
S.C: O(n)
```

### Things to remember

- Use contiguous subarrays, not subsequences.
- The common difference may be negative or zero.
- The midpoint must be an integer.
- Check one-sided extensions independently.
- Join both sides only when both common differences match.
- Boundary replacements are covered by the initial `best + 1` candidate.
- Do not physically modify the array.

---

## 23. Related Concepts

### Prefix dynamic programming

Precomputing the best state ending at each index is useful when a solution needs information about the left side of a position.

### Suffix dynamic programming

Precomputing the best state starting at each index provides symmetric information about the right side.

### Difference arrays

Adjacent differences transform arithmetic sequence detection into finding consecutive equal values.

### Enumeration

Once prefix and suffix information is available, every possible replacement position can be evaluated in constant time.

### Greedy reasoning

The replacement value is forced when we want to connect both immediate neighbors: it must be their midpoint.

---

## Appendix A: Additional Test Scenarios

| Input | Expected | Purpose |
|---|---:|---|
| `[9,7,5,10,1]` | `5` | Repair an interior element |
| `[1,2,6,7]` | `3` | Boundary replacement |
| `[1,3,5,9]` | `4` | Extend a run at the end |
| `[2,4,6,8]` | `4` | Already arithmetic |
| `[5,5,5,5]` | `4` | Zero common difference |
| `[20,15,10,5]` | `4` | Negative common difference |
| `[1,100,3,5]` | `3` | Repair an interior value |
| `[1,2,3,4,10]` | `5` | Extend the run at the boundary |

The first two examples are the official problem examples. The remaining rows are additional illustrative test scenarios.

---

## Appendix B: Candidate-Length Derivation

Let the left run length be `L` and the right run length be `R`.

### Left-only candidate

The left run already contains `L` elements.

The replacement contributes one element, and the immediate right neighbor contributes one more element.

```text
leftCandidate = L + 2
```

This candidate is valid only when the left run's common difference equals the required midpoint difference.

### Right-only candidate

The right run already contains `R` elements.

The replacement and the immediate left neighbor contribute two more elements.

```text
rightCandidate = R + 2
```

This candidate is valid only when the right run's common difference equals the required midpoint difference.

### Combined candidate

The left run contains `L` elements.

The right run contains `R` elements.

The replaced position contributes one element.

```text
combinedCandidate = L + R + 1
```

This candidate is valid only when both runs have the required common difference.

---

## Appendix C: Implementation Review Checklist

- [ ] Prefix state at index zero has length one.
- [ ] Suffix state at index `n - 1` has length one.
- [ ] A new pair always has arithmetic length two.
- [ ] Prefix extension compares the current difference with the previous prefix difference.
- [ ] Suffix extension compares the current difference with the next suffix difference.
- [ ] The original full-length arithmetic case returns `n`.
- [ ] The initial answer includes the possible one-element boundary extension.
- [ ] Only interior indices are checked for midpoint bridging.
- [ ] Odd neighbor differences are skipped.
- [ ] Left-only extension is checked.
- [ ] Right-only extension is checked.
- [ ] Joining both sides requires both difference checks.
- [ ] The original array is not modified.
- [ ] Negative differences are handled correctly.
- [ ] The implementation runs in linear time.

---

## Appendix D: Complexity Review

| Phase | Passes | Work per element | Total |
|---|---:|---:|---:|
| Prefix preprocessing | 1 | `O(1)` | `O(n)` |
| Suffix preprocessing | 1 | `O(1)` | `O(n)` |
| Replacement enumeration | 1 | `O(1)` | `O(n)` |
| **Total** | **3** | **O(1)** | **O(n)** |

Auxiliary storage:

| Structure | Size |
|---|---:|
| Prefix states | `n` |
| Suffix states | `n` |
| Other variables | `O(1)` |
| **Total** | **O(n)** |

---

## Final Takeaway

The key transformation is to view an arithmetic subarray as a run of equal adjacent differences.

By combining prefix and suffix arithmetic-run information, we can test every possible replacement in constant time and solve the problem in:

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(n)`

The **Prefix + Suffix Decomposition** approach is the recommended solution for LeetCode 3872.

### Source References

- [LeetCode Problem 3872](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)
- [LeetCode Editorial — Prefix and Suffix Decomposition](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/editorial/)
- [Doocs LeetCode — Problem Explanation](https://github.com/doocs/leetcode/tree/main/solution/3800-3899/3872.Longest%20Arithmetic%20Sequence%20After%20Changing%20at%20Most%20One%20Element)

---

**Repository:** [Shailendra0320/Leetcode_Solutions](https://github.com/Shailendra0320)

**Problem:** [3872. Longest Arithmetic Sequence After Changing at Most One Element](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)
