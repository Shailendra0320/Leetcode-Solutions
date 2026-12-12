# [3732. Maximum Product of Three Elements After One Replacement](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/)

![LeetCode](https://img.shields.io/badge/LeetCode-3732-orange?logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)
![Topics](https://img.shields.io/badge/Topics-Array%20%7C%20Greedy%20%7C%20Math-blue)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## 1. Problem Statement

You are given an integer array `nums`.

You must replace **exactly one element** with any integer in the inclusive range `[-100000, 100000]`.

After the replacement, choose three elements at **distinct indices** from the modified array and maximize their product. Return the maximum achievable product.

Important:
- Exactly one array element must be replaced.
- The replacement index must be different from the two other selected indices.
- The replacement may be positive, negative, or zero.
- The array has at least three elements.

## 2. Examples

### Example 1

```text
Input: nums = [-5, 7, 0]
Output: 3500000
```

Replace `0` with `-100000`:

```text
(-5) * 7 * (-100000) = 3500000
```

### Example 2

```text
Input: nums = [-4, -2, -1, -3]
Output: 1200000
```

Use `-4` and `-3`, and replace another element with `100000`:

```text
(-4) * 100000 * (-3) = 1200000
```

### Example 3

```text
Input: nums = [0, 10, 0]
Output: 0
```

Exactly one element is replaced, leaving two original zero values. The product is therefore zero.

## 3. Constraints

```text
3 <= nums.length <= 10^5
-10^5 <= nums[i] <= 10^5
-10^5 <= replacement <= 10^5
```

## 4. Understanding the Problem

We need to maximize the product of three elements after changing exactly one array element.

The key observation is that we can choose two original elements and use a third, distinct index for the replacement. Since `nums.length >= 3`, such a third index always exists.

For a chosen pair `(a, b)`, we can replace the third element with either `100000` or `-100000`. We choose the sign that makes the product non-negative.

Therefore, the best product for a fixed pair is:

\[
100000 \times |a| \times |b|
\]

So the problem becomes finding the two elements with the largest absolute values.

## 5. Key Observations

1. The replacement can have an absolute value of at most `100000`.
2. Every original element also has an absolute value at most `100000`.
3. We can always replace an index outside the selected pair because `n >= 3`.
4. The sign of the replacement can be chosen to make the product non-negative.
5. Only the two largest absolute values matter.
6. Sorting is unnecessary; we can track those two values in one pass.

## 6. Mathematical Derivation

Let `K = 100000`.

For any two distinct original elements `a` and `b`, the replacement `x` satisfies:

\[
|x| \le K
\]

Thus:

\[
|a \cdot b \cdot x| \le K \cdot |a| \cdot |b|
\]

This bound is achievable by choosing `x = K` or `x = -K` with the appropriate sign. If `a*b = 0`, the product is zero either way.

To maximize the result, select the pair with the largest product of absolute values. These are exactly the two largest absolute values in the array.

Let them be `maxAbs1` and `maxAbs2`.

\[
\boxed{Answer = 100000 \times maxAbs1 \times maxAbs2}
\]

---

## 7. Approach 1 — Sorting by Absolute Value

### Intuition

Sort the array according to the absolute value of each element. The last two elements then have the largest absolute values.

The answer is:

```text
abs(nums[n - 1]) * abs(nums[n - 2]) * 100000
```

### Pseudocode

```text
function maxProduct(nums):
    sort nums by absolute value
    n = length(nums)
    first = abs(nums[n - 1])
    second = abs(nums[n - 2])
    return first * second * 100000
```

### Java

```java
import java.util.*;

class Solution {

    // Approach-1 (Sorting by Absolute Value)
    // T.C: O(N log N)
    // S.C: O(N) for boxed array

    public long maxProduct(int[] nums) {
        Integer[] arr = new Integer[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[i];
        }

        Arrays.sort(arr, (a, b) ->
            Integer.compare(Math.abs(a), Math.abs(b))
        );

        int n = arr.length;

        long first = Math.abs((long) arr[n - 1]);
        long second = Math.abs((long) arr[n - 2]);

        return first * second * 100000L;
    }
}
```

### C++

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-1 (Sorting by Absolute Value)
    // T.C: O(N log N)
    // S.C: O(log N) auxiliary stack space (implementation-dependent)

    long long maxProduct(vector<int>& nums) {
        sort(nums.begin(), nums.end(),
             [](int a, int b) {
                 return abs(a) < abs(b);
             });

        int n = nums.size();

        long long first = abs((long long)nums[n - 1]);
        long long second = abs((long long)nums[n - 2]);

        return first * second * 100000LL;
    }
};
```

### Python

```python
class Solution:

    # Approach-1 (Sorting by Absolute Value)
    # T.C: O(N log N)
    # S.C: O(N) for sorted copy

    def maxProduct(self, nums: list[int]) -> int:
        arr = sorted(nums, key=abs)

        first = abs(arr[-1])
        second = abs(arr[-2])

        return first * second * 100000
```

### Complexity

| Metric | Complexity |
|---|---|
| Time | `O(N log N)` |
| Auxiliary Space | Language-dependent; Python sorted copy is `O(N)`, Java boxed array is `O(N)`, C++ sort stack is typically `O(log N)`. |

Sorting works, but we only need two values.

---

## 8. Approach 2 — Single Traversal (Two Largest Absolute Values)

<badge>Recommended</badge>

### Intuition

Maintain two variables:

```text
maxAbs1 = largest absolute value
maxAbs2 = second-largest absolute value
```

For every number:
1. Calculate its absolute value.
2. If it is greater than `maxAbs1`, move the old `maxAbs1` into `maxAbs2` and update `maxAbs1`.
3. Otherwise, if it is greater than `maxAbs2`, update `maxAbs2`.

Finally:

```text
answer = maxAbs1 * maxAbs2 * 100000
```

### Pseudocode

```text
function maxProduct(nums):
    maxAbs1 = 0
    maxAbs2 = 0

    for num in nums:
        value = abs(num)

        if value > maxAbs1:
            maxAbs2 = maxAbs1
            maxAbs1 = value
        else if value > maxAbs2:
            maxAbs2 = value

    return maxAbs1 * maxAbs2 * 100000
```

### Java

```java
class Solution {

    // Approach-2 (Single Traversal: Two Largest Absolute Values)
    // T.C: O(N)
    // S.C: O(1)

    public long maxProduct(int[] nums) {
        long maxAbs1 = 0;
        long maxAbs2 = 0;

        for (int num : nums) {
            long value = Math.abs((long) num);

            if (value > maxAbs1) {
                maxAbs2 = maxAbs1;
                maxAbs1 = value;
            } else if (value > maxAbs2) {
                maxAbs2 = value;
            }
        }

        return maxAbs1 * maxAbs2 * 100000L;
    }
}
```

### C++

```cpp
class Solution {
public:

    // Approach-2 (Single Traversal: Two Largest Absolute Values)
    // T.C: O(N)
    // S.C: O(1)

    long long maxProduct(vector<int>& nums) {
        long long maxAbs1 = 0;
        long long maxAbs2 = 0;

        for (int num : nums) {
            long long value = abs((long long)num);

            if (value > maxAbs1) {
                maxAbs2 = maxAbs1;
                maxAbs1 = value;
            }
            else if (value > maxAbs2) {
                maxAbs2 = value;
            }
        }

        return maxAbs1 * maxAbs2 * 100000LL;
    }
};
```

### Python

```python
class Solution:

    # Approach-2 (Single Traversal: Two Largest Absolute Values)
    # T.C: O(N)
    # S.C: O(1)

    def maxProduct(self, nums: list[int]) -> int:
        max_abs1 = 0
        max_abs2 = 0

        for num in nums:
            value = abs(num)

            if value > max_abs1:
                max_abs2 = max_abs1
                max_abs1 = value
            elif value > max_abs2:
                max_abs2 = value

        return max_abs1 * max_abs2 * 100000
```

### Complexity

| Metric | Complexity | Explanation |
|---|---:|---|
| Time | `O(N)` | One traversal of the array. |
| Auxiliary Space | `O(1)` | Only two variables are maintained. |

---

## 9. Dry Run — Example 1

```text
nums = [-5, 7, 0]
```

Initialize:

```text
maxAbs1 = 0
maxAbs2 = 0
```

| Number | Absolute value | maxAbs1 | maxAbs2 |
|---:|---:|---:|---:|
| `-5` | 5 | 5 | 0 |
| `7` | 7 | 7 | 5 |
| `0` | 0 | 7 | 5 |

Calculate:

```text
answer = 7 * 5 * 100000
       = 3500000
```

One valid replacement is `0 -> -100000`:

```text
[-5, 7, -100000]
(-5) * 7 * (-100000) = 3500000
```

## 10. Dry Run — Example 2

```text
nums = [-4, -2, -1, -3]
```

| Number | Absolute value | maxAbs1 | maxAbs2 |
|---:|---:|---:|---:|
| `-4` | 4 | 4 | 0 |
| `-2` | 2 | 4 | 2 |
| `-1` | 1 | 4 | 2 |
| `-3` | 3 | 4 | 3 |

Calculate:

```text
answer = 4 * 3 * 100000
       = 1200000
```

One valid modified array is:

```text
[-4, 100000, -1, -3]
```

Choose `-4`, `100000`, and `-3`:

```text
(-4) * 100000 * (-3) = 1200000
```

## 11. Dry Run — Example 3

```text
nums = [0, 10, 0]
```

| Number | Absolute value | maxAbs1 | maxAbs2 |
|---:|---:|---:|---:|
| `0` | 0 | 0 | 0 |
| `10` | 10 | 10 | 0 |
| `0` | 0 | 10 | 0 |

```text
answer = 10 * 0 * 100000 = 0
```

Replacing exactly one element leaves two original zero values, so the product remains zero.

---

## 12. Correctness Proof

### Lemma 1

For any two distinct original elements `a` and `b`, the maximum product achievable by replacing a third index is:

\[
100000 \cdot |a| \cdot |b|
\]

**Proof:** The replacement `x` satisfies `|x| <= 100000`, so the absolute product cannot exceed `100000 * |a| * |b|`. Choosing `x` as either `100000` or `-100000` makes the product non-negative and reaches this bound. A third distinct index exists because `n >= 3`.

### Lemma 2

The pair maximizing `|a| * |b|` consists of the two largest absolute values in the array.

**Proof:** All absolute values are non-negative. Replacing either member of a pair with an unselected element having a larger absolute value cannot decrease the product. Repeating this gives the two largest absolute values.

### Theorem

The algorithm returns:

\[
100000 \cdot maxAbs1 \cdot maxAbs2
\]

By Lemma 1, this is the best product for the selected pair. By Lemma 2, the algorithm's tracked pair is optimal. Therefore, the returned value is the maximum achievable product.

---

## 13. Why We Do Not Need to Track Positive and Negative Values Separately

In the ordinary maximum product of three numbers problem, we may need to compare:
- The three largest positive values.
- The two smallest negative values and the largest positive value.

Here, one selected index can be replaced with either `+100000` or `-100000`.

We choose the sign to make the product non-negative. Therefore, only the magnitudes of the two unchanged elements matter.

This is why tracking the two largest absolute values is sufficient.

---

## 14. Edge Cases

| Input | Expected Output | Explanation |
|---|---:|---|
| `[-5, 7, 0]` | `3500000` | Replace zero with `-100000`. |
| `[-4, -2, -1, -3]` | `1200000` | Two largest magnitudes are 4 and 3. |
| `[0, 10, 0]` | `0` | Two unchanged zeros remain. |
| `[1, 2, 3]` | `600000` | Use 3 and 2, replace the third index. |
| `[-100000, -100000, -100000]` | `1000000000000000` | Use two unchanged values and replace the third. |
| `[5, 5, 5, 5]` | `2500000000` | Two largest magnitudes are both 5. |
| `[-8, 0, 7, 1]` | `5600000` | Use magnitudes 8 and 7. |
| `[0, 0, 0]` | `0` | Two unchanged zeros remain. |

---

## 15. Common Mistakes

1. **Tracking only the two largest numbers:** The largest absolute values may be negative.
2. **Ignoring negative values:** Two large negative values can produce a positive product.
3. **Trying all replacement values:** The optimal replacement has magnitude `100000`; only its sign needs to be selected.
4. **Sorting unnecessarily:** A one-pass solution is faster.
5. **Using 32-bit integer arithmetic:** The answer can reach `10^15`; use `long` in Java and `long long` in C++.
6. **Calling `abs` before widening:** Convert to `long` or `long long` before taking the absolute value.
7. **Forgetting distinct indices:** The replaced index must be different from the two unchanged selected indices. The constraint `n >= 3` guarantees this is possible.

---

## 16. Approach Comparison

| Approach | Time Complexity | Auxiliary Space | Notes |
|---|---:|---:|---|
| Sorting by Absolute Value | `O(N log N)` | Language-dependent | Simple and intuitive. |
| Single Traversal | `O(N)` | `O(1)` | Optimal approach. |

### Recommended Approach

**Approach 2 — Single Traversal (Two Largest Absolute Values)**

- No sorting.
- One pass through the array.
- Constant extra space.
- Handles positive, negative, and zero values.
- Uses the mathematical observation directly.

---

## 17. Interview Explanation

“We need to replace exactly one array element with a value between negative one hundred thousand and positive one hundred thousand, then maximize the product of three distinct indices. Since the array contains at least three elements, I can choose any two indices and use a third index for the replacement. For a fixed pair, I choose positive or negative one hundred thousand so that the product is non-negative. Thus, the best product for that pair is one hundred thousand multiplied by the absolute values of the pair. I only need the two largest absolute values. I maintain them in one traversal, which gives O(N) time and O(1) auxiliary space.”

---

## 18. Final Takeaways

- The replacement range is symmetric around zero.
- Use the maximum allowed replacement magnitude: `100000`.
- Choose its sign to make the final product non-negative.
- Select the two unchanged elements with the largest absolute values.
- Sorting is unnecessary.
- Use 64-bit arithmetic because the answer can reach `10^15`.

---

## 19. References

- [LeetCode 3732 — Maximum Product of Three Elements After One Replacement](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/)
- [Greedy](https://leetcode.com/tag/greedy/)
- [Array](https://leetcode.com/tag/array/)
- [Math](https://leetcode.com/tag/math/)

---

**Final Recommendation:** Approach 2 — Single Traversal.

\[
\boxed{Answer = 100000 \times maxAbs1 \times maxAbs2}
\]

**Complexity:** `O(N)` time and `O(1)` auxiliary space.
