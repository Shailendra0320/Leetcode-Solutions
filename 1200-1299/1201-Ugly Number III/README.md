# 1201. Ugly Number III — Binary Search & Inclusion-Exclusion Principle

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Shailendra0320-blue?logo=google-chrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Problem Link

[**1201. Ugly Number III — LeetCode**](https://leetcode.com/problems/ugly-number-iii/)

**Difficulty:** Medium  
**Topics:** Math, Binary Search, Number Theory, GCD, LCM, Inclusion-Exclusion Principle

---

## 1. Problem Statement

An ugly number in this problem is a positive integer divisible by at least one of the given integers `a`, `b`, or `c`.

Given four integers `n`, `a`, `b`, and `c`, return the `n`-th ugly number.

A number is counted only once even if it is divisible by two or all three divisors.

**Important:** This is not the traditional definition of ugly numbers based on prime factors `2`, `3`, and `5`. Here, divisibility by any of the supplied values is what matters.

---

## 2. Examples

### Example 1

**Input**
```text
n = 3, a = 2, b = 3, c = 5
```

**Output**
```text
4
```

**Explanation:** The ugly numbers begin as `2, 3, 4, 5, 6, 8, 9, 10, ...`. The third is `4`.

### Example 2

**Input**
```text
n = 4, a = 2, b = 3, c = 4
```

**Output**
```text
6
```

**Explanation:** The ugly numbers begin as `2, 3, 4, 6, 8, 9, 10, 12, ...`. The fourth is `6`.

### Example 3

**Input**
```text
n = 5, a = 2, b = 11, c = 13
```

**Output**
```text
10
```

**Explanation:** The first five ugly numbers are `2, 4, 6, 8, 10`.

---

## 3. Constraints

```text
1 <= n, a, b, c <= 10^9
1 <= a * b * c <= 10^18
The answer is guaranteed to be in [1, 2 * 10^9].
```

**Why these constraints matter:**
- `n` can be as large as one billion, so generating numbers one by one is too slow.
- LCM calculations can be much larger than a 32-bit integer.
- Use `long` in Java and `long long` in C++ for intermediate calculations.
- The guaranteed answer range gives us a safe binary-search interval.

---

## 4. Key Observations

1. An ugly number is divisible by `a`, `b`, or `c`.
2. We need the `n`-th such number in increasing order.
3. Generating each qualifying number individually is too slow for `n <= 10^9`.
4. Instead, count how many ugly numbers are less than or equal to a candidate `x`.
5. This count is non-decreasing as `x` increases.
6. A non-decreasing counting function allows binary search on the answer.
7. Inclusion-exclusion is necessary because multiples common to two or three divisors must not be counted more than once.
8. GCD and LCM let us count intersections efficiently.

---

## 5. Mathematical Foundation

### 5.1 Count Multiples of One Divisor

The number of positive integers in `[1, x]` divisible by `a` is:

\[
\left\lfloor \frac{x}{a} \right\rfloor
\]

For example, for `x = 20` and `a = 4`, the multiples are `4, 8, 12, 16, 20`, so the count is:

\[
\left\lfloor \frac{20}{4} \right\rfloor = 5
\]

### 5.2 Least Common Multiple

A number divisible by both `a` and `b` must be a multiple of `lcm(a,b)`.

\[
lcm(a,b)=\frac{a}{gcd(a,b)}\times b
\]

Therefore, the number of values up to `x` divisible by both `a` and `b` is:

\[
\left\lfloor\frac{x}{lcm(a,b)}\right\rfloor
\]

Divide by the GCD before multiplying to reduce the risk of intermediate overflow.

For three divisors:

\[
lcm(a,b,c)=lcm(lcm(a,b),c)
\]

### 5.3 Inclusion-Exclusion Principle

Let:
- `A` be the set of multiples of `a` up to `x`.
- `B` be the set of multiples of `b` up to `x`.
- `C` be the set of multiples of `c` up to `x`.

Adding the sizes of all three sets counts common elements more than once. The inclusion-exclusion principle corrects this:

\[
|A\cup B\cup C|=
|A|+|B|+|C|
-|A\cap B|-|A\cap C|-|B\cap C|
+|A\cap B\cap C|
\]

Substitute the multiple counts:

\[
\boxed{
\begin{aligned}
count(x)={}&
\left\lfloor\frac{x}{a}\right\rfloor+
\left\lfloor\frac{x}{b}\right\rfloor+
\left\lfloor\frac{x}{c}\right\rfloor\\
&-\left\lfloor\frac{x}{lcm(a,b)}\right\rfloor
-\left\lfloor\frac{x}{lcm(a,c)}\right\rfloor\\
&-\left\lfloor\frac{x}{lcm(b,c)}\right\rfloor
+\left\lfloor\frac{x}{lcm(a,b,c)}\right\rfloor
\end{aligned}
}
\]

This counts every qualifying integer exactly once.

### 5.4 Why Add the Triple Intersection?

A number divisible by all three divisors:
- Is added three times by the individual counts.
- Is subtracted three times by the pairwise intersections.

Its contribution is then zero. But it should be counted once, so add the triple intersection:

\[
3-3+1=1
\]

---

## 6. Approach 1 — Brute Force Enumeration

### Intuition

Check positive integers in increasing order. If a number is divisible by at least one of `a`, `b`, or `c`, increment the ugly-number counter. Return the current number when the counter reaches `n`.

This is the most straightforward approach and helps understand the definition, but it is too slow for the maximum constraints.

### Algorithm

```text
number = 1
count = 0

while true:
    if number % a == 0 OR number % b == 0 OR number % c == 0:
        count++

        if count == n:
            return number

    number++
```

### Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Set number = 1 and count = 0]
    B --> C{Divisible by a, b, or c?}
    C -- No --> G[Increment number]
    C -- Yes --> D[Increment ugly count]
    D --> E{count equals n?}
    E -- Yes --> F[Return current number]
    E -- No --> G
    G --> C
```

### Java — Approach 1

```java
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long number = 1;
        int count = 0;

        while (true) {
            if (number % a == 0 ||
                number % b == 0 ||
                number % c == 0) {

                count++;

                if (count == n) {
                    return (int) number;
                }
            }

            number++;
        }
    }
}
```

### C++ — Approach 1

```cpp
class Solution {
public:
    int nthUglyNumber(int n, int a, int b, int c) {
        long long number = 1;
        int count = 0;

        while (true) {
            if (number % a == 0 ||
                number % b == 0 ||
                number % c == 0) {

                count++;

                if (count == n) {
                    return (int)number;
                }
            }

            number++;
        }
    }
};
```

### Python — Approach 1

```python
class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        number = 1
        count = 0

        while True:
            if number % a == 0 or number % b == 0 or number % c == 0:
                count += 1

                if count == n:
                    return number

            number += 1
