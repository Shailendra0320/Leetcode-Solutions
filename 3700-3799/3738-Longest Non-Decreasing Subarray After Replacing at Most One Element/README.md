# [3738. Longest Non-Decreasing Subarray After Replacing at Most One Element](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)

![LeetCode](https://img.shields.io/badge/LeetCode-3738-orange?logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)
![Topic](https://img.shields.io/badge/Topic-Array%20%7C%20Dynamic%20Programming-blue)
![Complexity](https://img.shields.io/badge/Time-O(n)-brightgreen)
![Space](https://img.shields.io/badge/Space-O(n)-blue)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

- [Problem Overview](#problem-overview)
- [Problem Statement](#problem-statement)
- [Examples](#examples)
- [Constraints](#constraints)
- [Important Terminology](#important-terminology)
- [Understanding the Problem](#understanding-the-problem)
- [Key Observations](#key-observations)
- [Why a Direct Greedy Scan Is Not Enough](#why-a-direct-greedy-scan-is-not-enough)
- [Main Idea](#main-idea)
- [Approach 1: Prefix and Suffix Dynamic Programming](#approach-1-prefix-and-suffix-dynamic-programming)
  - [State Definitions](#state-definitions)
  - [Transition Relations](#transition-relations)
  - [How One Replacement Joins Two Runs](#how-one-replacement-joins-two-runs)
  - [Algorithm](#algorithm)
  - [Pseudocode](#pseudocode)
  - [Java Implementation](#java-implementation)
  - [C++ Implementation](#cpp-implementation)
  - [Python Implementation](#python-implementation)
- [Detailed Dry Run](#detailed-dry-run)
- [Second Example Dry Run](#second-example-dry-run)
- [Boundary Cases](#boundary-cases)
- [Correctness Proof](#correctness-proof)
- [Complexity Analysis](#complexity-analysis)
- [Why the Algorithm Is Linear](#why-the-algorithm-is-linear)
- [Common Mistakes](#common-mistakes)
- [Edge Cases to Test](#edge-cases-to-test)
- [Interview Explanation](#interview-explanation)
- [Revision Notes](#revision-notes)
- [Related Concepts](#related-concepts)
- [Final Takeaway](#final-takeaway)
- [References](#references)

---

## Problem Overview

| Property | Value |
|---|---|
| Problem Number | 3738 |
| Problem Name | Longest Non-Decreasing Subarray After Replacing at Most One Element |
| Platform | LeetCode |
| Difficulty | Medium |
| Main Pattern | Prefix / Suffix Dynamic Programming |
| Data Structure | Array |
| Important Technique | Join two monotonic runs through one modified position |
| Time Complexity | `O(n)` |
| Auxiliary Space | `O(n)` |

## Problem Statement

You are given an integer array `nums`.

You are allowed to replace **at most one element** in the array with any other integer value of your choice.

Return the length of the longest **non-decreasing subarray** that can be obtained after performing at most one replacement.

An array is non-decreasing when every element is greater than or equal to its previous element.

In other words, for every adjacent pair:

```text
nums[i - 1] <= nums[i]
```

The selected subarray must be contiguous. We may modify zero elements or exactly one element, and the replacement value is not restricted to the original range of values.

### What does “at most one replacement” mean?

There are two permitted possibilities:

1. Do not change the array at all.
2. Replace one array element with any integer value.

We cannot replace two different positions.

### What does “subarray” mean?

A subarray is a continuous part of an array.

For example, for:

```text
nums = [4, 7, 2, 8, 10]
```

Valid subarrays include:

```text
[4, 7]
[7, 2, 8]
[2, 8, 10]
[4, 7, 2, 8]
```

But `[4, 2, 10]` is not a subarray because its elements are not consecutive in the original array.

---

## Examples

### Example 1

**Input:**

```text
nums = [1, 2, 3, 1, 2]
```

**Output:**

```text
4
```

**Explanation:**

Replace the element at index `3`:

```text
Original:  [1, 2, 3, 1, 2]
                         ^
```

Change `nums[3] = 1` to `3`:

```text
Modified:  [1, 2, 3, 3, 2]
```

Now the subarray:

```text
[1, 2, 3, 3]
```

is non-decreasing.

Its length is `4`.

The final answer is:

```text
4
```

Notice that the entire modified array is not non-decreasing because `2 < 3` at the final transition from `3` to `2`. We only need the longest valid contiguous subarray.

### Example 2

**Input:**

```text
nums = [2, 2, 2, 2, 2]
```

**Output:**

```text
5
```

**Explanation:**

The complete array is already non-decreasing:

```text
2 <= 2 <= 2 <= 2 <= 2
```

No replacement is necessary.

The longest possible subarray is the complete array, so the answer is `5`.

### Example 3 — Joining Two Runs

**Input:**

```text
nums = [1, 4, 2, 3, 5]
```

**Output:**

```text
5
```

**Explanation:**

Replace the element `4` at index `1` with `1`:

```text
Original:  [1, 4, 2, 3, 5]
Modified:  [1, 1, 2, 3, 5]
```

The entire array is now non-decreasing:

```text
1 <= 1 <= 2 <= 3 <= 5
```

Therefore, the answer is `5`.

### Example 4 — One Descent at the End

**Input:**

```text
nums = [1, 2, 3, 0]
```

**Output:**

```text
4
```

**Explanation:**

Replace the final element `0` with `3`:

```text
[1, 2, 3, 3]
```

The entire array becomes non-decreasing.

### Example 5 — One Element

**Input:**

```text
nums = [7]
```

**Output:**

```text
1
```

A single element is always non-decreasing. There is no need to replace it.

---

## Constraints

```text
1 <= nums.length <= 10^5
-10^9 <= nums[i] <= 10^9
```

### What do the constraints tell us?

- `n` can be as large as `100,000`.
- A solution that checks every possible subarray independently may be too slow.
- We should aim for linear or near-linear time.
- Values can be negative and can have large absolute magnitudes.
- We only compare values; we do not need to calculate their sums or products.
- The answer is a length, so a standard integer is sufficient.

---

## Important Terminology

### 1. Non-decreasing sequence

A sequence is non-decreasing if:

```text
a[0] <= a[1] <= a[2] <= ... <= a[n - 1]
```

Equality is allowed.

For example:

```text
[1, 2, 2, 4, 7]   Non-decreasing
[1, 3, 2, 4, 7]   Not non-decreasing
[5, 5, 5, 5]      Non-decreasing
```

Do not confuse non-decreasing with strictly increasing.

### 2. Descent

A descent occurs at index `i` when:

```text
nums[i - 1] > nums[i]
```

For example:

```text
nums = [1, 4, 2, 3]
             ^
```

The transition `4 -> 2` is a descent.

A replacement can repair a descent if the modified value can satisfy the neighboring order requirements.

### 3. Prefix run

A non-decreasing prefix run ending at index `i` is the longest contiguous non-decreasing segment whose final element is `nums[i]`.

### 4. Suffix run

A non-decreasing suffix run starting at index `i` is the longest contiguous non-decreasing segment whose first element is `nums[i]`.

These two measurements are the foundation of the solution.

---

## Understanding the Problem

The main challenge is not finding the longest non-decreasing subarray in the original array. That can be done with one simple scan.

The challenge is determining how much longer a valid subarray can become if we are allowed to change one value.

Consider:

```text
nums = [1, 2, 3, 0, 1, 2]
```

There are two non-decreasing runs:

```text
[1, 2, 3]     [0, 1, 2]
```

The transition between them is invalid:

```text
3 > 0
```

If we replace the element at the boundary, we may be able to connect the runs. However, we must check the values immediately to the left and right of the replaced position.

The important insight is:

> If we decide to replace index `i`, the part before `i` and the part after `i` must each already be non-decreasing. The replacement can connect them only if the left neighbor is not greater than the right neighbor.

That gives us a way to calculate the best answer for every possible replacement index without actually modifying the array.

---

## Key Observations

### Observation 1 — The original array is always a valid option

The operation is optional because we can replace at most one element.

Therefore, the answer must be at least the length of the longest non-decreasing subarray in the original array.

We should calculate this while building the prefix DP array.

### Observation 2 — A replacement affects only adjacent comparisons

Changing `nums[i]` can change only these two comparisons:

```text
nums[i - 1] <= nums[i]
nums[i] <= nums[i + 1]
```

All comparisons farther away remain unchanged.

This is why the prefix and suffix around the replaced position can be precomputed independently.

### Observation 3 — The replacement can join two runs

Suppose we want to replace `nums[i]`.

The left run ends at `i - 1`, and the right run starts at `i + 1`.

If:

```text
nums[i - 1] <= nums[i + 1]
```

then we can choose a replacement value between the two neighbors:

```text
nums[i - 1] <= replacement <= nums[i + 1]
```

Such a value exists because the left neighbor is not greater than the right neighbor.

The two runs can therefore be joined through the replaced position.

### Observation 4 — If the neighbors cannot be connected, choose one side

If:

```text
nums[i - 1] > nums[i + 1]
```

there is no integer value that can be both at least the left neighbor and at most the right neighbor.

We cannot connect both sides through index `i`.

We can still replace `nums[i]` and extend either:
- the non-decreasing run on the left by one element, or
- the non-decreasing run on the right by one element.

Therefore, we take the better of these two possibilities.

### Observation 5 — Endpoints need separate boundary handling

If `i == 0`, there is no left neighbor.

If `i == n - 1`, there is no right neighbor.

Replacing an endpoint can extend a non-decreasing run on the other side by one element. We can handle these cases by treating a missing side as a run of length zero.

---

## Why a Direct Greedy Scan Is Not Enough

A simple scan can find the longest non-decreasing segment in the original array:

```text
if nums[i] >= nums[i - 1]:
    extend current run
else:
    start a new run
```

But this does not fully solve the problem.

For example:

```text
[1, 2, 3, 0, 1, 2]
```

The original longest run has length `3`.

However, replacing the `0` with a suitable value can connect both sides:

```text
[1, 2, 3, 3, 1, 2]
```

This particular replacement does not connect the right side because `3 > 1`. The neighbor condition correctly rejects it.

The key is to evaluate the left and right runs around every candidate replacement position. A single current-run variable does not preserve enough information to make all these decisions.

---

## Main Idea

We use two arrays:

```text
left[i]  = length of the longest non-decreasing subarray ending at i
right[i] = length of the longest non-decreasing subarray starting at i
```

Then we try every index as the position to replace.

For a candidate index `i`, define:

```text
L = left[i - 1]   if i > 0, otherwise 0
R = right[i + 1]  if i + 1 < n, otherwise 0
```

The candidate subarray contains:
- the left run,
- the replaced element itself,
- the right run.

There are two cases.

### Case 1 — Both sides can be joined

If both neighbors exist and:

```text
nums[i - 1] <= nums[i + 1]
```

we can choose a replacement value that lies between them.

The total length is:

```text
L + 1 + R
```

### Case 2 — Both sides cannot be joined

If both neighbors exist and:

```text
nums[i - 1] > nums[i + 1]
```

we cannot connect both runs.

We choose the better side:

```text
max(L + 1, R + 1)
```

Equivalently:

```text
max(L, R) + 1
```

For a boundary index, the missing side has length zero, so the same combined expression naturally gives the correct extension.

We initialize the answer to the longest original non-decreasing run and evaluate every replacement position.

---

# Approach 1: Prefix and Suffix Dynamic Programming

<details>
<summary><strong>Approach summary</strong></summary>

- Build a prefix DP array from left to right.
- Build a suffix DP array from right to left.
- Enumerate every possible replacement index.
- Join both runs when the two outer neighbors are in non-decreasing order.
- Otherwise, extend only one side.
- Return the maximum length.

</details>

## State Definitions

Let:

```text
n = nums.length
```

Create two arrays of size `n`:

```text
left[n]
right[n]
```

### Prefix DP

`left[i]` represents the length of the longest non-decreasing subarray ending exactly at index `i`.

Initially:

```text
left[i] = 1
```

Every individual element forms a valid subarray of length one.

For each index from left to right:

```text
if nums[i] >= nums[i - 1]:
    left[i] = left[i - 1] + 1
else:
    left[i] = 1
```

Why?

If the current value is greater than or equal to the previous value, the current element can extend the previous non-decreasing run.

Otherwise, the run breaks, and a new run starts at the current element.

### Suffix DP

`right[i]` represents the length of the longest non-decreasing subarray starting exactly at index `i`.

Initially:

```text
right[i] = 1
```

We process the array from right to left.

For every index:

```text
if nums[i] <= nums[i + 1]:
    right[i] = right[i + 1] + 1
else:
    right[i] = 1
```

Why?

If the current element is less than or equal to the next element, it can be included in the non-decreasing suffix starting at `i + 1`.

Otherwise, the suffix cannot be extended.

## Transition Relations

The prefix transition is:

\[
left[i] =
\begin{cases}
left[i-1]+1 & \text{if } nums[i-1]\le nums[i]\\
1 & \text{otherwise}
\end{cases}
\]

The suffix transition is:

\[
right[i] =
\begin{cases}
right[i+1]+1 & \text{if } nums[i]\le nums[i+1]\\
1 & \text{otherwise}
\end{cases}
\]

The initial answer is:

\[
ans = \max_{0\le i<n} left[i]
\]

This is the longest valid subarray without making any replacement.

## How One Replacement Joins Two Runs

Suppose we replace the element at index `i`.

The longest available non-decreasing run immediately to its left has length:

\[
L =
\begin{cases}
left[i-1] & i>0\\
0 & i=0
\end{cases}
\]

The longest available non-decreasing run immediately to its right has length:

\[
R =
\begin{cases}
right[i+1] & i<n-1\\
0 & i=n-1
\end{cases}
\]

The replacement position contributes one element.

### Joining condition

When both neighbors exist:

```text
nums[i - 1] <= nums[i + 1]
```

A replacement value can be chosen between these neighbors.

Therefore:

\[
candidate = L+1+R
\]

### Non-joining condition

When:

```text
nums[i - 1] > nums[i + 1]
```

no value can satisfy both required inequalities.

Therefore:

\[
candidate = \max(L+1,R+1)
\]

The answer is the maximum of the original answer and every candidate.

## Algorithm

1. Read the array length `n`.
2. Create `left` and `right`, each initialized with `1`.
3. Traverse from index `1` to `n - 1` to build `left`.
4. Traverse from index `n - 2` down to `0` to build `right`.
5. Initialize `answer` with the maximum value in `left`.
6. Consider every index `i` as the replacement position.
7. Obtain the left run length `L` and right run length `R`, using zero when a side does not exist.
8. If both neighbors exist and `nums[i - 1] > nums[i + 1]`, update the answer using `max(L + 1, R + 1)`.
9. Otherwise, update the answer using `L + R + 1`.
10. Return the answer.

## Pseudocode

```text
function longestSubarray(nums):

    n = length(nums)

    left = array of size n filled with 1
    right = array of size n filled with 1

    for i from 1 to n - 1:

        if nums[i] >= nums[i - 1]:
            left[i] = left[i - 1] + 1

    for i from n - 2 down to 0:

        if nums[i] <= nums[i + 1]:
            right[i] = right[i + 1] + 1

    answer = maximum value in left

    for i from 0 to n - 1:

        L = left[i - 1] if i > 0 else 0
        R = right[i + 1] if i + 1 < n else 0

        if i > 0 and i + 1 < n
           and nums[i - 1] > nums[i + 1]:

            candidate = max(L + 1, R + 1)

        else:

            candidate = L + 1 + R

        answer = max(answer, candidate)

    return answer
```

---

## Java Implementation

**File:** `Solution.java`

```java
import java.util.Arrays;

class Solution {

    // Approach-1: Prefix and Suffix Dynamic Programming
    // T.C: O(n)
    // S.C: O(n)

    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // Step 1: Build non-decreasing prefix lengths.
        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {

                left[i] = left[i - 1] + 1;
            }
        }

        // Step 2: Build non-decreasing suffix lengths.
        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            }
        }

        // Step 3: Best answer without replacement.
        int ans = 1;

        for (int len : left) {

            ans = Math.max(ans, len);
        }

        // Step 4: Try replacing every index.
        for (int i = 0; i < n; i++) {

            int L = (i > 0) ? left[i - 1] : 0;
            int R = (i + 1 < n) ? right[i + 1] : 0;

            int candidate;

            // Both sides can be joined.
            if (i > 0 && i + 1 < n &&
                nums[i - 1] > nums[i + 1]) {

                candidate = Math.max(L + 1, R + 1);

            } else {

                candidate = L + 1 + R;
            }

            ans = Math.max(ans, candidate);
        }

        return ans;
    }
}
```

### Java Complexity

| Metric | Complexity | Explanation |
|---|---|---|
| Time | `O(n)` | Three linear traversals |
| Space | `O(n)` | Two arrays of length `n` |

---

## C++ Implementation

**File:** `Solution.cpp`

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1: Prefix and Suffix Dynamic Programming
    // T.C: O(n)
    // S.C: O(n)

    int longestSubarray(vector<int>& nums) {

        int n = nums.size();

        vector<int> left(n, 1);
        vector<int> right(n, 1);

        // Step 1: Build non-decreasing prefix lengths.
        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {

                left[i] = left[i - 1] + 1;
            }
        }

        // Step 2: Build non-decreasing suffix lengths.
        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            }
        }

        // Step 3: Best answer without replacement.
        int ans = *max_element(left.begin(), left.end());

        // Step 4: Try replacing every index.
        for (int i = 0; i < n; i++) {

            int L = (i > 0) ? left[i - 1] : 0;
            int R = (i + 1 < n) ? right[i + 1] : 0;

            int candidate;

            // Both sides can be joined.
            if (i > 0 && i + 1 < n &&
                nums[i - 1] > nums[i + 1]) {

                candidate = max(L + 1, R + 1);

            } else {

                candidate = L + 1 + R;
            }

            ans = max(ans, candidate);
        }

        return ans;
    }
};
```

### C++ Complexity

| Metric | Complexity | Explanation |
|---|---|---|
| Time | `O(n)` | Three linear traversals |
| Space | `O(n)` | Two vectors of length `n` |

---

## Python Implementation

**File:** `Solution.py`

```python
from typing import List


class Solution:

    # Approach-1: Prefix and Suffix Dynamic Programming
    # T.C: O(n)
    # S.C: O(n)

    def longestSubarray(self, nums: List[int]) -> int:

        n = len(nums)

        left = [1] * n
        right = [1] * n

        # Step 1: Build non-decreasing prefix lengths.
        for i in range(1, n):

            if nums[i] >= nums[i - 1]:

                left[i] = left[i - 1] + 1

        # Step 2: Build non-decreasing suffix lengths.
        for i in range(n - 2, -1, -1):

            if nums[i] <= nums[i + 1]:

                right[i] = right[i + 1] + 1

        # Step 3: Best answer without replacement.
        ans = max(left)

        # Step 4: Try replacing every index.
        for i in range(n):

            L = left[i - 1] if i > 0 else 0
            R = right[i + 1] if i + 1 < n else 0

            # Both sides can be joined.
            if (i > 0 and i + 1 < n and
                    nums[i - 1] > nums[i + 1]):

                candidate = max(L + 1, R + 1)

            else:

                candidate = L + 1 + R

            ans = max(ans, candidate)

        return ans
```

### Python Complexity

| Metric | Complexity | Explanation |
|---|---|---|
| Time | `O(n)` | Three linear traversals |
| Space | `O(n)` | Two lists of length `n` |

---

## Detailed Dry Run

Consider:

```text
nums = [1, 2, 3, 1, 2]
```

Array indices:

```text
Index:  0  1  2  3  4
Value:  1  2  3  1  2
```

### Step 1 — Build the left array

Initially:

```text
left = [1, 1, 1, 1, 1]
```

At index `1`:

```text
nums[1] >= nums[0]
2 >= 1
```

The run extends:

```text
left[1] = left[0] + 1 = 2
```

At index `2`:

```text
nums[2] >= nums[1]
3 >= 2
```

The run extends:

```text
left[2] = left[1] + 1 = 3
```

At index `3`:

```text
nums[3] >= nums[2]
1 >= 3
```

False. The run breaks:

```text
left[3] = 1
```

At index `4`:

```text
nums[4] >= nums[3]
2 >= 1
```

True:

```text
left[4] = left[3] + 1 = 2
```

Final prefix array:

```text
left = [1, 2, 3, 1, 2]
```

### Step 2 — Build the right array

Initially:

```text
right = [1, 1, 1, 1, 1]
```

We traverse from right to left.

At index `3`:

```text
nums[3] <= nums[4]
1 <= 2
```

True:

```text
right[3] = right[4] + 1 = 2
```

At index `2`:

```text
nums[2] <= nums[3]
3 <= 1
```

False:

```text
right[2] = 1
```

At index `1`:

```text
nums[1] <= nums[2]
2 <= 3
```

True:

```text
right[1] = right[2] + 1 = 2
```

At index `0`:

```text
nums[0] <= nums[1]
1 <= 2
```

True:

```text
right[0] = right[1] + 1 = 3
```

Final suffix array:

```text
right = [3, 2, 1, 2, 1]
```

### Step 3 — Initial answer

The longest original non-decreasing subarray has length:

```text
max(left) = 3
```

So:

```text
ans = 3
```

### Step 4 — Try every replacement index

For every index, calculate:

```text
L = left[i - 1] or 0
R = right[i + 1] or 0
```

| `i` | `nums[i]` | `L` | `R` | Neighbor condition | Candidate |
|---:|---:|---:|---:|---|---:|
| 0 | 1 | 0 | 2 | Boundary | 3 |
| 1 | 2 | 1 | 1 | `1 <= 3` | 3 |
| 2 | 3 | 2 | 2 | `2 > 1` | 3 |
| 3 | 1 | 3 | 1 | `3 > 2` | 4 |
| 4 | 2 | 1 | 0 | Boundary | 2 |

At index `3`:

```text
L = left[2] = 3
R = right[4] = 1
```

The neighboring values are:

```text
nums[2] = 3
nums[4] = 2
```

Since:

```text
3 > 2
```

we cannot join both sides.

The best candidate is:

```text
max(L + 1, R + 1)
= max(4, 2)
= 4
```

Therefore:

```text
ans = 4
```

Final output:

```text
4
```

---

## Second Example Dry Run

Consider:

```text
nums = [2, 2, 2, 2, 2]
```

Every adjacent pair is already non-decreasing.

Prefix array:

```text
left = [1, 2, 3, 4, 5]
```

Suffix array:

```text
right = [5, 4, 3, 2, 1]
```

The original array already gives:

```text
ans = 5
```

No replacement can produce a subarray longer than the complete array.

Final output:

```text
5
```

This example also demonstrates why the algorithm must preserve the original answer: replacing an element is optional, not mandatory.

---

## Boundary Cases

### Case 1 — Replacing the first element

```text
nums = [9, 1, 2, 3]
```

We can replace the first element with `1`:

```text
[1, 1, 2, 3]
```

The entire array becomes non-decreasing.

The algorithm handles this using:

```text
L = 0
R = right[1]
```

### Case 2 — Replacing the last element

```text
nums = [1, 2, 3, 0]
```

Replace the last element with `3`:

```text
[1, 2, 3, 3]
```

The algorithm handles this using:

```text
L = left[n - 2]
R = 0
```

### Case 3 — Strictly decreasing array

```text
nums = [5, 4, 3, 2, 1]
```

The original longest non-decreasing subarray has length `1`.

One replacement can repair only one position. It cannot make the entire strictly decreasing array non-decreasing.

The algorithm evaluates each possible position and returns the best achievable length.

### Case 4 — All elements equal

```text
nums = [4, 4, 4, 4]
```

The original array is already non-decreasing.

Answer:

```text
4
```

### Case 5 — Negative values

```text
nums = [-5, -3, -4, -2]
```

The comparisons work exactly the same way for negative values. No special handling is required.

### Case 6 — Minimum array length

```text
nums = [100]
```

Answer:

```text
1
```

The constraints guarantee that the array is not empty, so accessing `nums[0]` is safe.

---

## Correctness Proof

We prove that the algorithm returns the maximum possible length of a non-decreasing subarray after at most one replacement.

### Lemma 1

For every index `i`, `left[i]` is the length of the longest non-decreasing subarray ending at `i`.

**Proof:**

Every subarray ending at `i` contains `nums[i]`.

If `nums[i - 1] <= nums[i]`, the longest valid subarray ending at `i` can extend the longest valid subarray ending at `i - 1`. Thus:

```text
left[i] = left[i - 1] + 1
```

Otherwise, the adjacent pair violates the non-decreasing condition, so no valid subarray ending at `i` can include `i - 1`. The best possible subarray is the single element at `i`:

```text
left[i] = 1
```

Therefore, the recurrence computes the correct prefix length.

### Lemma 2

For every index `i`, `right[i]` is the length of the longest non-decreasing subarray starting at `i`.

**Proof:**

This follows symmetrically.

If `nums[i] <= nums[i + 1]`, the current element can extend the longest non-decreasing subarray starting at `i + 1`:

```text
right[i] = right[i + 1] + 1
```

Otherwise, the subarray cannot extend beyond `i`, so:

```text
right[i] = 1
```

Therefore, the suffix recurrence is correct.

### Lemma 3

For a fixed replacement index `i`, the algorithm calculates the maximum valid subarray length containing `i`.

**Proof:**

Any valid subarray containing `i` consists of:
- a contiguous portion immediately to the left of `i`,
- the replacement element at `i`,
- a contiguous portion immediately to the right of `i`.

The left portion must be non-decreasing and cannot be longer than `left[i - 1]`.

The right portion must be non-decreasing and cannot be longer than `right[i + 1]`.

If both neighbors exist and:

```text
nums[i - 1] <= nums[i + 1]
```

a replacement value can be selected between them. Both maximum runs can be connected, giving:

```text
left[i - 1] + 1 + right[i + 1]
```

If:

```text
nums[i - 1] > nums[i + 1]
```

no replacement value can satisfy both boundary inequalities. Therefore, at most one side can be joined to the replacement position, and the best length is:

```text
max(left[i - 1] + 1, right[i + 1] + 1)
```

At an endpoint, only one side exists, and the same calculation with a missing side of length zero is correct.

Thus, the algorithm calculates the best valid subarray containing the chosen replacement index.

### Theorem

The algorithm returns the maximum possible length.

**Proof:**

An optimal result either:
1. Uses no replacement, or
2. Replaces exactly one index `i`.

In the first case, the longest original non-decreasing subarray is captured by `max(left)`.

In the second case, the optimal replacement occurs at some index `i`. By Lemma 3, the algorithm evaluates the maximum achievable valid subarray containing that index.

Since the algorithm checks every possible index, it considers the optimal replacement position.

Taking the maximum across the original answer and all replacement candidates therefore returns the globally optimal length.

Hence, the algorithm is correct.

---

## Complexity Analysis

Let:

```text
n = nums.length
```

### Time Complexity

**1. Building the prefix array**

We visit each index once:

```text
O(n)
```

**2. Building the suffix array**

We visit each index once in reverse:

```text
O(n)
```

**3. Finding the original maximum**

We scan the prefix array:

```text
O(n)
```

**4. Evaluating replacement positions**

We visit each index once:

```text
O(n)
```

Total:

\[
O(n)+O(n)+O(n)+O(n)=O(n)
\]

<badge color="success">Time Complexity: O(n)</badge>

### Auxiliary Space Complexity

We create:

```text
left[n]
right[n]
```

Each array stores `n` integers.

Therefore:

\[
O(n)+O(n)=O(n)
\]

<badge color="success">Auxiliary Space: O(n)</badge>

The output is a single integer, so it requires constant additional space.

### Complexity Summary

| Operation | Time |
|---|---:|
| Build prefix DP | `O(n)` |
| Build suffix DP | `O(n)` |
| Find original maximum | `O(n)` |
| Evaluate replacements | `O(n)` |
| **Total** | **`O(n)`** |

| Space Usage | Complexity |
|---|---:|
| Prefix array | `O(n)` |
| Suffix array | `O(n)` |
| Other variables | `O(1)` |
| **Total auxiliary space** | **`O(n)`** |

---

## Why the Algorithm Is Linear

The algorithm does not try every possible subarray.

Instead, it compresses the information about all valid non-decreasing segments into two arrays.

Each element is processed:
- once while building prefix lengths,
- once while building suffix lengths,
- once while considering replacement.

No nested traversal over all pairs of indices is performed.

Therefore, even for the maximum input size of `100,000`, the algorithm performs only a constant number of linear passes.

---

## Common Mistakes

### Mistake 1 — Using `<` instead of `<=`

Incorrect:

```java
if (nums[i] > nums[i - 1])
```

Correct:

```java
if (nums[i] >= nums[i - 1])
```

The problem asks for a non-decreasing subarray. Equal adjacent values are allowed.

### Mistake 2 — Forgetting that replacement is optional

If the original array is already non-decreasing, the answer is `n`.

Always include the longest original run in the initial answer.

### Mistake 3 — Combining both sides without checking neighbors

Incorrect:

```text
candidate = L + 1 + R
```

This is not always possible.

Before joining both sides, verify:

```text
nums[i - 1] <= nums[i + 1]
```

Otherwise, the replacement cannot satisfy both sides.

### Mistake 4 — Forgetting endpoint indices

At index `0`, there is no left side.

At index `n - 1`, there is no right side.

Use zero for the missing run length and check neighbor indices before accessing the array.

### Mistake 5 — Confusing subarray with subsequence

A subarray must be contiguous.

We cannot skip an element to make the sequence non-decreasing.

### Mistake 6 — Assuming the replacement must be an existing array value

The replacement can be any integer.

When the left neighbor is `a` and the right neighbor is `b`, a valid replacement exists whenever:

```text
a <= b
```

For example, if `a = 3` and `b = 8`, we may choose `3`, `5`, or `8`.

### Mistake 7 — Returning the maximum prefix length only

`max(left)` gives the answer without replacement.

It does not account for joining two runs around a replaced element.

The final loop is essential.

---

## Edge Cases to Test

| Input | Expected Output | Reason |
|---|---:|---|
| `[7]` | `1` | Single element |
| `[2, 2, 2, 2]` | `4` | Already non-decreasing |
| `[1, 2, 3, 1, 2]` | `4` | One replacement extends a run |
| `[1, 2, 3, 0]` | `4` | Replace final element |
| `[9, 1, 2, 3]` | `4` | Replace first element |
| `[5, 4, 3, 2, 1]` | `2` | One replacement repairs only a local break |
| `[-5, -3, -4, -2]` | `4` | Negative values |
| `[1, 3, 2, 4, 5]` | `5` | Replace one element to connect the sequence |

---

## Interview Explanation

A concise way to explain the solution in an interview:

> I use two dynamic programming arrays. The prefix array stores the length of the longest non-decreasing subarray ending at each index, while the suffix array stores the length of the longest non-decreasing subarray starting at each index.
>
> First, I calculate both arrays in two linear passes. Then I consider every index as the element to replace.
>
> If the left neighbor is less than or equal to the right neighbor, I can choose a replacement value between them and connect both runs. The candidate length is the left run plus the replacement element plus the right run.
>
> If the left neighbor is greater than the right neighbor, I cannot connect both sides, so I extend whichever side gives the larger result.
>
> I also keep the longest original run because the replacement is optional. The overall time complexity is O(n), and the auxiliary space complexity is O(n).

---

## Revision Notes

### Prefix formula

```text
left[i] = left[i - 1] + 1
```

when:

```text
nums[i] >= nums[i - 1]
```

Otherwise:

```text
left[i] = 1
```

### Suffix formula

```text
right[i] = right[i + 1] + 1
```

when:

```text
nums[i] <= nums[i + 1]
```

Otherwise:

```text
right[i] = 1
```

### Replacement formula

Let:

```text
L = left[i - 1] or 0
R = right[i + 1] or 0
```

If both neighbors exist and:

```text
nums[i - 1] > nums[i + 1]
```

then:

```text
candidate = max(L + 1, R + 1)
```

Otherwise:

```text
candidate = L + 1 + R
```

### Complexity

```text
T.C: O(n)
S.C: O(n)
```

---

## Related Concepts

This problem is useful for practicing:

- Prefix dynamic programming
- Suffix dynamic programming
- Longest monotonic subarray
- Array traversal
- Local modification
- Greedy feasibility checks
- Combining adjacent segments
- Boundary-condition handling
- Linear-time optimization

### Patterns to remember

The prefix/suffix technique is especially useful when:
- A decision is made at one position.
- The best contribution from the left can be precomputed.
- The best contribution from the right can be precomputed.
- The decision at the current position determines whether both sides can be combined.

---

## Final Takeaway

The most important observation in this problem is that **replacing one element changes only the comparisons involving its immediate neighbors**.

By precomputing:
- the longest non-decreasing run ending at every index, and
- the longest non-decreasing run starting at every index,

we can evaluate every possible replacement position in constant time.

This gives a clean linear-time solution:

```text
Approach: Prefix + Suffix Dynamic Programming
T.C: O(n)
S.C: O(n)
```

The solution works for:
- already sorted arrays,
- arrays with repeated values,
- negative values,
- strictly decreasing arrays,
- and arrays where one replacement can join two non-decreasing runs.

---

## References

- [LeetCode Problem 3738 — Longest Non-Decreasing Subarray After Replacing at Most One Element](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)
- [LeetCode Editorial](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/editorial/)
- [Doocs LeetCode — Problem 3738](https://leetcode.doocs.org/en/lc/3738/)
