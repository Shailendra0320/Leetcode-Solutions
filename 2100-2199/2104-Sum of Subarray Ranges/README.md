# [2104. Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange)
![Topic](https://img.shields.io/badge/Topic-Array-blue)
![Topic](https://img.shields.io/badge/Topic-Monotonic%20Stack-purple)
![Complexity](https://img.shields.io/badge/Optimized%20Time-O(n)-brightgreen)
![Language](https://img.shields.io/badge/Languages-Java%20%7C%20C%2B%2B%20%7C%20Python-informational)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Statement](#1-problem-statement)
2. [Examples](#2-examples)
3. [Constraints](#3-constraints)
4. [Understanding the Problem](#4-understanding-the-problem)
5. [Important Observations](#5-important-observations)
6. [Approach 1: Brute Force with Running Minimum and Maximum](#6-approach-1-brute-force-with-running-minimum-and-maximum)
7. [Approach 2: Monotonic Stack and Contribution Technique](#7-approach-2-monotonic-stack-and-contribution-technique)
8. [Detailed Monotonic Stack Derivation](#8-detailed-monotonic-stack-derivation)
9. [Duplicate Element Handling](#9-duplicate-element-handling)
10. [Dry Run](#10-dry-run)
11. [Java Solutions](#11-java-solutions)
12. [C++ Solutions](#12-c-solutions)
13. [Python Solutions](#13-python-solutions)
14. [Correctness Proof](#14-correctness-proof)
15. [Complexity Analysis](#15-complexity-analysis)
16. [Edge Cases](#16-edge-cases)
17. [Common Mistakes](#17-common-mistakes)
18. [Interview Explanation](#18-interview-explanation)
19. [Key Takeaways](#19-key-takeaways)

---

## 1. Problem Statement

You are given an integer array `nums`.

The **range** of a non-empty subarray is defined as:

\[
\text{range}(subarray)=\max(subarray)-\min(subarray)
\]

Return the sum of the ranges of **all non-empty contiguous subarrays** of `nums`.

A subarray must contain consecutive elements from the original array.

### What does the problem ask?

For every possible starting index and ending index:

1. Consider the contiguous subarray between those indices.
2. Find its maximum element.
3. Find its minimum element.
4. Subtract the minimum from the maximum.
5. Add that range to the final answer.

The goal is to calculate this total efficiently.

**Official problem:** [LeetCode 2104 — Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/)

---

## 2. Examples

### Example 1

**Input:**

```text
nums = [1,2,3]
```

**Output:**

```text
4
```

**Explanation:**

All non-empty subarrays are:

| Subarray | Minimum | Maximum | Range |
|---|---:|---:|---:|
| `[1]` | 1 | 1 | 0 |
| `[2]` | 2 | 2 | 0 |
| `[3]` | 3 | 3 | 0 |
| `[1,2]` | 1 | 2 | 1 |
| `[2,3]` | 2 | 3 | 1 |
| `[1,2,3]` | 1 | 3 | 2 |

Therefore:

\[
0+0+0+1+1+2=\boxed{4}
\]

### Example 2

**Input:**

```text
nums = [1,3,3]
```

**Output:**

```text
4
```

**Explanation:**

| Subarray | Minimum | Maximum | Range |
|---|---:|---:|---:|
| `[1]` | 1 | 1 | 0 |
| `[3]` | 3 | 3 | 0 |
| `[3]` | 3 | 3 | 0 |
| `[1,3]` | 1 | 3 | 2 |
| `[3,3]` | 3 | 3 | 0 |
| `[1,3,3]` | 1 | 3 | 2 |

Therefore:

\[
0+0+0+2+0+2=\boxed{4}
\]

This example is particularly useful because it contains duplicate values. A correct monotonic-stack implementation must count subarrays with equal extrema exactly once.

### Example 3

**Input:**

```text
nums = [4,-2,-3,4,1]
```

**Output:**

```text
59
```

Negative values are allowed. The range is still maximum minus minimum, so it is never negative.

---

## 3. Constraints

- \(1 \le nums.length \le 1000\)
- \(-10^9 \le nums[i] \le 10^9\)

### Important constraint observations

1. The array can contain negative numbers.
2. Duplicate values are allowed.
3. A subarray is contiguous and non-empty.
4. The number of subarrays is:

\[
\frac{n(n+1)}{2}
\]

5. The final answer can exceed the 32-bit signed integer range. Use `long` in Java and `long long` in C++.

The constraints allow an \(O(n^2)\) solution, but the follow-up asks for an \(O(n)\) solution.

---

## 4. Understanding the Problem

For an array of length \(n\), every subarray is uniquely described by a pair of indices:

\[
0 \le left \le right < n
\]

For each pair, the contribution is:

\[
\max(nums[left..right])-\min(nums[left..right])
\]

Thus:

\[
Answer =
\sum_{0\le left\le right<n}
\left(
\max(nums[left..right])-\min(nums[left..right])
\right)
\]

We can separate the two sums:

\[
Answer =
\sum_{\text{all subarrays}}\max(subarray)
-
\sum_{\text{all subarrays}}\min(subarray)
\]

This separation is the key to the optimized solution.

Instead of calculating the range of every subarray individually, we can calculate:

- The sum of maximum elements over all subarrays.
- The sum of minimum elements over all subarrays.

Then subtract the second sum from the first.

---

## 5. Important Observations

### Observation 1: Single-element subarrays contribute zero

For a subarray containing one element:

\[
maximum=minimum
\]

Therefore:

\[
range=x-x=0
\]

We can include these subarrays in either approach without changing the result.

### Observation 2: Extending a subarray updates only its extrema

If the left endpoint is fixed and we extend the right endpoint, we can update the current minimum and maximum in constant time:

\[
currentMin=\min(currentMin,nums[right])
\]

\[
currentMax=\max(currentMax,nums[right])
\]

This leads to the \(O(n^2)\) approach.

### Observation 3: Count the contribution of each element

An element can be the maximum of many different subarrays.

Suppose `nums[i]` is the selected maximum. If it can extend:

- `leftCount` choices to the left, including index `i`.
- `rightCount` choices to the right, including index `i`.

Then the number of subarrays assigned to this occurrence as their maximum is:

\[
leftCount \times rightCount
\]

Its total maximum contribution is:

\[
nums[i]\times leftCount\times rightCount
\]

The same idea applies to minimum contributions.

### Observation 4: Monotonic stacks find the boundaries

A monotonic stack can efficiently find the nearest element that is greater or smaller than the current element.

Each index is pushed once and popped at most once, which makes the complete stack traversal linear.

---

## 6. Approach 1: Brute Force with Running Minimum and Maximum

### Intuition

Generate every subarray by choosing its starting index and extending its ending index.

For a fixed starting index:

1. Initialize the minimum and maximum to the first element.
2. Move the ending index forward.
3. Update the current minimum and maximum.
4. Add `currentMax - currentMin` to the answer.

We do not need to recalculate the minimum and maximum from scratch for every subarray.

### Algorithm

1. Initialize `answer = 0`.
2. Iterate over every starting index `left`.
3. Set `currentMin = nums[left]` and `currentMax = nums[left]`.
4. Iterate over every ending index `right` from `left` to `n - 1`.
5. Update the minimum and maximum using `nums[right]`.
6. Add `currentMax - currentMin` to the answer.
7. Return the answer.

### Pseudocode

```text
function subArrayRanges(nums):
    answer = 0
    n = length(nums)

    for left from 0 to n - 1:
        currentMin = nums[left]
        currentMax = nums[left]

        for right from left to n - 1:
            currentMin = min(currentMin, nums[right])
            currentMax = max(currentMax, nums[right])

            answer += currentMax - currentMin

    return answer
```

### Example walkthrough

```text
nums = [1, 2, 3]
```

Fix `left = 0`:

| right | Subarray | Current Min | Current Max | Added Range |
|---:|---|---:|---:|---:|
| 0 | `[1]` | 1 | 1 | 0 |
| 1 | `[1,2]` | 1 | 2 | 1 |
| 2 | `[1,2,3]` | 1 | 3 | 2 |

Contribution from this starting index:

\[
0+1+2=3
\]

Fix `left = 1`:

| right | Subarray | Current Min | Current Max | Added Range |
|---:|---|---:|---:|---:|
| 1 | `[2]` | 2 | 2 | 0 |
| 2 | `[2,3]` | 2 | 3 | 1 |

Contribution:

\[
0+1=1
\]

Fix `left = 2`:

| right | Subarray | Current Min | Current Max | Added Range |
|---:|---|---:|---:|---:|
| 2 | `[3]` | 3 | 3 | 0 |

Contribution:

\[
0
\]

Final answer:

\[
3+1+0=\boxed{4}
\]

### Complexity Analysis

There are \(n\) choices for the starting index. For each starting index, we visit at most \(n\) ending indices.

- **Time Complexity:** \(O(n^2)\)
- **Auxiliary Space Complexity:** \(O(1)\)

### Advantages

- Simple to understand and implement.
- Does not require an additional data structure.
- Efficient enough for the given constraint \(n \le 1000\).
- Useful as a reference implementation for testing the optimized solution.

### Disadvantages

- Examines every subarray.
- Does not achieve the requested \(O(n)\) follow-up complexity.

---

## 7. Approach 2: Monotonic Stack and Contribution Technique

<badge color="success">Recommended</badge>

### Intuition

The range of a subarray is:

\[
maximum-minimum
\]

Summing this expression over every subarray gives:

\[
Answer=TotalMaximum-TotalMinimum
\]

Instead of enumerating all subarrays, calculate the contribution of every array element when it acts as a maximum and when it acts as a minimum.

For each index `i`, we need to find how many subarrays use `nums[i]` as their maximum or minimum.

A monotonic stack finds the nearest blocking boundaries.

### Contribution as a maximum

For index `i`, define:

- `prevGreater[i]`: nearest index to the left with a value **strictly greater** than `nums[i]`.
- `nextGreaterOrEqual[i]`: nearest index to the right with a value **greater than or equal to** `nums[i]`.

The valid left endpoints are:

\[
prevGreater[i]+1,\ldots,i
\]

Their count is:

\[
leftCount=i-prevGreater[i]
\]

The valid right endpoints are:

\[
i,\ldots,nextGreaterOrEqual[i]-1
\]

Their count is:

\[
rightCount=nextGreaterOrEqual[i]-i
\]

Therefore:

\[
MaximumContribution_i =
nums[i]\times
(i-prevGreater[i])\times
(nextGreaterOrEqual[i]-i)
\]

Sum this contribution over every index to obtain `totalMaximum`.

### Contribution as a minimum

Similarly, define:

- `prevSmaller[i]`: nearest index to the left with a value **strictly smaller** than `nums[i]`.
- `nextSmallerOrEqual[i]`: nearest index to the right with a value **smaller than or equal to** `nums[i]`.

Then:

\[
MinimumContribution_i =
nums[i]\times
(i-prevSmaller[i])\times
(nextSmallerOrEqual[i]-i)
\]

Sum these contributions to obtain `totalMinimum`.

Finally:

\[
\boxed{Answer=totalMaximum-totalMinimum}
\]

### Stack implementation using a sentinel iteration

We can calculate each total with one monotonic-stack pass.

For maximum contributions:

- Maintain a stack of indices with a decreasing sequence of values.
- When the current value is greater than or equal to the value at the stack top, pop that index.
- The current index becomes its next greater-or-equal boundary.
- The new stack top, if it exists, is its previous strictly greater boundary.

For minimum contributions:

- Maintain a stack of indices with an increasing sequence of values.
- When the current value is less than or equal to the value at the stack top, pop that index.
- The current index becomes its next smaller-or-equal boundary.
- The new stack top, if it exists, is its previous strictly smaller boundary.

At the end, use a virtual iteration at index `n` to flush every remaining stack entry. This avoids inserting artificial numeric values that could conflict with the actual input range.

### Algorithm

**Maximum contribution pass:**

1. Initialize an empty stack and `totalMaximum = 0`.
2. Iterate `right` from `0` through `n`, inclusive.
3. While the stack is non-empty and either `right == n` or the current value is greater than or equal to the value at the stack top:
   - Pop the index `mid`.
   - The new stack top is `left`, or `-1` if the stack is empty.
   - The current index `right` is the right boundary.
   - Add:

\[
nums[mid]\times(mid-left)\times(right-mid)
\]

4. Push `right` only if `right < n`.

**Minimum contribution pass:**

Repeat the same process, but pop while the current value is less than or equal to the value at the stack top.

Subtract the minimum total from the maximum total.

### Pseudocode

```text
function sumOfSubarrayMaximums(nums):
    stack = empty stack
    total = 0
    n = length(nums)

    for right from 0 to n:
        while stack is not empty and
              (right == n or nums[stack.top] <= nums[right]):

            mid = stack.pop()

            if stack is empty:
                left = -1
            else:
                left = stack.top

            total += nums[mid] * (mid - left) * (right - mid)

        if right < n:
            stack.push(right)

    return total
```

```text
function sumOfSubarrayMinimums(nums):
    stack = empty stack
    total = 0
    n = length(nums)

    for right from 0 to n:
        while stack is not empty and
              (right == n or nums[stack.top] >= nums[right]):

            mid = stack.pop()

            if stack is empty:
                left = -1
            else:
                left = stack.top

            total += nums[mid] * (mid - left) * (right - mid)

        if right < n:
            stack.push(right)

    return total
```

```text
function subArrayRanges(nums):
    maximumSum = sumOfSubarrayMaximums(nums)
    minimumSum = sumOfSubarrayMinimums(nums)

    return maximumSum - minimumSum
```

### Why do we use a virtual index `n`?

At the end of the array, some indices may still remain in the stack because no real element to their right breaks their monotonic order.

The virtual index `n` forces all remaining indices to be popped.

For this final iteration, we do not access `nums[n]`. The condition checks `right == n` first, so the stack is safely flushed.

---

## 8. Detailed Monotonic Stack Derivation

Consider:

```text
nums = [1, 3, 2]
```

### Maximum contribution boundaries

For each index, find the previous strictly greater element and the next greater-or-equal element.

| Index | Value | Previous Greater | Next Greater or Equal | Left Choices | Right Choices |
|---:|---:|---:|---:|---:|---:|
| 0 | 1 | -1 | 1 | 1 | 1 |
| 1 | 3 | -1 | 3 | 2 | 2 |
| 2 | 2 | 1 | 3 | 1 | 1 |

Contributions:

- Index 0: \(1 \times 1 \times 1=1\)
- Index 1: \(3 \times 2 \times 2=12\)
- Index 2: \(2 \times 1 \times 1=2\)

Therefore:

\[
TotalMaximum=1+12+2=15
\]

### Minimum contribution boundaries

| Index | Value | Previous Smaller | Next Smaller or Equal | Left Choices | Right Choices |
|---:|---:|---:|---:|---:|---:|
| 0 | 1 | -1 | 3 | 1 | 3 |
| 1 | 3 | 0 | 2 | 1 | 1 |
| 2 | 2 | 0 | 3 | 2 | 1 |

Contributions:

- Index 0: \(1 \times 1 \times 3=3\)
- Index 1: \(3 \times 1 \times 1=3\)
- Index 2: \(2 \times 2 \times 1=4\)

Therefore:

\[
TotalMinimum=3+3+4=10
\]

Final result:

\[
15-10=\boxed{5}
\]

The subarrays are `[1]`, `[3]`, `[2]`, `[1,3]`, `[3,2]`, and `[1,3,2]`. Their ranges are `0, 0, 0, 2, 1, 2`, which sum to `5`.

---

## 9. Duplicate Element Handling

Duplicate values are the most important detail in the contribution method.

If equal values are allowed to claim the same subarray as its maximum or minimum, that subarray may be counted more than once.

We avoid double counting by using asymmetric comparisons.

### For maximum contributions

- Pop while `nums[stack.top] <= nums[right]`.
- This gives a previous **strictly greater** boundary.
- The current index acts as the next **greater than or equal** boundary for popped indices.

### For minimum contributions

- Pop while `nums[stack.top] >= nums[right]`.
- This gives a previous **strictly smaller** boundary.
- The current index acts as the next **smaller than or equal** boundary for popped indices.

This convention assigns an interval with repeated maximum or minimum values to one selected occurrence, rather than counting it for every equal occurrence.

### Example: `[1, 3, 3]`

The two occurrences of `3` can both be the maximum of some subarrays, but a subarray containing both `3`s must be assigned to exactly one of them.

Using the `<=` pop condition for maximum contributions assigns such ties consistently to the rightmost equal maximum.

Using the `>=` pop condition for minimum contributions similarly assigns ties consistently.

**Do not change one comparison operator casually.** The left and right boundary conventions must remain consistent.

---

## 10. Dry Run

Input:

```text
nums = [1, 2, 3]
```

### Maximum contributions

The maximum contribution pass uses a decreasing stack.

| Current Index | Current Value | Popped Index | Left Boundary | Right Boundary | Contribution |
|---:|---:|---:|---:|---:|---:|
| 0 | 1 | — | — | — | — |
| 1 | 2 | 0 | -1 | 1 | \(1 \times 1 \times 1=1\) |
| 2 | 3 | 1 | -1 | 2 | \(2 \times 2 \times 1=4\) |
| 3 (sentinel) | — | 2 | -1 | 3 | \(3 \times 3 \times 1=9\) |

\[
TotalMaximum=1+4+9=14
\]

### Minimum contributions

The minimum contribution pass uses an increasing stack.

| Current Index | Current Value | Popped Index | Left Boundary | Right Boundary | Contribution |
|---:|---:|---:|---:|---:|---:|
| 0 | 1 | — | — | — | — |
| 1 | 2 | — | — | — | — |
| 2 | 3 | — | — | — | — |
| 3 (sentinel) | — | 2 | 1 | 3 | \(3 \times 1 \times 1=3\) |
| 3 (sentinel) | — | 1 | 0 | 3 | \(2 \times 1 \times 2=4\) |
| 3 (sentinel) | — | 0 | -1 | 3 | \(1 \times 1 \times 3=3\) |

\[
TotalMinimum=3+4+3=10
\]

### Final calculation

\[
Answer=14-10=\boxed{4}
\]

---

## 11. Java Solutions

Both approaches are included below. Submit the `Solution` class for the selected approach.

### Approach 1 — Brute Force

```java
class Solution {

    // Approach-1 (Brute Force with Running Minimum and Maximum)
    // T.C: O(n^2)
    // S.C: O(1)

    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;

        for (int left = 0; left < n; left++) {
            int currentMin = nums[left];
            int currentMax = nums[left];

            for (int right = left; right < n; right++) {
                currentMin = Math.min(currentMin, nums[right]);
                currentMax = Math.max(currentMax, nums[right]);

                answer += (long) currentMax - currentMin;
            }
        }

        return answer;
    }
}
```

### Approach 2 — Monotonic Stack

```java
import java.util.*;

class Solution {

    // Approach-2 (Monotonic Stack + Contribution Technique)
    // T.C: O(n)
    // S.C: O(n)

    public long subArrayRanges(int[] nums) {
        return sumOfSubarrayMaximums(nums)
             - sumOfSubarrayMinimums(nums);
    }

    private long sumOfSubarrayMaximums(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long total = 0;

        for (int right = 0; right <= n; right++) {

            while (!stack.isEmpty() &&
                   (right == n ||
                    nums[stack.peek()] <= nums[right])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                long leftCount = mid - left;
                long rightCount = right - mid;

                total += (long) nums[mid] * leftCount * rightCount;
            }

            if (right < n) {
                stack.push(right);
            }
        }

        return total;
    }

    private long sumOfSubarrayMinimums(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long total = 0;

        for (int right = 0; right <= n; right++) {

            while (!stack.isEmpty() &&
                   (right == n ||
                    nums[stack.peek()] >= nums[right])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                long leftCount = mid - left;
                long rightCount = right - mid;

                total += (long) nums[mid] * leftCount * rightCount;
            }

            if (right < n) {
                stack.push(right);
            }
        }

        return total;
    }
}
```

---

## 12. C++ Solutions

### Approach 1 — Brute Force

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Brute Force with Running Minimum and Maximum)
    // T.C: O(n^2)
    // S.C: O(1)

    long long subArrayRanges(vector<int>& nums) {
        int n = nums.size();
        long long answer = 0;

        for (int left = 0; left < n; left++) {
            int currentMin = nums[left];
            int currentMax = nums[left];

            for (int right = left; right < n; right++) {
                currentMin = min(currentMin, nums[right]);
                currentMax = max(currentMax, nums[right]);

                answer += (long long) currentMax - currentMin;
            }
        }

        return answer;
    }
};
```

### Approach 2 — Monotonic Stack

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

private:

    long long sumOfSubarrayMaximums(vector<int>& nums) {
        int n = nums.size();
        stack<int> st;
        long long total = 0;

        for (int right = 0; right <= n; right++) {

            while (!st.empty() &&
                   (right == n || nums[st.top()] <= nums[right])) {

                int mid = st.top();
                st.pop();

                int left = st.empty() ? -1 : st.top();

                long long leftCount = mid - left;
                long long rightCount = right - mid;

                total += 1LL * nums[mid] * leftCount * rightCount;
            }

            if (right < n) {
                st.push(right);
            }
        }

        return total;
    }

    long long sumOfSubarrayMinimums(vector<int>& nums) {
        int n = nums.size();
        stack<int> st;
        long long total = 0;

        for (int right = 0; right <= n; right++) {

            while (!st.empty() &&
                   (right == n || nums[st.top()] >= nums[right])) {

                int mid = st.top();
                st.pop();

                int left = st.empty() ? -1 : st.top();

                long long leftCount = mid - left;
                long long rightCount = right - mid;

                total += 1LL * nums[mid] * leftCount * rightCount;
            }

            if (right < n) {
                st.push(right);
            }
        }

        return total;
    }

public:

    // Approach-2 (Monotonic Stack + Contribution Technique)
    // T.C: O(n)
    // S.C: O(n)

    long long subArrayRanges(vector<int>& nums) {
        return sumOfSubarrayMaximums(nums)
             - sumOfSubarrayMinimums(nums);
    }
};
```

---

## 13. Python Solutions

### Approach 1 — Brute Force

```python
class Solution:

    # Approach-1 (Brute Force with Running Minimum and Maximum)
    # T.C: O(n^2)
    # S.C: O(1)

    def subArrayRanges(self, nums: List[int]) -> int:
        n = len(nums)
        answer = 0

        for left in range(n):
            current_min = nums[left]
            current_max = nums[left]

            for right in range(left, n):
                current_min = min(current_min, nums[right])
                current_max = max(current_max, nums[right])

                answer += current_max - current_min

        return answer
```

### Approach 2 — Monotonic Stack

```python
class Solution:

    # Approach-2 (Monotonic Stack + Contribution Technique)
    # T.C: O(n)
    # S.C: O(n)

    def subArrayRanges(self, nums: List[int]) -> int:

        def sum_of_subarray_maximums():
            stack = []
            total = 0
            n = len(nums)

            for right in range(n + 1):

                while stack and (
                    right == n or nums[stack[-1]] <= nums[right]
                ):
                    mid = stack.pop()

                    left = stack[-1] if stack else -1

                    left_count = mid - left
                    right_count = right - mid

                    total += nums[mid] * left_count * right_count

                if right < n:
                    stack.append(right)

            return total

        def sum_of_subarray_minimums():
            stack = []
            total = 0
            n = len(nums)

            for right in range(n + 1):

                while stack and (
                    right == n or nums[stack[-1]] >= nums[right]
                ):
                    mid = stack.pop()

                    left = stack[-1] if stack else -1

                    left_count = mid - left
                    right_count = right - mid

                    total += nums[mid] * left_count * right_count

                if right < n:
                    stack.append(right)

            return total

        return (
            sum_of_subarray_maximums()
            - sum_of_subarray_minimums()
        )
```

---

## 14. Correctness Proof

We prove that the monotonic-stack approach returns the sum of the ranges of all non-empty subarrays.

### Lemma 1: Every subarray is assigned exactly one maximum occurrence

For each index `i`, the maximum contribution pass uses:

- The nearest strictly greater element to the left.
- The nearest greater-or-equal element to the right.

A subarray assigned to index `i` must contain `i` and must not cross either boundary.

The asymmetric treatment of equal values ensures that when a subarray contains multiple occurrences of its maximum, exactly one selected occurrence owns that subarray.

Therefore, every subarray contributes its maximum value exactly once to the maximum total.

### Lemma 2: Every subarray is assigned exactly one minimum occurrence

The minimum contribution pass uses:

- The nearest strictly smaller element to the left.
- The nearest smaller-or-equal element to the right.

The same boundary argument applies, with equal minimum values assigned consistently to one occurrence.

Therefore, every subarray contributes its minimum value exactly once to the minimum total.

### Lemma 3: The contribution formula counts all subarrays assigned to an index

For a fixed index `i`, let `left` and `right` be its blocking boundaries.

There are:

\[
i-left
\]

valid choices for the starting index and:

\[
right-i
\]

valid choices for the ending index.

Every valid pair forms a subarray assigned to index `i`. Thus the number of such subarrays is:

\[
(i-left)(right-i)
\]

Multiplying by `nums[i]` gives the total contribution of this occurrence.

### Theorem: The algorithm returns the sum of all subarray ranges

By Lemma 1, `totalMaximum` equals the sum of maximum elements over all subarrays.

By Lemma 2, `totalMinimum` equals the sum of minimum elements over all subarrays.

For every subarray:

\[
range=maximum-minimum
\]

Summing over all subarrays gives:

\[
Answer=totalMaximum-totalMinimum
\]

The algorithm computes exactly this expression, so it returns the required answer.

---

## 15. Complexity Analysis

Let \(n\) be the length of `nums`.

| Approach | Time Complexity | Auxiliary Space |
|---|---:|---:|
| Brute Force with running min/max | \(O(n^2)\) | \(O(1)\) |
| Monotonic Stack | \(O(n)\) | \(O(n)\) |

### Why is the monotonic-stack solution \(O(n)\)?

In each contribution pass:

- Every index is pushed onto the stack once.
- Every index is popped from the stack at most once.
- Each push and pop takes constant time.
- The final sentinel iteration only flushes remaining elements.

Therefore, one pass takes \(O(n)\) time.

We perform two passes:

1. Maximum contribution.
2. Minimum contribution.

Thus:

\[
O(n)+O(n)=O(n)
\]

The stack can contain up to \(n\) indices, so auxiliary space is \(O(n)\).

### Why use 64-bit arithmetic?

The maximum possible number of subarrays is:

\[
\frac{n(n+1)}{2}
\]

Each range can be as large as:

\[
10^9-(-10^9)=2\times10^9
\]

Even for the given maximum array length, the total can be much larger than a 32-bit signed integer.

Use:

- Java: `long`
- C++: `long long`
- Python: built-in `int` (arbitrary precision)

In Java and C++, cast before multiplication so that intermediate products are also evaluated in 64-bit arithmetic.

---

## 16. Edge Cases

### Case 1: One element

```text
nums = [5]
Output = 0
```

The only subarray is `[5]`, whose range is zero.

### Case 2: All elements are equal

```text
nums = [2, 2, 2]
Output = 0
```

Every subarray has equal minimum and maximum.

### Case 3: Strictly increasing array

```text
nums = [1, 2, 3]
Output = 4
```

The maximum and minimum contributions are handled by opposite stack orders.

### Case 4: Strictly decreasing array

```text
nums = [3, 2, 1]
Output = 4
```

The result is the same as for the reversed increasing array.

### Case 5: Negative numbers

```text
nums = [-3, -1, -2]
Output = 5
```

For example, the range of `[-3, -1]` is:

\[
-1-(-3)=2
\]

### Case 6: Duplicate maximum and minimum values

```text
nums = [1, 3, 3]
Output = 4
```

Tie handling must prevent double counting.

### Case 7: Large positive and negative values

```text
nums = [-1000000000, 1000000000]
Output = 2000000000
```

Use 64-bit arithmetic for the accumulated result and contribution products.

---

## 17. Common Mistakes

1. **Calculating each subarray's minimum and maximum from scratch.**  
   This can lead to an \(O(n^3)\) implementation. Maintain the current minimum and maximum for the brute-force approach.

2. **Forgetting that subarrays are contiguous.**  
   Do not count arbitrary subsequences.

3. **Using the wrong stack comparison.**  
   Equal values need a consistent ownership convention. The provided implementation uses `<=` for maximum contributions and `>=` for minimum contributions.

4. **Double counting duplicate extrema.**  
   Using symmetric strict/non-strict boundaries incorrectly can assign one subarray to multiple equal elements.

5. **Forgetting to flush the stack.**  
   The virtual index `n` ensures that all remaining indices receive their contributions.

6. **Accessing `nums[n]`.**  
   The sentinel is an index used to trigger popping, not a real array element. The code checks `right == n` before accessing `nums[right]`.

7. **Using 32-bit arithmetic.**  
   The accumulated answer may exceed the integer range.

8. **Multiplying before converting to 64-bit.**  
   In Java and C++, cast the value or one factor before multiplication.

9. **Subtracting in the wrong order.**  
   The required expression is:

\[
TotalMaximum-TotalMinimum
\]

10. **Returning only the maximum or minimum sum.**  
    Both contributions are necessary.

---

## 18. Interview Explanation

A concise way to explain the optimized solution:

> The range of each subarray is its maximum minus its minimum. Instead of enumerating all subarrays, I separate the answer into the sum of all subarray maximums minus the sum of all subarray minimums.
>
> I calculate each sum using a monotonic stack. For every index, I find the nearest blocking element on the left and right. These boundaries tell me how many subarrays use the current value as their maximum or minimum.
>
> If the number of valid left choices is `leftCount` and the number of valid right choices is `rightCount`, the number of subarrays assigned to this index is their product. Its contribution is the value multiplied by that product.
>
> I use asymmetric comparisons to handle duplicate values without double counting. Each index is pushed and popped at most once, so both passes together take linear time.

### Important formulas to remember

**Maximum contribution:**

\[
nums[i]\times(i-prevGreater[i])
\times(nextGreaterOrEqual[i]-i)
\]

**Minimum contribution:**

\[
nums[i]\times(i-prevSmaller[i])
\times(nextSmallerOrEqual[i]-i)
\]

**Final answer:**

\[
\boxed{TotalMaximum-TotalMinimum}
\]

---

## 19. Key Takeaways

- A subarray range is `maximum - minimum`.
- Separate the total into maximum contributions and minimum contributions.
- Contribution counting avoids enumerating every subarray.
- Monotonic stacks efficiently find nearest greater and smaller boundaries.
- The product of left choices and right choices counts the subarrays assigned to an index.
- Asymmetric comparisons are essential when duplicate values exist.
- Use a sentinel iteration to flush the stack safely.
- Use 64-bit arithmetic for the result.
- The optimized solution runs in \(O(n)\) time and \(O(n)\) auxiliary space.

### Final Approach Comparison

| Feature | Approach 1 | Approach 2 |
|---|---|---|
| Technique | Nested loops | Monotonic stack |
| Maintains | Running minimum and maximum | Previous/next blocking boundaries |
| Time | \(O(n^2)\) | \(O(n)\) |
| Auxiliary Space | \(O(1)\) | \(O(n)\) |
| Implementation | Simple | More advanced |
| Best use | Understanding and verification | Optimal interview solution |

**Recommended for submission:** Approach 2 — Monotonic Stack + Contribution Technique.

---

## Related Concepts

- [Monotonic Stack](https://leetcode.com/tag/monotonic-stack/)
- [Stack](https://leetcode.com/tag/stack/)
- [Array](https://leetcode.com/tag/array/)
- [LeetCode 907 — Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/)
- [LeetCode 2104 — Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/)

---

**Problem:** [2104. Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/)  
**Difficulty:** Medium  
**Primary Pattern:** Monotonic Stack + Contribution Technique  
**Optimal Complexity:** \(O(n)\) Time | \(O(n)\) Auxiliary Space