```

### Complexity Analysis

Let `U` be the answer.

| Complexity | Value | Explanation |
|---|---:|---|
| Time | `O(U)` | Every integer from 1 through the answer may be checked |
| Auxiliary space | `O(1)` | Only a few variables are used |

Since `U` can be as large as `2 * 10^9`, this approach will time out for large inputs.

---

## 7. Approach 2 — Binary Search + Inclusion-Exclusion

<badge color="success">Recommended</badge>

### Intuition

Instead of generating ugly numbers, find the smallest integer `x` for which at least `n` ugly numbers are less than or equal to `x`.

Define:

\[
count(x)=\text{number of ugly numbers in }[1,x]
\]

The answer is the smallest `x` satisfying:

\[
count(x)\ge n
\]

The count is monotonic:
- If `count(mid) < n`, `mid` is too small, so search right.
- If `count(mid) >= n`, `mid` may be the answer, so search left.

Use inclusion-exclusion to evaluate `count(mid)` in constant time.

### Step 1 — Precompute LCM Values

Calculate:

\[
ab=lcm(a,b),\quad ac=lcm(a,c),\quad bc=lcm(b,c)
\]

\[
abc=lcm(ab,c)
\]

Use:

\[
lcm(x,y)=\frac{x}{gcd(x,y)}\times y
\]

### Step 2 — Count Ugly Numbers Up to `mid`

\[
\begin{aligned}
count(mid)={}&mid/a+mid/b+mid/c\\
&-mid/ab-mid/ac-mid/bc+mid/abc
\end{aligned}
\]

All divisions are integer divisions.

### Step 3 — Binary Search

The answer is guaranteed to be in `[1, 2 * 10^9]`.

```text
low = 1
high = 2 * 10^9

