<div align="center">

# 319. Bulb Switcher

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange)
![Topic](https://img.shields.io/badge/Topic-Math-blue)
![Complexity](https://img.shields.io/badge/Time-O(√n)-success)

**A mathematical problem about toggling, divisors, parity, and perfect squares.**

</div>

---

## Table of Contents

- [Problem Overview](#problem-overview)
- [Problem Statement](#problem-statement)
- [Examples](#examples)
- [Constraints](#constraints)
- [Understanding the Problem](#understanding-the-problem)
- [Important Observations](#important-observations)
- [The Key Mathematical Insight](#the-key-mathematical-insight)
- [Why Perfect Squares Stay On](#why-perfect-squares-stay-on)
- [Deriving the Formula](#deriving-the-formula)
- [Approach 1: Direct Simulation](#approach-1-direct-simulation)
- [Approach 2: Divisor Counting](#approach-2-divisor-counting)
- [Approach 3: Perfect Square Counting](#approach-3-perfect-square-counting)
- [Approach 4: Binary Search for the Square Root](#approach-4-binary-search-for-the-square-root)
- [Dry Run](#dry-run)
- [Visual Walkthrough](#visual-walkthrough)
- [Mathematical Proof](#mathematical-proof)
- [Correctness Proof](#correctness-proof)
- [Java Solutions](#java-solutions)
- [C++ Solutions](#c-solutions)
- [Python Solutions](#python-solutions)
- [Complexity Comparison](#complexity-comparison)
- [Edge Cases](#edge-cases)
- [Common Mistakes](#common-mistakes)
- [Why the Answer Is Floor of Square Root](#why-the-answer-is-floor-of-square-root)
- [Alternative Mathematical Perspectives](#alternative-mathematical-perspectives)
- [Interview Explanation](#interview-explanation)
- [Frequently Asked Questions](#frequently-asked-questions)
- [Key Takeaways](#key-takeaways)

---

## Problem Overview

| Property | Description |
|---|---|
| Problem Number | 319 |
| Problem Name | Bulb Switcher |
| Platform | LeetCode |
| Difficulty | Medium |
| Main Topics | Math, Number Theory, Simulation |
| Core Concept | Divisor parity |
| Key Observation | Only perfect-square positions remain on |
| Optimal Time Complexity | `O(√n)` |
| Optimal Auxiliary Space | `O(1)` |

The problem describes a row of bulbs. Initially, every bulb is turned off. We perform a sequence of rounds, and in each round we toggle selected bulbs.

A toggle changes a bulb's state:

- OFF becomes ON.
- ON becomes OFF.

The selection rule is based on the round number. In round `i`, every bulb whose position is divisible by `i` is toggled.

After all `n` rounds, we need to determine how many bulbs remain turned on.

At first glance, this looks like a simulation problem. However, directly toggling every affected bulb is unnecessary. The final state of a bulb can be determined entirely by the number of its positive divisors.

The central result is:

\[
\boxed{\text{Answer}=\lfloor\sqrt{n}\rfloor}
\]

This README develops that result from the simulation, explains the divisor-counting argument, and presents several implementations.

---

## Problem Statement

There are `n` bulbs that are initially off.

All bulbs are initially OFF. For each round from `1` to `n`, you toggle every bulb whose number is divisible by the round number.

More precisely:

- In round `1`, toggle every bulb.
- In round `2`, toggle every second bulb.
- In round `3`, toggle every third bulb.
- Continue this process through round `n`.

A bulb is toggled if its position is a multiple of the current round number.

Return the number of bulbs that are on after all `n` rounds.

> **Important interpretation:** All bulbs start OFF, exactly as in the standard LeetCode formulation. Each bulb is toggled once for every positive divisor of its position.

---

## Examples

### Example 1

**Input:**

```text
n = 3
```

**Output:**

```text
1
```

**Explanation:**

There are three bulbs, and all are initially off.

| Round | Bulbs toggled | State after round |
|---|---|---|
| Initial | — | OFF OFF OFF |
| 1 | 1, 2, 3 | ON ON ON |
| 2 | 2 | ON OFF ON |
| 3 | 3 | ON OFF OFF |

Only bulb `1` remains ON.

**Output:** `1`

### Example 2

**Input:**

```text
n = 0
```

**Output:**

```text
0
```

**Explanation:**

There are no bulbs, so no bulb can remain on.

### Example 3

**Input:**

```text
n = 1
```

**Output:**

```text
1
```

**Explanation:**

There is one bulb. Its only positive divisor is `1`, so it is toggled once and ends in the ON state under the all-off formulation.

---

## Constraints

The problem uses a non-negative integer `n`, representing the number of bulbs.

The solution must handle the largest allowed input efficiently. A simulation that processes all divisors or all rounds can be too slow for large values.

The optimal solution uses constant extra space and computes an integer square root.

---

## Understanding the Problem

Imagine that every bulb has a position:

```text
Position:  1  2  3  4  5  6  7  8  9  10
Bulb:      ○  ○  ○  ○  ○  ○  ○  ○  ○   ○
```

For a bulb at position `x`, the rounds that affect it are exactly the positive integers that divide `x`.

For example, consider bulb `6`.

The positive divisors of `6` are:

```text
1, 2, 3, 6
```

Therefore, bulb `6` is toggled four times.

Since four is even, it returns to its initial state.

Now consider bulb `9`.

Its positive divisors are:

```text
1, 3, 9
```

It is toggled three times.

Since three is odd, its final state is the opposite of its initial state.

The important question is therefore not how many rounds exist, but how many divisors each bulb position has.

---

## Important Observations

### Observation 1: A bulb is toggled once per divisor

A bulb at position `x` is affected in round `k` if and only if:

\[
x \bmod k=0
\]

That condition means `k` is a positive divisor of `x`.

Thus:

\[
\text{Number of toggles of bulb }x
=
\text{Number of positive divisors of }x
\]

### Observation 2: Even toggles cancel out

Every pair of toggles restores the previous state:

```text
OFF -> ON -> OFF
```

Consequently:

- An even number of toggles leaves a bulb in its initial state.
- An odd number of toggles changes its initial state.

Under the standard all-off interpretation, a bulb is ON exactly when its divisor count is odd.

### Observation 3: Divisors normally form pairs

For a positive integer `x`, divisors can usually be paired:

\[
(d,\frac{x}{d})
\]

For example, the divisors of `12` are:

```text
1 and 12
2 and 6
3 and 4
```

Every divisor has a matching complementary divisor.

Therefore, the number of divisors is usually even.

### Observation 4: Perfect squares have one unpaired divisor

For a perfect square, one divisor pair contains the same number twice.

For example:

\[
9=3\times3
\]

The divisor `3` pairs with itself. It is counted only once.

The divisors of `9` are:

```text
1, 3, 9
```

There are three divisors, an odd number.

This is the only situation in which a positive integer has an odd number of positive divisors.

### Observation 5: The answer is a count of perfect squares

The bulb positions that remain ON are:

```text
1, 4, 9, 16, 25, 36, ...
```

These are exactly the perfect squares not exceeding `n`.

The number of such positions is:

\[
1^2,2^2,3^2,\ldots,\lfloor\sqrt n\rfloor^2
\]

Hence:

\[
\boxed{\text{Answer}=\lfloor\sqrt n\rfloor}
\]

---

## The Key Mathematical Insight

The key is to connect three facts:

1. A bulb at position `x` is toggled once for each divisor of `x`.
2. A bulb's state changes only if it is toggled an odd number of times.
3. Only perfect squares have an odd number of positive divisors.

Therefore, count the perfect squares less than or equal to `n`.

If:

\[
k^2\le n
\]

then:

\[
k\le\sqrt n
\]

The valid positive integer values of `k` are:

\[
1,2,\ldots,\lfloor\sqrt n\rfloor
\]

There are exactly \(\lfloor\sqrt n\rfloor\) such values.

So:

\[
\boxed{\text{bulbSwitch}(n)=\lfloor\sqrt n\rfloor}
\]

---

## Why Perfect Squares Stay On

Consider a number that is not a perfect square.

Its divisors form distinct pairs:

\[
(d_1,d_2),(d_3,d_4),\ldots
\]

Each pair contributes two divisors. Therefore, the total divisor count is even.

Now consider a perfect square:

\[
x=k^2
\]

Its divisors also form pairs, except for the middle divisor `k`:

\[
(k,k)
\]

That middle divisor is counted once, not twice.

Therefore, the total number of divisors is odd.

### Example: Number 12

```text
12 = 1 x 12
   = 2 x 6
   = 3 x 4
```

Divisors:

```text
1, 2, 3, 4, 6, 12
```

There are six divisors, so the divisor count is even.

### Example: Number 16

```text
16 = 1 x 16
   = 2 x 8
   = 4 x 4
```

Divisors:

```text
1, 2, 4, 8, 16
```

There are five divisors, so the divisor count is odd.

The square root `4` is the unpaired middle divisor.

---

## Deriving the Formula

Let `D(x)` denote the number of positive divisors of `x`.

A bulb is toggled `D(x)` times.

For the bulb to be ON in the all-off formulation:

\[
D(x)\bmod2=1
\]

We know:

\[
D(x)\text{ is odd}
\iff
x\text{ is a perfect square}
\]

Therefore, the number of ON bulbs is:

\[
\sum_{x=1}^{n}
\begin{cases}
1 & \text{if }x\text{ is a perfect square}\\
0 & \text{otherwise}
\end{cases}
\]

The perfect squares are:

\[
1^2,2^2,\ldots,k^2
\]

where:

\[
k^2\le n
\]

The largest valid integer `k` is:

\[
k=\lfloor\sqrt n\rfloor
\]

Thus:

\[
\boxed{\text{Answer}=\lfloor\sqrt n\rfloor}
\]

---

## Approach 1: Direct Simulation

### Idea

The most straightforward approach is to simulate every round and toggle the bulbs selected in that round.

Maintain an array where each element represents a bulb:

- `false` means OFF.
- `true` means ON.

For every round `i`, visit:

```text
i, 2*i, 3*i, ...
```

and toggle each corresponding bulb.

After all rounds, count the bulbs that are ON.

### Algorithm

1. Create an array of `n` bulbs.
2. Initialize every bulb to OFF.
3. Iterate through rounds from `1` to `n`.
4. For each round `i`, toggle positions that are multiples of `i`.
5. Count all ON bulbs.
6. Return the count.

### Pseudocode

```text
bulbSwitch(n):
    bulbs = array of n false values

    for round from 1 to n:
        for position from round to n step round:
            bulbs[position - 1] = not bulbs[position - 1]

    answer = 0

    for bulb in bulbs:
        if bulb is true:
            answer++

    return answer
```

### Complexity Analysis

The number of toggles is:

\[
n+\frac n2+\frac n3+\cdots+\frac nn
\]

This is:

\[
n\left(1+\frac12+\frac13+\cdots+\frac1n\right)
\]

The harmonic sum grows as \(O(\log n)\), so the total number of operations is:

\[
O(n\log n)
\]

The bulb array stores `n` states:

\[
O(n)\text{ space}
\]

### Complexity

| Metric | Complexity |
|---|---|
| Time | `O(n log n)` |
| Auxiliary Space | `O(n)` |

### Advantages

- Directly follows the round-by-round process.
- Easy to understand.
- Useful for small inputs and for validating the mathematical observation.

### Disadvantages

- Performs many unnecessary toggles.
- Requires an array of size `n`.
- Too slow and memory-intensive for large input values.

### Conclusion

Simulation demonstrates the process, but it does not exploit the divisor structure. We can do much better by reasoning about the number of toggles per bulb.

---

## Approach 2: Divisor Counting

### Idea

Instead of simulating every toggle, determine how many divisors each bulb position has.

For every number `x`:

1. Count its positive divisors.
2. If the divisor count is odd, the bulb remains ON in the all-off model.
3. Otherwise, it remains OFF.

A direct divisor-counting method can inspect possible divisors up to `x`, but this is still unnecessarily expensive.

A better way is to inspect divisors only up to the square root.

### Divisor Pairing

If `d` divides `x`, then:

\[
\frac{x}{d}
\]

is also a divisor.

Therefore, divisors can be counted in pairs.

For example, for `x = 18`:

```text
1 and 18
2 and 9
3 and 6
```

There are three pairs and six divisors.

For `x = 16`:

```text
1 and 16
2 and 8
4 and 4
```

The middle pair represents only one distinct divisor.

This is why perfect squares have odd divisor counts.

### Algorithm

1. Iterate through each bulb position from `1` to `n`.
2. Check whether the position is a perfect square.
3. Count it if it is.
4. Return the total.

At this point, checking every position is still `O(n)`. The direct square-root formula in the next approach removes even that loop.

### Complexity

If each number's divisors are counted individually by checking all possible divisors, the total work is much greater than necessary. Checking only up to each number's square root improves an individual divisor count, but iterating over all numbers remains too expensive for large `n`.

### Conclusion

Divisor pairing explains the mathematics. The next approach uses the same result directly.

---

## Approach 3: Perfect Square Counting

<badge color="success">Recommended</badge>

### Idea

A bulb remains ON exactly when its position is a perfect square.

Therefore, we do not need to create an array, simulate rounds, or count divisors.

We only need to find how many positive perfect squares are less than or equal to `n`.

That number is:

\[
\boxed{\lfloor\sqrt n\rfloor}
\]

### Algorithm

1. Calculate the square root of `n`.
2. Take its integer floor.
3. Return that value.

### Pseudocode

```text
bulbSwitch(n):
    return floor(sqrt(n))
```

### Example

Suppose:

```text
n = 20
```

The perfect squares not exceeding 20 are:

```text
1, 4, 9, 16
```

Their square roots are:

```text
1, 2, 3, 4
```

There are four such numbers.

\[
\lfloor\sqrt{20}\rfloor=4
\]

**Output:**

```text
4
```

### Complexity Analysis

A square-root operation is treated as constant time for the standard algorithmic analysis.

No additional data structure is required.

| Metric | Complexity |
|---|---|
| Time | `O(1)` |
| Auxiliary Space | `O(1)` |

### Advantages

- Simplest optimal mathematical solution.
- No simulation.
- No loops.
- Constant auxiliary space.
- Efficient for very large values of `n`.

### Conclusion

This is the best approach for the problem.

---

## Approach 4: Binary Search for the Square Root

### Idea

The mathematical solution requires:

\[
\lfloor\sqrt n\rfloor
\]

Most languages provide a square-root function. Another way to compute the integer square root is binary search.

We need to find the largest integer `k` satisfying:

\[
k^2\le n
\]

Because the square function is increasing for non-negative integers, binary search can find this value.

### Search Range

For non-negative `n`, the answer lies between:

```text
0 and n
```

A tighter upper bound can be used, but it is not necessary for correctness.

### Algorithm

1. Set `low = 0`.
2. Set `high = n`.
3. Initialize `answer = 0`.
4. While `low <= high`:
   - Compute `mid`.
   - If `mid * mid <= n`, save `mid` and search to the right.
   - Otherwise, search to the left.
5. Return `answer`.

### Overflow Consideration

In languages with fixed-width integers, `mid * mid` may overflow.

Use a wider integer type or compare:

\[
mid\le\frac{n}{mid}
\]

when `mid` is nonzero.

### Pseudocode

```text
integerSqrt(n):
    low = 0
    high = n
    answer = 0

    while low <= high:
        mid = low + (high - low) / 2

        if mid == 0 or mid <= n / mid:
            answer = mid
            low = mid + 1
        else:
            high = mid - 1

    return answer
```

### Complexity

| Metric | Complexity |
|---|---|
| Time | `O(log n)` |
| Auxiliary Space | `O(1)` |

### When Is This Useful?

Binary search is useful when:

- An integer square-root function is unavailable.
- Exact integer arithmetic is preferred.
- You want to avoid floating-point rounding.
- You are practicing binary search on a monotonic condition.

For this problem, the built-in square-root solution is shorter.

---

## Dry Run

Let's dry-run the optimal solution for:

```text
n = 10
```

We need to count all perfect squares not exceeding 10.

| k | k² | Is k² ≤ 10? | Count |
|---:|---:|---|---:|
| 1 | 1 | Yes | 1 |
| 2 | 4 | Yes | 2 |
| 3 | 9 | Yes | 3 |
| 4 | 16 | No | 3 |

The valid perfect squares are:

```text
1, 4, 9
```

Therefore:

\[
\lfloor\sqrt{10}\rfloor=3
\]

**Output:**

```text
3
```

### Another Dry Run: `n = 25`

| k | k² | Valid? |
|---:|---:|---|
| 1 | 1 | Yes |
| 2 | 4 | Yes |
| 3 | 9 | Yes |
| 4 | 16 | Yes |
| 5 | 25 | Yes |

There are five perfect squares.

\[
\lfloor\sqrt{25}\rfloor=5
\]

**Output:**

```text
5
```

### Another Dry Run: `n = 26`

The perfect squares are still:

```text
1, 4, 9, 16, 25
```

The next perfect square is:

```text
36
```

Since `36 > 26`, the answer remains five.

\[
\lfloor\sqrt{26}\rfloor=5
\]

**Output:**

```text
5
```

---

## Visual Walkthrough

Consider `n = 10`.

```text
Bulb positions:
 1  2  3  4  5  6  7  8  9 10

Perfect squares:
 ✓  .  .  ✓  .  .  .  .  ✓  .

Final ON positions:
 1, 4, 9

Number of ON bulbs:
 3
```

Legend:

- `✓` = perfect-square position.
- `.` = non-perfect-square position.

The positions `1`, `4`, and `9` are the only positions with an odd number of positive divisors.

---

## Mathematical Proof

We prove that a positive integer has an odd number of positive divisors if and only if it is a perfect square.

### Case 1: The Number Is Not a Perfect Square

Let `x` be a positive integer that is not a perfect square.

For every divisor `d` of `x`, there is a corresponding divisor:

\[
\frac{x}{d}
\]

Since `x` is not a perfect square, `d` and `x/d` cannot be equal.

Therefore, all divisors can be divided into distinct pairs.

Each pair contains exactly two divisors.

Thus, the total number of divisors is even.

### Case 2: The Number Is a Perfect Square

Let:

\[
x=k^2
\]

For every divisor `d` other than `k`, the complementary divisor is:

\[
\frac{x}{d}
\]

These divisors form distinct pairs.

However, when:

\[
d=k
\]

we get:

\[
\frac{x}{d}=\frac{k^2}{k}=k
\]

The divisor `k` pairs with itself.

It is counted only once.

Therefore, the total number of divisors is odd.

### Result

Combining both cases:

\[
\boxed{
\text{A positive integer has an odd number of divisors}
\iff
\text{it is a perfect square}
}
\]

Since each bulb is toggled once per divisor, the bulbs that are ON correspond exactly to perfect-square positions.

The number of perfect squares from `1` through `n` is:

\[
\boxed{\lfloor\sqrt n\rfloor}
\]

---

## Correctness Proof

We prove that the optimal algorithm returns the correct number of bulbs that remain ON.

### Lemma 1

A bulb at position `x` is toggled exactly once for every positive divisor of `x`.

**Proof:**

In round `d`, the bulb at position `x` is toggled if and only if `x` is divisible by `d`.

This is precisely the definition of `d` being a positive divisor of `x`.

Therefore, the bulb is toggled exactly as many times as `x` has positive divisors. ∎

### Lemma 2

A bulb remains ON if and only if its position is a perfect square.

**Proof:**

A bulb's state changes after an odd number of toggles and returns to its initial state after an even number of toggles.

By Lemma 1, the number of toggles equals the number of positive divisors.

A positive integer has an odd number of divisors exactly when it is a perfect square, because only a perfect square has a divisor that pairs with itself.

Therefore, the positions that remain ON in the standard all-off formulation are exactly the perfect squares. ∎

### Theorem

The algorithm returns the number of bulbs that remain ON after all rounds.

**Proof:**

By Lemma 2, the ON bulbs are located at:

\[
1^2,2^2,3^2,\ldots,k^2
\]

where:

\[
k^2\le n
\]

The largest integer satisfying this condition is:

\[
k=\lfloor\sqrt n\rfloor
\]

There are exactly `k` positive integers from `1` through `k`, and each produces one valid perfect-square position.

The algorithm returns this value.

Therefore, it returns the correct number of ON bulbs. ∎

---

## Java Solutions

### Approach 1: Direct Simulation

```java
class SolutionSimulation {

    // T.C: O(n log n)
    // S.C: O(n)

    public int bulbSwitch(int n) {
        boolean[] bulbs = new boolean[n];

        for (int round = 1; round <= n; round++) {
            for (int position = round; position <= n; position += round) {
                bulbs[position - 1] = !bulbs[position - 1];
            }
        }

        int answer = 0;

        for (boolean bulb : bulbs) {
            if (bulb) {
                answer++;
            }
        }

        return answer;
    }
}
```

### Approach 2: Perfect Square Counting

```java
class Solution {

    // T.C: O(1)
    // S.C: O(1)

    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
```

### Approach 3: Binary Search

```java
class SolutionBinarySearch {

    // T.C: O(log n)
    // S.C: O(1)

    public int bulbSwitch(int n) {
        int low = 0;
        int high = n;
        int answer = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (mid == 0 || mid <= n / mid) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return answer;
    }
}
```

### Java Notes

- The required LeetCode method is `bulbSwitch`.
- The return type is `int`.
- `Math.sqrt(n)` computes the square root as a `double`.
- Casting to `int` gives the floor for non-negative values, subject to floating-point precision.
- Binary search provides an integer-only alternative.

---

## C++ Solutions

### Approach 1: Direct Simulation

```cpp
class SolutionSimulation {
public:

    // T.C: O(n log n)
    // S.C: O(n)

    int bulbSwitch(int n) {
        vector<bool> bulbs(n, false);

        for (int round = 1; round <= n; round++) {
            for (int position = round; position <= n; position += round) {
                bulbs[position - 1] = !bulbs[position - 1];
            }
        }

        int answer = 0;

        for (bool bulb : bulbs) {
            if (bulb) {
                answer++;
            }
        }

        return answer;
    }
};
```

### Approach 2: Perfect Square Counting

```cpp
class Solution {
public:

    // T.C: O(1)
    // S.C: O(1)

    int bulbSwitch(int n) {
        return static_cast<int>(sqrt(n));
    }
};
```

### Approach 3: Binary Search

```cpp
class SolutionBinarySearch {
public:

    // T.C: O(log n)
    // S.C: O(1)

    int bulbSwitch(int n) {
        long long low = 0;
        long long high = n;
        long long answer = 0;

        while (low <= high) {
            long long mid = low + (high - low) / 2;

            if (mid == 0 || mid <= n / mid) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return static_cast<int>(answer);
    }
};
```

### C++ Notes

- Include `<bits/stdc++.h>` for a convenient collection of standard headers, or include `<cmath>` and `<vector>` individually.
- The required return type is `int`.
- `sqrt(n)` is provided by the `<cmath>` header.
- The binary-search implementation avoids multiplying `mid * mid`, preventing overflow in the comparison.

---

## Python Solutions

### Approach 1: Direct Simulation

```python
class SolutionSimulation:

    # T.C: O(n log n)
    # S.C: O(n)

    def bulbSwitch(self, n: int) -> int:
        bulbs = [False] * n

        for round_num in range(1, n + 1):
            for position in range(round_num, n + 1, round_num):
                bulbs[position - 1] = not bulbs[position - 1]

        return sum(bulbs)
```

### Approach 2: Perfect Square Counting

```python
from math import isqrt

class Solution:

    # T.C: O(1) for fixed-width integer constraints
    # S.C: O(1)

    def bulbSwitch(self, n: int) -> int:
        return isqrt(n)
```

### Approach 3: Binary Search

```python
class SolutionBinarySearch:

    # T.C: O(log n)
    # S.C: O(1)

    def bulbSwitch(self, n: int) -> int:
        low = 0
        high = n
        answer = 0

        while low <= high:
            mid = low + (high - low) // 2

            if mid == 0 or mid <= n // mid:
                answer = mid
                low = mid + 1
            else:
                high = mid - 1

        return answer
```

### Python Notes

- `math.isqrt(n)` returns the exact integer square root.
- It avoids floating-point precision issues.
- Python integers can grow arbitrarily large, but `isqrt` is still the clearest expression of the required operation.
- The LeetCode method name is `bulbSwitch`.

---

## Complexity Comparison

| Approach | Time Complexity | Space Complexity | Practical Use |
|---|---:|---:|---|
| Direct Simulation | `O(n log n)` | `O(n)` | Learning the process |
| Divisor Counting | Depends on implementation | Depends on implementation | Understanding the mathematics |
| Perfect Square Counting | `O(1)` | `O(1)` | Best solution |
| Binary Search | `O(log n)` | `O(1)` | Exact integer square root |

### Why Is Simulation `O(n log n)`?

In round `i`, we toggle:

\[
\left\lfloor\frac ni\right\rfloor
\]

bulbs.

The total number of toggles is:

\[
\sum_{i=1}^{n}\left\lfloor\frac ni\right\rfloor
\]

This is bounded by:

\[
n\sum_{i=1}^{n}\frac1i
\]

The harmonic series is:

\[
O(\log n)
\]

Therefore, simulation takes:

\[
O(n\log n)
\]

### Why Is the Optimal Solution `O(1)`?

The answer is directly given by:

\[
\lfloor\sqrt n\rfloor
\]

A single square-root calculation and a conversion to an integer are sufficient under the usual fixed-width input constraints.

---

## Edge Cases

| Input `n` | Perfect Squares | Output |
|---:|---|---:|
| 0 | None | 0 |
| 1 | 1 | 1 |
| 2 | 1 | 1 |
| 3 | 1 | 1 |
| 4 | 1, 4 | 2 |
| 8 | 1, 4 | 2 |
| 9 | 1, 4, 9 | 3 |
| 10 | 1, 4, 9 | 3 |
| 15 | 1, 4, 9 | 3 |
| 16 | 1, 4, 9, 16 | 4 |
| 24 | 1, 4, 9, 16 | 4 |
| 25 | 1, 4, 9, 16, 25 | 5 |
| 26 | 1, 4, 9, 16, 25 | 5 |
| 100 | 1 through 100 perfect squares | 10 |

### Case 1: Zero Bulbs

When `n = 0`, there are no bulbs.

\[
\lfloor\sqrt0\rfloor=0
\]

### Case 2: One Bulb

When `n = 1`, the only position is a perfect square.

\[
\lfloor\sqrt1\rfloor=1
\]

### Case 3: Just Before a Perfect Square

For `n = 15`:

\[
\lfloor\sqrt{15}\rfloor=3
\]

### Case 4: Exactly a Perfect Square

For `n = 16`:

\[
\lfloor\sqrt{16}\rfloor=4
\]

### Case 5: Just After a Perfect Square

For `n = 17`:

\[
\lfloor\sqrt{17}\rfloor=4
\]

The answer increases only when `n` reaches another perfect square.

---

## Common Mistakes

### Mistake 1: Returning `n / 2`

The answer is not half the number of bulbs.

The number of bulbs that remain ON depends on the count of perfect squares, not on a fixed fraction of `n`.

**Correct:**

```java
return (int) Math.sqrt(n);
```

### Mistake 2: Counting All Divisors Instead of Checking Their Parity

A bulb does not remain ON merely because it has divisors.

It remains ON in the all-off model only when the number of divisors is odd.

### Mistake 3: Assuming Every Number Has an Even Number of Divisors

Perfect squares are the exception.

For example:

- `12` has 6 divisors.
- `16` has 5 divisors.
- `25` has 3 divisors.

### Mistake 4: Using Floating-Point Results Without Understanding the Conversion

The mathematical answer is the floor of the square root.

In Java and C++, use an integer conversion after `sqrt`, or use integer binary search if exact integer arithmetic is desired.

In Python, prefer:

```python
from math import isqrt

return isqrt(n)
```

### Mistake 5: Multiplying Large Values in Binary Search

This comparison can overflow in fixed-width integer languages:

```cpp
if (mid * mid <= n)
```

Use a wider type or compare `mid <= n / mid` when `mid` is nonzero.

### Mistake 6: Simulating Every Round in the Final Submission

Simulation is useful for understanding, but it is not needed.

The mathematical observation reduces the solution to a single square-root calculation.

---

## Why the Answer Is Floor of Square Root

The positive perfect squares are:

\[
1,4,9,16,25,36,\ldots
\]

They can be written as:

\[
1^2,2^2,3^2,4^2,5^2,6^2,\ldots
\]

We need all values satisfying:

\[
k^2\le n
\]

Taking the square root:

\[
k\le\sqrt n
\]

Since `k` must be an integer:

\[
k\le\lfloor\sqrt n\rfloor
\]

The possible values are all positive integers from `1` to `floor(sqrt(n))`.

Their count is:

\[
\boxed{\lfloor\sqrt n\rfloor}
\]

This is a direct counting argument, not an approximation.

---

## Alternative Mathematical Perspectives

### 1. Divisor Function

Let \(\tau(x)\) represent the number of positive divisors of `x`.

Then:

\[
\text{ON}(x)
\iff
\tau(x)\equiv1\pmod2
\]

The divisor function is odd precisely at perfect squares.

### 2. Prime Factorization

Suppose:

\[
x=p_1^{a_1}p_2^{a_2}\cdots p_m^{a_m}
\]

The number of positive divisors is:

\[
\tau(x)=(a_1+1)(a_2+1)\cdots(a_m+1)
\]

This product is odd if and only if every factor \(a_i+1\) is odd.

That happens if and only if every exponent \(a_i\) is even.

A positive integer has all prime exponents even exactly when it is a perfect square.

This gives another proof of the same result.

### 3. Pairing Interpretation

Every divisor has a complementary divisor.

For non-squares, every divisor has a distinct partner.

For squares, the square root is its own partner.

This single unpaired divisor explains the odd divisor count.

---

## Interview Explanation

A concise way to explain the solution in an interview:

> Each bulb at position `i` is toggled once for every divisor of `i`, because round `d` toggles bulb `i` whenever `d` divides `i`.
>
> A bulb changes its initial state only when it is toggled an odd number of times. Divisors normally come in pairs: `d` and `i / d`.
>
> The only time a divisor pairs with itself is when `i` is a perfect square, where the middle divisor is its square root.
>
> Therefore, only perfect-square positions have an odd number of divisors and remain ON in the standard all-off formulation.
>
> The number of perfect squares up to `n` is `floor(sqrt(n))`, so the solution is one square-root operation with constant extra space.

### Interview Complexity

- **Time:** `O(1)` under the standard fixed-width integer model.
- **Space:** `O(1)`.

---

## Frequently Asked Questions

### 1. Why does a perfect square have an odd number of divisors?

Because all divisors can be paired as `d` and `n/d`, except the square root, which pairs with itself and is counted once.

### 2. Why do non-perfect squares have an even number of divisors?

Every divisor has a distinct complementary divisor. No divisor is paired with itself, so the divisors form groups of two.

### 3. Why is the answer not `sqrt(n)` without flooring?

The number of bulbs must be an integer. Only complete perfect squares not exceeding `n` are counted.

For example:

\[
\sqrt{10}\approx3.162
\]

There are only three perfect squares up to 10.

### 4. Can we solve the problem without simulation?

Yes. The divisor-parity observation gives the answer directly.

### 5. Is binary search necessary?

No. It is an alternative way to calculate the integer square root. A built-in square-root or integer-square-root function is simpler.

### 6. What is the best approach?

The perfect-square counting approach:

```java
return (int) Math.sqrt(n);
```

### 7. What is the main topic?

Mathematics, especially number theory and divisor pairing.

### 8. What is the key observation to remember?

A positive integer has an odd number of divisors if and only if it is a perfect square.

### 9. Does the answer change between consecutive squares?

No. The answer stays constant between consecutive perfect squares and increases by one when `n` reaches the next square.

For example:

| Range of `n` | Answer |
|---|---:|
| 1 to 3 | 1 |
| 4 to 8 | 2 |
| 9 to 15 | 3 |
| 16 to 24 | 4 |
| 25 to 35 | 5 |

### 10. Why is the optimal solution considered constant time?

For the usual bounded integer input, a square-root operation takes constant time in standard algorithm analysis. If counting bit operations for arbitrarily large integers, the cost of integer square root depends on the number of bits.

---

## Key Takeaways

- A bulb at position `x` is toggled once for each positive divisor of `x`.
- An even number of toggles cancels out.
- Divisors form complementary pairs.
- A perfect square has one unpaired divisor: its square root.
- Only perfect squares have an odd number of positive divisors.
- The number of perfect squares not exceeding `n` is `floor(sqrt(n))`.
- The optimal solution requires constant extra space.

### Final Formula

\[
\boxed{\text{bulbSwitch}(n)=\lfloor\sqrt n\rfloor}
\]

### Recommended Code

**Java**

```java
class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
```

**C++**

```cpp
class Solution {
public:
    int bulbSwitch(int n) {
        return static_cast<int>(sqrt(n));
    }
};
```

**Python**

```python
from math import isqrt

class Solution:
    def bulbSwitch(self, n: int) -> int:
        return isqrt(n)
```

---

<div align="center">

**The key to Bulb Switcher is not simulating toggles — it is recognizing perfect squares.**

[LeetCode Problem](https://leetcode.com/problems/bulb-switcher/) · [GitHub](https://github.com/Shailendra0320) · [Portfolio](https://shailendra0320.github.io/shailendra-portfolio/)

</div>
