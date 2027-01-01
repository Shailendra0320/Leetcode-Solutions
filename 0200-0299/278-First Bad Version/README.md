# [278. First Bad Version](https://leetcode.com/problems/first-bad-version/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)
![Topics](https://img.shields.io/badge/Topics-Binary%20Search-blue)
![Languages](https://img.shields.io/badge/Languages-Java%20%7C%20C%2B%2B%20%7C%20Python-orange)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

- [Problem Statement](#problem-statement)
- [Understanding the Problem](#understanding-the-problem)
- [Examples](#examples)
- [Constraints](#constraints)
- [Pattern Recognition](#pattern-recognition)
- [Important Observations](#important-observations)
- [Why Binary Search Works](#why-binary-search-works)
- [Approach 1: Inclusive Binary Search](#approach-1-inclusive-binary-search--lower-bound)
- [Approach 2: Boundary-Based Binary Search](#approach-2-boundary-based-binary-search--first-true-template)
- [Approach Comparison](#approach-comparison)
- [Complete Java Code](#complete-java-code)
- [Complete C++ Code](#complete-c-code)
- [Complete Python Code](#complete-python-code)
- [Edge Cases](#edge-cases)
- [Common Mistakes](#common-mistakes)
- [Interview Explanation](#interview-explanation)
- [Key Takeaways](#key-takeaways)

---

## Problem Statement

You are given an integer `n`, representing the total number of product versions numbered from `1` to `n`.

At some point, a version becomes bad. Every version released after that version is also bad.

You are provided with an API:

```text
isBadVersion(version)
```

The API returns:
- `true` if the version is bad.
- `false` if the version is good.

Find and return the **first bad version** while minimizing the number of API calls.

**Problem link:** [LeetCode 278 — First Bad Version](https://leetcode.com/problems/first-bad-version/)

---

## Understanding the Problem

The versions always follow a monotonic pattern:

```text
Good Good Good Bad Bad Bad Bad
```

Once a bad version appears, all later versions are bad.

For example:

```text
n = 5
firstBad = 4
```

| Version | API result |
|---:|---|
| 1 | Good (`false`) |
| 2 | Good (`false`) |
| 3 | Good (`false`) |
| 4 | Bad (`true`) |
| 5 | Bad (`true`) |

The required answer is `4`.

The key is that we need the **first** bad version, not just any bad version.

## Examples

### Example 1

```text
Input: n = 5, bad = 4
Output: 4
```

Version `4` is the first version for which the API returns `true`.

### Example 2

```text
Input: n = 1, bad = 1
Output: 1
```

The only version is bad, so the answer is `1`.

## Constraints

```text
1 <= bad <= n <= 2^31 - 1
```

### Constraint observations

1. `n` can be very large, so linear search may require too many API calls.
2. The API result is monotonic: once it becomes true, it remains true.
3. Binary search reduces the number of API calls to `O(log n)`.
4. Use `left + (right - left) / 2` to calculate the midpoint safely in Java and C++.

---

## Pattern Recognition

This is a classic **Binary Search on the Answer / First True** problem.

Recognize this pattern when:
- The search space is ordered.
- A condition changes from false to true only once.
- Once the condition becomes true, it remains true.
- The task asks for the first position satisfying the condition.

Here the API behaves like:

```text
false false false true true true true
```

This monotonic structure lets us discard half of the remaining search range after each API call.

## Important Observations

### 1. The API is monotonic

If version `x` is bad, every version greater than `x` is also bad.

### 2. We need the first true position

Finding a bad middle version is not enough. We must continue searching to the left.

### 3. A good midpoint means search right

If `isBadVersion(mid)` is false, the first bad version must be after `mid`.

```text
left = mid + 1
```

### 4. A bad midpoint remains a candidate

If `isBadVersion(mid)` is true, the answer may be `mid` or an earlier version.

```text
right = mid
```

### 5. Avoid integer overflow

Prefer:

```text
mid = left + (right - left) / 2
```

over:

```text
mid = (left + right) / 2
```

## Why Binary Search Works

Suppose the versions are:

```text
1  2  3  4  5  6  7  8
G  G  G  B  B  B  B  B
```

At every iteration:
- If the middle version is good, the answer must be to its right.
- If the middle version is bad, the answer is at the middle or to its left.

Each API call eliminates approximately half of the candidates. Therefore, binary search finds the transition efficiently.

---

# Approach 1: Inclusive Binary Search - Lower Bound

<details>
<summary><strong>Core idea</strong></summary>

Maintain an inclusive search interval `[left, right]` that always contains the first bad version. If the middle version is bad, keep it as a candidate and search left. Otherwise, search right.

</details>

## Intuition

Initially, the first bad version can be anywhere from `1` to `n`.

```text
left = 1
right = n
```

Calculate the middle version and call the API.

**Case 1: Middle version is bad**

```text
isBadVersion(mid) == true
```

The first bad version is either `mid` or somewhere before it.

```text
right = mid
```

We retain `mid` because it may be the answer.

**Case 2: Middle version is good**

```text
isBadVersion(mid) == false
```

The first bad version must be after `mid`.

```text
left = mid + 1
```

Continue until `left == right`. That remaining position is the answer.

## Algorithm

1. Initialize `left = 1`, `right = n`.
2. Continue while `left < right`.
3. Calculate `mid = left + (right - left) / 2`.
4. If `isBadVersion(mid)` is true, set `right = mid`.
5. Otherwise, set `left = mid + 1`.
6. Return `left`.

## Dry Run - Approach 1

Input:

```text
n = 8
firstBad = 4
```

| Iteration | left | right | mid | API result | Action |
|---:|---:|---:|---:|---|---|
| 1 | 1 | 8 | 4 | Bad | `right = 4` |
| 2 | 1 | 4 | 2 | Good | `left = 3` |
| 3 | 3 | 4 | 3 | Good | `left = 4` |

Now `left == right == 4`.

Return:

```text
4
```

## Correctness - Approach 1

Maintain the invariant that the first bad version is always within `[left, right]`.

Initially, the invariant holds because the problem guarantees that a bad version exists in `[1, n]`.

- If `mid` is bad, the first bad version cannot be to the right of `mid`. Setting `right = mid` preserves the invariant.
- If `mid` is good, no version at or before `mid` can be the first bad version. Setting `left = mid + 1` preserves the invariant.

The interval strictly shrinks in each iteration. When `left == right`, only one candidate remains. By the invariant, it must be the first bad version.

Therefore, returning `left` is correct.

## Complexity - Approach 1

- **Time:** `O(log n)` API calls. Each iteration approximately halves the search interval.
- **Space:** `O(1)`. Only a constant number of variables are used.

---

# Approach 2: Boundary-Based Binary Search - First True Template

<details>
<summary><strong>Core idea</strong></summary>

Maintain two boundaries: a known-good boundary `left` and a known-bad boundary `right`. Use version `0` as a virtual good boundary and `n` as the known-bad boundary. When the boundaries become adjacent, `right` is the first bad version.

</details>

## Intuition

This approach uses a different binary-search invariant.

```text
left  = known good boundary
right = known bad boundary
```

The problem guarantees that at least one bad version exists, so `n` is bad.

We can treat version `0` as a virtual good boundary. We never call the API for version `0`.

Initially:

```text
left = 0
right = n
```

While the gap is greater than one:
- If `mid` is bad, move the bad boundary to `mid`.
- If `mid` is good, move the good boundary to `mid`.

When:

```text
right - left == 1
```

the boundaries are adjacent. Since `left` is good and `right` is bad, `right` is the first bad version.

## Algorithm

1. Initialize `left = 0`, `right = n`.
2. Continue while `right - left > 1`.
3. Calculate `mid = left + (right - left) / 2`.
4. If `isBadVersion(mid)` is true, set `right = mid`.
5. Otherwise, set `left = mid`.
6. Return `right`.

## Dry Run - Approach 2

Input:

```text
n = 8
firstBad = 4
```

| Iteration | left | right | mid | API result | Action |
|---:|---:|---:|---:|---|---|
| 1 | 0 | 8 | 4 | Bad | `right = 4` |
| 2 | 0 | 4 | 2 | Good | `left = 2` |
| 3 | 2 | 4 | 3 | Good | `left = 3` |

Now `right - left = 1`.

Return:

```text
4
```

## Correctness - Approach 2

We maintain two properties:
1. `left` is a known-good boundary. Initially, `0` is treated as a virtual good version.
2. `right` is a known-bad version. Initially, `n` is guaranteed to be bad.

If `mid` is bad, setting `right = mid` preserves the known-bad boundary. If `mid` is good, setting `left = mid` preserves the known-good boundary.

Each iteration reduces the gap between the boundaries. When the gap is one, there is no version between them. Since `left` is good and `right` is bad, `right` must be the first bad version.

Therefore, returning `right` is correct.

## Complexity - Approach 2

- **Time:** `O(log n)` API calls.
- **Space:** `O(1)`.

---

# Approach Comparison

| Feature | Approach 1 | Approach 2 |
|---|---|---|
| Technique | Inclusive binary search | Boundary-based binary search |
| Initial left | `1` | `0` (virtual good) |
| Initial right | `n` | `n` (known bad) |
| Loop condition | `left < right` | `right - left > 1` |
| Bad midpoint | `right = mid` | `right = mid` |
| Good midpoint | `left = mid + 1` | `left = mid` |
| Answer | `left` | `right` |
| Time | `O(log n)` | `O(log n)` |
| Space | `O(1)` | `O(1)` |

**Recommendation:** Approach 1 is the best default submission. It is the standard lower-bound template and is easy to reuse in first-occurrence problems. Approach 2 is useful for learning the general First True boundary template.

---

# Complete Java Code

File: `Solution.java`

LeetCode provides the `isBadVersion(version)` API and the `VersionControl` base class. Do not implement the API yourself.

```java
// Approach-1 (Inclusive Binary Search - Lower Bound)
// T.C : O(log n) API calls
// S.C : O(1)

public class Solution extends VersionControl {

    public int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            // Safe midpoint calculation
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {

                // Mid can be the first bad version
                right = mid;

            } else {

                // First bad version must be on the right
                left = mid + 1;
            }
        }

        return left;
    }
}


// Approach-2 (Boundary-Based Binary Search - First True)
// T.C : O(log n) API calls
// S.C : O(1)

class Solution2 extends VersionControl {

    public int firstBadVersion(int n) {

        // Virtual good boundary and known bad boundary
        int left = 0;
        int right = n;

        while (right - left > 1) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {

                // Maintain known bad boundary
                right = mid;

            } else {

                // Maintain known good boundary
                left = mid;
            }
        }

        return right;
    }
}
```

---

# Complete C++ Code

File: `Solution.cpp`

LeetCode provides the `isBadVersion(version)` API and the `VersionControl` interface.

```cpp
// Approach-1 (Inclusive Binary Search - Lower Bound)
// T.C : O(log n) API calls
// S.C : O(1)

class Solution : public VersionControl {

public:

    int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            // Safe midpoint calculation
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {

                // Mid can be the first bad version
                right = mid;

            } else {

                // First bad version must be on the right
                left = mid + 1;
            }
        }

        return left;
    }
};


// Approach-2 (Boundary-Based Binary Search - First True)
// T.C : O(log n) API calls
// S.C : O(1)

class Solution2 : public VersionControl {

public:

    int firstBadVersion(int n) {

        // Virtual good boundary and known bad boundary
        int left = 0;
        int right = n;

        while (right - left > 1) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {

                // Maintain known bad boundary
                right = mid;

            } else {

                // Maintain known good boundary
                left = mid;
            }
        }

        return right;
    }
};
```

---

# Complete Python Code

File: `Solution.py`

LeetCode provides the `isBadVersion(version)` API.

```python
# Approach-1 (Inclusive Binary Search - Lower Bound)
# T.C : O(log n) API calls
# S.C : O(1)

class Solution:

    def firstBadVersion(self, n: int) -> int:

        left = 1
        right = n

        while left < right:

            mid = left + (right - left) // 2

            if isBadVersion(mid):

                # Mid can be the first bad version
                right = mid

            else:

                # First bad version must be on the right
                left = mid + 1

        return left


# Approach-2 (Boundary-Based Binary Search - First True)
# T.C : O(log n) API calls
# S.C : O(1)

class Solution2:

    def firstBadVersion(self, n: int) -> int:

        # Virtual good boundary and known bad boundary
        left = 0
        right = n

        while right - left > 1:

            mid = left + (right - left) // 2

            if isBadVersion(mid):

                # Maintain known bad boundary
                right = mid

            else:

                # Maintain known good boundary
                left = mid

        return right
```

---

# Edge Cases

### 1. Only One Version

```text
n = 1
firstBad = 1
Output = 1
```

The only version is bad.

### 2. First Version Is Bad

```text
n = 5
firstBad = 1
Output = 1
```

The answer is at the beginning of the search range.

### 3. Last Version Is Bad

```text
n = 5
firstBad = 5
Output = 5
```

All previous versions are good.

### 4. Very Large n

```text
n = 2147483647
```

Use the overflow-safe midpoint calculation:

```text
mid = left + (right - left) / 2
```

---

# Common Mistakes

### Mistake 1: Using Linear Search

A linear scan can require `O(n)` API calls. Binary search reduces this to `O(log n)`.

### Mistake 2: Discarding a Bad Midpoint

Incorrect:

```text
if isBadVersion(mid):
    left = mid + 1
```

The midpoint itself may be the first bad version.

Correct:

```text
right = mid
```

### Mistake 3: Keeping a Good Midpoint as a Candidate

If `mid` is good, it cannot be the first bad version.

Correct:

```text
left = mid + 1
```

### Mistake 4: Integer Overflow

Avoid:

```text
mid = (left + right) / 2
```

Use:

```text
mid = left + (right - left) / 2
```

### Mistake 5: Returning Any Bad Version

The task asks for the first bad version. Continue searching left after finding a bad midpoint.

### Mistake 6: Calling the API for Version Zero

In Approach 2, version `0` is only a virtual good boundary. Never call `isBadVersion(0)`.

---

# Interview Explanation

> The versions follow a monotonic pattern: all versions before the first bad version are good, and all versions from that point onward are bad.
>
> Since the condition changes only once from false to true, I can use binary search to find the first true position.
>
> I initialize the search range from version 1 to version n. At each iteration, I calculate the middle version and call the `isBadVersion` API.
>
> If the middle version is bad, I move the right boundary to the middle because it may be the first bad version. If it is good, I move the left boundary to `mid + 1`.
>
> Once both boundaries meet, that position is the first bad version.
>
> The algorithm takes O(log n) API calls and O(1) extra space.

---

# Key Takeaways

1. Recognize monotonic conditions to identify binary-search opportunities.
2. This is a **First True / Lower Bound** binary-search problem.
3. If the middle value is bad, continue searching left.
4. If the middle value is good, continue searching right.
5. Keep midpoint calculation overflow-safe.
6. Use `left < right` for the inclusive lower-bound template.
7. Minimize API calls by using binary search instead of linear search.

## Final Complexity Summary

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Inclusive Binary Search | `O(log n)` | `O(1)` |
| Boundary-Based Binary Search | `O(log n)` | `O(1)` |

**Final recommendation:** Use **Approach 1 — Inclusive Binary Search** for your LeetCode submission. It is concise, efficient, and reusable for first-occurrence and lower-bound problems.

---

## Related Problems to Practice

- [704. Binary Search](https://leetcode.com/problems/binary-search/)
- [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/)
- [34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)
- [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)
- [374. Guess Number Higher or Lower](https://leetcode.com/problems/guess-number-higher-or-lower/)