while low < high:
    mid = low + (high - low) / 2

    if count(mid) >= n:
        high = mid
    else:
        low = mid + 1

return low
```

When `count(mid) >= n`, keep `mid` in the search interval because it may be the first valid value.

### Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Compute pairwise and triple LCM]
    B --> C[Set low = 1 and high = 2 billion]
    C --> D{low less than high?}
    D -- No --> K[Return low]
    D -- Yes --> E[Calculate mid]
    E --> F[Count ugly numbers up to mid]
    F --> G{Count at least n?}
    G -- Yes --> H[Set high = mid]
    G -- No --> I[Set low = mid + 1]
    H --> D
    I --> D
    K --> L([End])
```

### Java — Approach 2

```java
class Solution {
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count =
                mid / a +
                mid / b +
                mid / c -
                mid / ab -
                mid / ac -
                mid / bc +
                mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }
}
```

### C++ — Approach 2

```cpp
class Solution {
private:
    long long gcd(long long x, long long y) {
        while (y != 0) {
            long long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    long long lcm(long long x, long long y) {
        return (x / gcd(x, y)) * y;
    }

public:
    int nthUglyNumber(int n, int a, int b, int c) {
        long long ab = lcm(a, b);
        long long ac = lcm(a, c);
        long long bc = lcm(b, c);
        long long abc = lcm(ab, c);

        long long low = 1;
        long long high = 2'000'000'000LL;

        while (low < high) {
            long long mid = low + (high - low) / 2;

            long long count =
                mid / a +
                mid / b +
                mid / c -
                mid / ab -
                mid / ac -
                mid / bc +
                mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int)low;
    }
};
```

### Python — Approach 2

```python
class Solution:
    def gcd(self, x: int, y: int) -> int:
        while y:
            x, y = y, x % y
        return x

    def lcm(self, x: int, y: int) -> int:
        return (x // self.gcd(x, y)) * y

    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        ab = self.lcm(a, b)
        ac = self.lcm(a, c)
        bc = self.lcm(b, c)
        abc = self.lcm(ab, c)

        low = 1
        high = 2 * 10**9

        while low < high:
            mid = low + (high - low) // 2

            count = (
                mid // a +
                mid // b +
                mid // c -
                mid // ab -
                mid // ac -
                mid // bc +
                mid // abc
            )

            if count >= n:
                high = mid
            else:
                low = mid + 1

        return low
```

### Complexity Analysis

Let `R = 2 * 10^9` and `M = max(a,b,c)`.

| Operation | Time Complexity |
|---|---:|
| One GCD calculation | `O(log M)` |
| LCM preprocessing | `O(log M)` |
| One inclusion-exclusion count | `O(1)` |
| Binary search | `O(log R)` |
| Auxiliary space | `O(1)` |

**Overall time:**

\[
O(\log R+\log M)
\]

**Auxiliary space:**

\[
O(1)
\]

Binary search needs at most about 31 iterations because the search range is at most two billion.

---

## 8. Detailed Dry Run

Consider:

```text
n = 3
a = 2
b = 3
c = 5
```

### Step 1 — Calculate LCM Values

\[
lcm(2,3)=6
\]

\[
lcm(2,5)=10
\]

\[
lcm(3,5)=15
\]

\[
lcm(2,3,5)=30
\]

### Step 2 — Build the Counting Formula

\[
count(x)=
\lfloor x/2\rfloor+
\lfloor x/3\rfloor+
\lfloor x/5\rfloor-
\lfloor x/6\rfloor-
\lfloor x/10\rfloor-
\lfloor x/15\rfloor+
\lfloor x/30\rfloor
\]

### Step 3 — Evaluate Around the Answer

| `x` | Calculation | `count(x)` | Is count at least 3? |
|---:|---|---:|---|
| 1 | `0+0+0-0-0-0+0` | 0 | No |
| 2 | `1+0+0-0-0-0+0` | 1 | No |
| 3 | `1+1+0-0-0-0+0` | 2 | No |
| 4 | `2+1+0-0-0-0+0` | 3 | Yes |
| 5 | `2+1+1-0-0-0+0` | 4 | Yes |
| 6 | `3+2+1-1-0-0+0` | 5 | Yes |

The first value with at least three ugly numbers up to it is `4`.

\[
\boxed{answer=4}
\]

### Binary Search Boundary Pattern

```text
x:       1  2  3  4  5  6  7  ...
valid:   F  F  F  T  T  T  T  ...
                    ^
                First true
```

Binary search finds this first true position.

---

## 9. Why Binary Search Works

Define the predicate:

\[
valid(x)=[count(x)\ge n]
\]

If `valid(x)` is false, there are fewer than `n` ugly numbers up to `x`. Every smaller value is also invalid.

If `valid(x)` is true, there are at least `n` ugly numbers up to `x`. Every larger value is also valid.

Therefore, the predicate has this monotonic structure:

```text
false false false false true true true true ...
                         ^
                    First true
```

The answer is the first true position, which is exactly what lower-bound binary search finds.

---

## 10. Correctness Proof

### Lemma 1 — The counting formula counts every ugly number exactly once

The individual terms count multiples of `a`, `b`, and `c`. The pairwise LCM terms subtract values counted in two sets. The triple LCM term adds back values removed by all three pairwise subtractions.

By inclusion-exclusion, every number divisible by at least one divisor contributes exactly once.

Thus, `count(x)` is the exact number of ugly numbers in `[1,x]`.

### Lemma 2 — The counting function is non-decreasing

If `x1 <= x2`, every ugly number in `[1,x1]` is also in `[1,x2]`.

Increasing the upper bound cannot remove an already counted number. Hence:

\[
x_1\le x_2\implies count(x_1)\le count(x_2)
\]

### Lemma 3 — Binary search finds the smallest valid candidate

By Lemma 1, `count(x) >= n` means at least `n` ugly numbers are no greater than `x`.

By Lemma 2, once this condition becomes true, it remains true for every larger value.

The binary search maintains the boundary of the first value satisfying this condition and returns that first valid value.

### Theorem

The smallest integer `x` for which at least `n` ugly numbers are less than or equal to `x` is the `n`-th ugly number. By Lemmas 1–3, the algorithm returns exactly this value.

Therefore, the optimized algorithm is correct.

---

## 11. Edge Cases

| Case | Input | Expected output | Explanation |
|---|---|---:|---|
| Smallest rank | `n=1, a=2, b=3, c=5` | 2 | Smallest qualifying positive integer |
| All divisors equal | `n=5, a=2, b=2, c=2` | 10 | Duplicate sets must not duplicate the count |
| One divisor is a multiple of another | `n=4, a=2, b=4, c=8` | 8 | Multiples of 4 and 8 are already multiples of 2 |
| Pairwise coprime values | `n=3, a=2, b=3, c=5` | 4 | Inclusion-exclusion handles overlaps |
| Large rank | `n=10^9` | Depends on divisors | Binary search avoids enumeration |
| Large divisors | Divisors near `10^9` | Depends on inputs | 64-bit LCM calculations are important |
| Answer at upper boundary | Answer `2 * 10^9` | `2 * 10^9` | Upper bound is included |

---

## 12. Common Mistakes

1. **Adding the three multiple counts without removing duplicates.**  
   This overcounts numbers divisible by more than one divisor. Use inclusion-exclusion.

2. **Forgetting the triple intersection.**  
   Add `x / lcm(a,b,c)` after subtracting the three pairwise intersections.

3. **Using multiplication directly for LCM.**  
   `a * b` may overflow. Use `(a / gcd(a,b)) * b`.

4. **Using 32-bit integers for intermediate LCM values.**  
   Use `long` in Java and `long long` in C++.

5. **Moving the lower boundary when the midpoint is already valid.**  
   If `count(mid) >= n`, set `high = mid`, not `mid - 1`. The midpoint may be the answer.

6. **Searching for any valid value instead of the first valid value.**  
   The `n`-th ugly number is the smallest value with `count(x) >= n`.

7. **Using a search range that does not include the answer.**  
   Use the guaranteed range `[1, 2 * 10^9]`.

8. **Treating this as the traditional Ugly Number problem.**  
   The definition here is divisibility by the supplied `a`, `b`, or `c`.

---

## 13. Why Not Generate the Sequence?

A direct solution may inspect every integer until the `n`-th qualifying value is reached. Its time complexity depends on the answer and can approach two billion iterations.

The optimized solution asks a different question:

> How many qualifying integers are at most this candidate?

Inclusion-exclusion answers this in constant time. Binary search needs only about 31 candidate checks over the allowed range.

---

## 14. Approach Comparison

| Feature | Brute Force Enumeration | Binary Search + Inclusion-Exclusion |
|---|---|---|
| Main idea | Check every positive integer | Count qualifying values up to a candidate |
| Time | `O(U)` | `O(log U + log M)` |
| Auxiliary space | `O(1)` | `O(1)` |
| Handles maximum constraints | No | Yes |
| Implementation | Easy | Moderate |
| Recommended | No | Yes |

**Best approach:** Binary Search + Inclusion-Exclusion. It avoids sequence generation and counts overlaps correctly using LCM.

---

## 15. Interview Explanation

"I need the n-th positive integer divisible by at least one of a, b, or c. Generating the sequence is too slow because n can be as large as one billion. Instead, I binary-search the answer. For each midpoint, I count how many valid integers are at most that midpoint. I calculate this count using inclusion-exclusion: add multiples of each divisor, subtract multiples of pairwise LCMs, and add the multiple of the triple LCM. Since the count is non-decreasing, I find the smallest midpoint whose count is at least n. I use 64-bit arithmetic for the LCM calculations."

---

## 16. Key Takeaways

- Binary search can be performed over an answer range, not only an array.
- A monotonic counting function is a strong signal for binary search.
- Inclusion-exclusion prevents duplicate counting across overlapping sets.
- LCM converts common-divisibility conditions into a single divisibility condition.
- Calculate LCM as `(x / gcd(x, y)) * y`.
- Use 64-bit integers for intermediate calculations.
- Lower-bound binary search finds the first candidate satisfying `count(x) >= n`.
- The optimized algorithm uses constant auxiliary space.

---

## 17. Complexity Summary

Let `U = 2 * 10^9` be the maximum answer and `M = max(a,b,c)`.

| Approach | Time Complexity | Auxiliary Space |
|---|---:|---:|
| Brute Force | `O(U)` | `O(1)` |
| Binary Search + Inclusion-Exclusion | `O(log U + log M)` | `O(1)` |

---

## 18. Repository Structure

```text
C:\Leetcode_Solutions
└── 1200-1299
    └── 1201-Ugly Number III
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```

---

## 19. VS Code Commands

```powershell
cd C:\Leetcode_Solutions

mkdir "1200-1299"
cd "1200-1299"

mkdir "1201-Ugly Number III"
cd "1201-Ugly Number III"

ni README.md
ni Solution.java
ni Solution.cpp
ni Solution.py

code .
```

---

## 20. GitHub Upload Commands

```powershell
cd C:\Leetcode_Solutions

git status

git add "1200-1299/1201-Ugly Number III"

git status

git commit -m "Add solutions for LeetCode 1201"

git push origin main
```

---

## 21. Final Summary

**Recommended solution:** Binary Search + Inclusion-Exclusion Principle.

Count all integers up to `mid` divisible by at least one of `a`, `b`, or `c`. Inclusion-exclusion ensures that common multiples are counted once. Binary search finds the smallest value whose count reaches `n`.

- **Time Complexity:** `O(log U + log M)`
- **Auxiliary Space:** `O(1)`
- **Core Concepts:** Binary Search, Number Theory, GCD, LCM, Inclusion-Exclusion
