# 3884. First Matching Character From Both Ends — Two Pointers, Symmetric Indexing & Linear Scan

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)
![Topic](https://img.shields.io/badge/Topic-String-blue)
![Technique](https://img.shields.io/badge/Technique-Two%20Pointers-purple)
![Time](https://img.shields.io/badge/Time-O(n)-orange)
![Space](https://img.shields.io/badge/Space-O(1)-success)

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Examples](#3-examples)
4. [Constraints](#4-constraints)
5. [Understanding the Requirement](#5-understanding-the-requirement)
6. [Important Observations](#6-important-observations)
7. [Symmetric Index Formula](#7-symmetric-index-formula)
8. [Approach 1 — Brute Force Full Linear Scan](#8-approach-1--brute-force-full-linear-scan)
9. [Approach 2 — Optimized Half Linear Scan](#9-approach-2--optimized-half-linear-scan)
10. [Approach 3 — Two Pointers](#10-approach-3--two-pointers)
11. [Approach Comparison](#11-approach-comparison)
12. [Dry Runs](#12-dry-runs)
13. [Visual Index Mapping](#13-visual-index-mapping)
14. [Pseudocode](#14-pseudocode)
15. [Flowcharts](#15-flowcharts)
16. [Correctness Proof](#16-correctness-proof)
17. [Complexity Analysis](#17-complexity-analysis)
18. [Java Solutions](#18-java-solutions)
19. [C++ Solutions](#19-c-solutions)
20. [Python Solutions](#20-python-solutions)
21. [Edge Cases](#21-edge-cases)
22. [Test Cases](#22-test-cases)
23. [Common Mistakes](#23-common-mistakes)
24. [Odd-Length String Insight](#24-odd-length-string-insight)
25. [Interview Explanation](#25-interview-explanation)
26. [Follow-Up Questions](#26-follow-up-questions)
27. [Related DSA Concepts](#27-related-dsa-concepts)
28. [Pattern Recognition](#28-pattern-recognition)
29. [Optimization Notes](#29-optimization-notes)
30. [Final Recommendation](#30-final-recommendation)
31. [Repository Structure](#31-repository-structure)
32. [VS Code Setup](#32-vs-code-setup)
33. [GitHub Upload](#33-github-upload)
34. [Key Takeaways](#34-key-takeaways)
35. [References](#35-references)

---

## 1. Problem Overview

| Field | Details |
|---|---|
| Problem Number | 3884 |
| Problem Name | First Matching Character From Both Ends |
| Platform | LeetCode |
| Difficulty | Easy |
| Primary Topic | String |
| Main Technique | Two Pointers |
| Supporting Technique | Linear Scan |
| Input | Lowercase English string |
| Output | Smallest valid index, or `-1` |
| Optimal Time | `O(n)` |
| Auxiliary Space | `O(1)` |

The problem asks us to compare characters at symmetric positions of a string.

For every index `i`, compare:

```text
s[i] == s[n - i - 1]
```

Return the smallest index where the condition is true. If no such index exists, return `-1`.

The most important observation is that the search only needs to inspect the first half of the string, including the middle character when the length is odd.

---

## 2. Problem Statement

You are given a string `s` of length `n` consisting of lowercase English letters.

Return the smallest index `i` such that:

```text
s[i] == s[n - i - 1]
```

If no such index exists, return `-1`.

### Function signatures

Java:

```java
public int firstMatchingIndex(String s)
```

C++:

```cpp
int firstMatchingIndex(string s)
```

Python:

```python
def firstMatchingIndex(self, s: str) -> int:
```

### Important interpretation

The required answer is an **index**, not the matching character.

For example, if the first matching pair occurs at index `1`, return `1`, even if the matching character is `'b'`.

---

## 3. Examples

### Example 1

```text
Input:  s = "abcacbd"
Output: 1
```

The string length is `7`.

| Index `i` | Mirrored index `n-i-1` | `s[i]` | Mirrored character | Match |
|---:|---:|---|---|---|
| 0 | 6 | a | d | No |
| 1 | 5 | b | b | Yes |

At index `1`, both compared characters are `'b'`. No smaller index satisfies the condition.

Therefore, return `1`.

### Example 2

```text
Input:  s = "abc"
Output: 1
```

| Index `i` | Mirrored index | `s[i]` | Mirrored character | Match |
|---:|---:|---|---|---|
| 0 | 2 | a | c | No |
| 1 | 1 | b | b | Yes |

At index `1`, both positions refer to the middle character.

A character always equals itself.

Therefore, return `1`.

### Example 3

```text
Input:  s = "abcdab"
Output: -1
```

| Index `i` | Mirrored index | `s[i]` | Mirrored character | Match |
|---:|---:|---|---|---|
| 0 | 5 | a | b | No |
| 1 | 4 | b | a | No |
| 2 | 3 | c | d | No |

No distinct symmetric pair matches. Therefore, return `-1`.

---

## 4. Constraints

```text
1 <= n == s.length <= 100
s consists of lowercase English letters.
```

### Constraint analysis

1. The input string is non-empty.
2. Every character is a lowercase English letter.
3. Direct character comparison is sufficient.
4. No sorting or frequency counting is required.
5. A linear scan is efficient for the maximum input size.
6. No auxiliary collection is needed.

---

## 5. Understanding the Requirement

The condition depends on positions, not on whether a character appears more than once anywhere in the string.

For a string of length `n`, compare index `i` with:

```text
n - i - 1
```

The first comparison is between the first and last characters.

The next comparison is between the second and second-last characters.

The process moves inward.

### Example

```text
s = "abcacbd"

Index:       0 1 2 3 4 5 6
Character:   a b c a c b d
Mirror:      6 5 4 3 2 1 0
```

Comparisons:

```text
s[0] == s[6]  -> 'a' == 'd' -> false
s[1] == s[5]  -> 'b' == 'b' -> true
```

Return `1` immediately.

### What the problem does not ask

- It does not ask us to reverse the string.
- It does not ask us to find the first repeated character.
- It does not ask whether the entire string is a palindrome.
- It does not ask us to return the matching character.
- It does not ask us to count matching pairs.
- It does not ask us to modify the input.

Only symmetric positions are compared.

---

## 6. Important Observations

### Observation 1 — Check the smallest index first

The question asks for the smallest valid index.

Therefore, process indices in this order:

```text
0, 1, 2, 3, ...
```

### Observation 2 — Every index has a mirrored position

The mirrored position is:

```text
mirror = n - i - 1
```

For `n = 7`:

| `i` | `n-i-1` |
|---:|---:|
| 0 | 6 |
| 1 | 5 |
| 2 | 4 |
| 3 | 3 |
| 4 | 2 |
| 5 | 1 |
| 6 | 0 |

### Observation 3 — Comparisons repeat after the middle

For an even-length string, after comparing all distinct pairs, the same pairs appear in reverse order.

For an odd-length string, the middle position compares with itself.

Therefore, scanning beyond the middle is unnecessary.

### Observation 4 — The middle of an odd-length string always matches

If `n` is odd, the middle index is:

```text
i = n / 2
```

At this index:

```text
n - i - 1 = i
```

Thus:

```text
s[i] == s[i]
```

This is always true.

### Observation 5 — An even-length string may have no answer

An even-length string has no single middle character.

If every symmetric pair contains different characters, return `-1`.

### Observation 6 — Return immediately

Once a match is found, no later index can be a smaller valid index.

Returning immediately is both correct and efficient.

---

## 7. Symmetric Index Formula

The central formula is:

```text
mirrorIndex = n - i - 1
```

### Why subtract one?

String indices start at zero.

For a string of length `n`, the last valid index is `n - 1`.

Therefore, the mirrored position is:

```text
(n - 1) - i
```

which is equivalent to:

```text
n - i - 1
```

### Example with length 8

```text
String:       a b c d e f g h
Index:        0 1 2 3 4 5 6 7
Mirror:       7 6 5 4 3 2 1 0
```

Distinct comparisons:

```text
0 <-> 7
1 <-> 6
2 <-> 5
3 <-> 4
```

### Example with length 7

```text
String:       a b c d e f g
Index:        0 1 2 3 4 5 6
Mirror:       6 5 4 3 2 1 0
```

Distinct comparisons:

```text
0 <-> 6
1 <-> 5
2 <-> 4
3 <-> 3
```

The final comparison is the middle character with itself.

### Formula verification

For every index `i`, let:

```text
mirror = n - i - 1
```

The mirror of `mirror` is:

```text
n - mirror - 1
= n - (n - i - 1) - 1
= i
```

Therefore, the mapping is symmetric. Checking the second half only repeats pairs from the first half.

---

## 8. Approach 1 — Brute Force Full Linear Scan

### Intuition

The most direct solution follows the statement exactly.

Visit every index from left to right.

At each index:

1. Calculate the mirrored index.
2. Compare the two characters.
3. Return the current index if they match.
4. Continue otherwise.

If the complete loop finishes, return `-1`.

### Algorithm

```text
1. Store the length of the string in n.
2. Iterate i from 0 to n - 1.
3. Calculate mirror = n - i - 1.
4. If s[i] equals s[mirror], return i.
5. If no match is found, return -1.
```

### Pseudocode

```text
function firstMatchingIndex(s):
    n = length(s)

    for i = 0 to n - 1:
        mirror = n - i - 1

        if s[i] == s[mirror]:
            return i

    return -1
```

### Dry run

Input:

```text
s = "abcdab"
n = 6
```

| Iteration | `i` | Mirror | Comparison | Result |
|---:|---:|---:|---|---|
| 1 | 0 | 5 | `a == b` | False |
| 2 | 1 | 4 | `b == a` | False |
| 3 | 2 | 3 | `c == d` | False |
| 4 | 3 | 2 | `d == c` | False |
| 5 | 4 | 1 | `a == b` | False |
| 6 | 5 | 0 | `b == a` | False |

No pair matches.

Output:

```text
-1
```

### Complexity

- Time Complexity: `O(n)` — at most `n` character comparisons.
- Auxiliary Space Complexity: `O(1)` — only a few variables are used.

### Advantages

- Very easy to understand.
- Follows the problem statement directly.
- Uses no additional data structures.
- Naturally returns the smallest valid index.

### Limitation

After reaching the middle, comparisons repeat in reverse order.

This work is unnecessary.

---

## 9. Approach 2 — Optimized Half Linear Scan

### Intuition

The full scan performs duplicate comparisons.

We only need to inspect the first half of the string, including the middle when the length is odd.

The number of indices to inspect is:

```text
(n + 1) / 2
```

With integer division, the loop condition is:

```text
i < (n + 1) / 2
```

This handles both even and odd lengths.

### Why does this work?

For an even-length string, every index in the second half maps to a pair already checked in the first half.

For an odd-length string, the middle index compares with itself, so it must be included.

The expression `(n + 1) / 2` includes exactly the required indices.

### Algorithm

```text
1. Calculate n.
2. Iterate i while i < (n + 1) / 2.
3. Compare s[i] with s[n - i - 1].
4. Return i if they match.
5. Return -1 if the loop finishes.
```

### Pseudocode

```text
function firstMatchingIndex(s):
    n = length(s)

    for i = 0 to (n + 1) / 2 - 1:
        if s[i] == s[n - i - 1]:
            return i

    return -1
```

### Dry run — Even length

Input:

```text
s = "abcdab"
n = 6
```

Number of comparisons:

```text
(n + 1) / 2
= 7 / 2
= 3
```

| `i` | Mirror index | Comparison | Result |
|---:|---:|---|---|
| 0 | 5 | `a == b` | False |
| 1 | 4 | `b == a` | False |
| 2 | 3 | `c == d` | False |

The loop ends.

Output:

```text
-1
```

### Dry run — Odd length

Input:

```text
s = "abc"
n = 3
```

Number of comparisons:

```text
(n + 1) / 2
= 4 / 2
= 2
```

| `i` | Mirror index | Comparison | Result |
|---:|---:|---|---|
| 0 | 2 | `a == c` | False |
| 1 | 1 | `b == b` | True |

Return:

```text
1
```

### Complexity

- Time Complexity: `O(n)` — at most `ceil(n / 2)` comparisons.
- Auxiliary Space Complexity: `O(1)` — constant extra variables.

### Advantages

- Avoids repeated comparisons.
- Handles even and odd lengths with one loop condition.
- Preserves increasing index order.
- Returns the smallest valid index.
- Uses constant extra space.

### Recommendation

This is the cleanest default implementation: it is concise, easy to prove correct, and checks only the distinct symmetric pairs that matter.

---

## 10. Approach 3 — Two Pointers

### Intuition

We can express the same symmetric traversal with two pointers.

Initialize:

```text
left = 0
right = n - 1
```

Compare:

```text
s[left] and s[right]
```

If they match, return `left`.

Otherwise:

```text
left++
right--
```

Continue until the pointers cross.

Use:

```text
left <= right
```

The equality case is important because it includes the middle character of an odd-length string.

### Algorithm

1. Initialize `left` to zero.
2. Initialize `right` to `n - 1`.
3. While `left <= right`:
   - If `s[left] == s[right]`, return `left`.
   - Increment `left`.
   - Decrement `right`.
4. Return `-1`.

### Pseudocode

```text
function firstMatchingIndex(s):
    left = 0
    right = length(s) - 1

    while left <= right:
        if s[left] == s[right]:
            return left

        left = left + 1
        right = right - 1

    return -1
```

### Dry run

Input:

```text
s = "abcacbd"
```

Initial state:

```text
left = 0
right = 6
```

| Step | Left | Right | Characters | Match? |
|---:|---:|---:|---|---|
| 1 | 0 | 6 | `a`, `d` | No |
| 2 | 1 | 5 | `b`, `b` | Yes |

Return:

```text
1
```

### Odd-length behavior

For:

```text
s = "abc"
```

First comparison:

```text
left = 0, right = 2
'a' != 'c'
```

Move inward:

```text
left = 1, right = 1
```

Both pointers now refer to the middle character.

The comparison succeeds.

Return:

```text
1
```

### Complexity

- Time Complexity: `O(n)` — each pointer moves inward at most `ceil(n / 2)` times.
- Auxiliary Space Complexity: `O(1)` — only two pointer variables are used.

### Important detail

Do not use only:

```text
while (left < right)
```

That condition skips the center position when the string length is odd.

Use:

```text
while (left <= right)
```

---

## 11. Approach Comparison

| Feature | Full Scan | Half Scan | Two Pointers |
|---|---|---|---|
| Main idea | Check every index | Check distinct pairs | Move inward |
| Traversal | Left to right | Left to middle | Both ends inward |
| Duplicate comparisons | Yes | No | No |
| Odd middle included | Yes | Yes | Yes |
| Time | `O(n)` | `O(n)` | `O(n)` |
| Auxiliary space | `O(1)` | `O(1)` | `O(1)` |
| Returns smallest index | Yes | Yes | Yes |
| Recommendation | Baseline | Best default | Equally optimal |

All three approaches are asymptotically linear.

Approach 1 can perform up to `n` comparisons.

Approaches 2 and 3 perform at most `ceil(n / 2)` comparisons.

Approach 2 is compact. Approach 3 makes the two-ended traversal explicit.

---

## 12. Dry Runs

### Dry Run 1 — First pair matches

Input:

```text
s = "abccba"
```

Length:

```text
n = 6
```

First comparison:

```text
s[0] == s[5]
'a' == 'a'
```

The condition is true.

Output:

```text
0
```

### Dry Run 2 — Match at index 1

Input:

```text
s = "abcacbd"
```

| Index | Mirror | Pair | Result |
|---:|---:|---|---|
| 0 | 6 | `a`, `d` | Different |
| 1 | 5 | `b`, `b` | Equal |

Output:

```text
1
```

### Dry Run 3 — Match at the center

Input:

```text
s = "abc"
```

| Index | Mirror | Pair | Result |
|---:|---:|---|---|
| 0 | 2 | `a`, `c` | Different |
| 1 | 1 | `b`, `b` | Equal |

Output:

```text
1
```

### Dry Run 4 — No matching pair

Input:

```text
s = "abcdab"
```

| Index | Mirror | Pair | Result |
|---:|---:|---|---|
| 0 | 5 | `a`, `b` | Different |
| 1 | 4 | `b`, `a` | Different |
| 2 | 3 | `c`, `d` | Different |

Output:

```text
-1
```

### Dry Run 5 — Single character

Input:

```text
s = "x"
```

The only index is zero.

```text
s[0] == s[0]
```

Output:

```text
0
```

### Dry Run 6 — All characters equal

Input:

```text
s = "aaaaaa"
```

At index zero:

```text
s[0] == s[5]
```

Output:

```text
0
```

### Dry Run 7 — Inner pair does not match

Input:

```text
s = "abcc"
```

| Index | Mirror | Pair | Result |
|---:|---:|---|---|
| 0 | 3 | `a`, `c` | Different |
| 1 | 2 | `b`, `c` | Different |

Output:

```text
-1
```

### Dry Run 8 — Only the middle is guaranteed

Input:

```text
s = "abx"
```

| Index | Mirror | Pair | Result |
|---:|---:|---|---|
| 0 | 2 | `a`, `x` | Different |
| 1 | 1 | `b`, `b` | Equal |

Output:

```text
1
```

---

## 13. Visual Index Mapping

### Even-length string

```text
String:      a  b  c  d  e  f
Index:       0  1  2  3  4  5

Pairs:
             0 <----------> 5
                1 <------> 4
                   2 <--> 3
```

There is no single center index.

The final distinct comparison is between the two central characters.

### Odd-length string

```text
String:      a  b  c  d  e
Index:       0  1  2  3  4

Pairs:
             0 <----------> 4
                1 <------> 3
                   2 <--> 2
```

The middle character compares with itself.

### Pointer movement

```text
Initial:
L                 R
0 1 2 3 4 5 6 7 8

After one unsuccessful comparison:
  L             R
0 1 2 3 4 5 6 7 8

After two unsuccessful comparisons:
    L         R
0 1 2 3 4 5 6 7 8
```

The pointers move toward each other by one position after every unsuccessful comparison.

---

## 14. Pseudocode

### Full scan

```text
n = length(s)

for i from 0 to n - 1:
    j = n - i - 1

    if s[i] == s[j]:
        return i

return -1
```

### Half scan

```text
n = length(s)

for i from 0 to (n + 1) / 2 - 1:
    j = n - i - 1

    if s[i] == s[j]:
        return i

return -1
```

### Two pointers

```text
left = 0
right = n - 1

while left <= right:
    if s[left] == s[right]:
        return left

    left = left + 1
    right = right - 1

return -1
```

---

## 15. Flowcharts

### Approach 1 — Full Linear Scan

```mermaid
flowchart TD
    A([Start]) --> B[Read string s]
    B --> C[Set n = length of s]
    C --> D[Set i = 0]
    D --> E{i < n?}
    E -- No --> F[Return -1]
    E -- Yes --> G[Calculate j = n - i - 1]
    G --> H{s[i] == s[j]?}
    H -- Yes --> I[Return i]
    H -- No --> J[i = i + 1]
    J --> E
```

### Approach 2 — Optimized Half Scan

```mermaid
flowchart TD
    A([Start]) --> B[Read string s]
    B --> C[Calculate n]
    C --> D[Set i = 0]
    D --> E{i < (n + 1) / 2?}
    E -- No --> F[Return -1]
    E -- Yes --> G[Compare s[i] and s[n-i-1]]
    G --> H{Characters equal?}
    H -- Yes --> I[Return i]
    H -- No --> J[Increment i]
    J --> E
```

### Approach 3 — Two Pointers

```mermaid
flowchart TD
    A([Start]) --> B[Read string s]
    B --> C[Set left = 0 and right = n - 1]
    C --> D{left <= right?}
    D -- No --> E[Return -1]
    D -- Yes --> F{s[left] == s[right]?}
    F -- Yes --> G[Return left]
    F -- No --> H[Increment left]
    H --> I[Decrement right]
    I --> D
```

---

## 16. Correctness Proof

We prove that the optimized half-scan algorithm returns the smallest valid index, or `-1` if no valid index exists.

### Lemma 1 — Indices are checked in increasing order

The loop starts at zero and increments `i` by one after each unsuccessful comparison.

Therefore, every checked index is greater than the previous checked index.

### Lemma 2 — Every distinct symmetric pair is checked

For each index `i`, the algorithm compares:

```text
s[i] and s[n - i - 1]
```

The loop checks all indices from zero through the middle.

For an even-length string, these comparisons cover every distinct symmetric pair.

For an odd-length string, they also include the middle index, which compares with itself.

No distinct pair is omitted.

### Lemma 3 — No index after the middle provides a new pair

The mirrored index function is:

```text
f(i) = n - i - 1
```

For a position after the middle, its mirrored pair has already been checked from the opposite side.

Thus, scanning beyond the middle cannot discover a new symmetric pair.

### Theorem — The algorithm returns the required answer

If equality is found at index `i`, Lemma 1 guarantees that every smaller index has already been checked and failed.

Therefore, `i` is the smallest valid index.

If the loop ends without finding equality, Lemmas 2 and 3 guarantee that every distinct symmetric pair has been checked.

Therefore, no valid index exists, and returning `-1` is correct.

Hence, the algorithm is correct.

---

## 17. Complexity Analysis

Let `n` be the length of the input string.

### Approach 1

The loop can inspect all `n` positions.

```text
Time Complexity: O(n)
Space Complexity: O(1)
```

### Approach 2

The loop inspects at most:

```text
ceil(n / 2)
```

positions.

```text
Time Complexity: O(n)
Space Complexity: O(1)
```

### Approach 3

Both pointers move inward. Each pointer moves at most `ceil(n / 2)` times.

```text
Time Complexity: O(n)
Space Complexity: O(1)
```

### Why is auxiliary space constant?

Each implementation stores only a fixed number of variables:

- String length.
- Current index, or left and right pointers.
- Optional mirrored index.

No auxiliary collection grows with input size.

### Complexity summary

| Approach | Best Case | Worst Case | Auxiliary Space |
|---|---:|---:|---:|
| Full scan | `O(1)` | `O(n)` | `O(1)` |
| Half scan | `O(1)` | `O(n)` | `O(1)` |
| Two pointers | `O(1)` | `O(n)` | `O(1)` |

The optimized approaches perform at most `ceil(n / 2)` comparisons.

---

## 18. Java Solutions

### Approach 1 — Brute Force Full Linear Scan

```java
class Solution {

    // Approach-1 (Brute Force + Full Linear Scan)
    // T.C: O(n)
    // S.C: O(1)

    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int j = n - i - 1;

            if (s.charAt(i) == s.charAt(j)) {
                return i;
            }
        }

        return -1;
    }
}
```

### Approach 2 — Optimized Half Linear Scan

```java
class Solution {

    // Approach-2 (Optimized Half Linear Scan)
    // T.C: O(n)
    // S.C: O(1)

    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < (n + 1) / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
```

### Approach 3 — Two Pointers

```java
class Solution {

    // Approach-3 (Two Pointers)
    // T.C: O(n)
    // S.C: O(1)

    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left <= right) {
            if (s.charAt(left) == s.charAt(right)) {
                return left;
            }

            left++;
            right--;
        }

        return -1;
    }
}
```

### Java implementation notes

- Use `s.length()` to obtain the number of characters.
- Use `s.charAt(index)` to access a character.
- Java string indices begin at zero.
- Return an `int` because the requested result is an index.
- The input string does not need to be modified.
- Submit only one `Solution` class at a time.

---

## 19. C++ Solutions

### Approach 1 — Brute Force Full Linear Scan

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-1 (Brute Force + Full Linear Scan)
    // T.C: O(n)
    // S.C: O(1)

    int firstMatchingIndex(string s) {
        int n = s.size();

        for (int i = 0; i < n; i++) {
            int j = n - i - 1;

            if (s[i] == s[j]) {
                return i;
            }
        }

        return -1;
    }
};
```

### Approach 2 — Optimized Half Linear Scan

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-2 (Optimized Half Linear Scan)
    // T.C: O(n)
    // S.C: O(1)

    int firstMatchingIndex(string s) {
        int n = s.size();

        for (int i = 0; i < (n + 1) / 2; i++) {
            if (s[i] == s[n - i - 1]) {
                return i;
            }
        }

        return -1;
    }
};
```

### Approach 3 — Two Pointers

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-3 (Two Pointers)
    // T.C: O(n)
    // S.C: O(1)

    int firstMatchingIndex(string s) {
        int left = 0;
        int right = static_cast<int>(s.size()) - 1;

        while (left <= right) {
            if (s[left] == s[right]) {
                return left;
            }

            left++;
            right--;
        }

        return -1;
    }
};
```

### C++ implementation notes

- `s.size()` returns the string length.
- `s[i]` accesses a character in constant time.
- `right` starts at `n - 1`, the final valid index.
- The explicit cast in the two-pointer version keeps the index variable signed.
- No extra container is needed.
- Submit only one `Solution` class at a time.

---

## 20. Python Solutions

### Approach 1 — Brute Force Full Linear Scan

```python
class Solution:

    # Approach-1 (Brute Force + Full Linear Scan)
    # T.C: O(n)
    # S.C: O(1)

    def firstMatchingIndex(self, s: str) -> int:
        n = len(s)

        for i in range(n):
            j = n - i - 1

            if s[i] == s[j]:
                return i

        return -1
```

### Approach 2 — Optimized Half Linear Scan

```python
class Solution:

    # Approach-2 (Optimized Half Linear Scan)
    # T.C: O(n)
    # S.C: O(1)

    def firstMatchingIndex(self, s: str) -> int:
        n = len(s)

        for i in range((n + 1) // 2):
            if s[i] == s[n - i - 1]:
                return i

        return -1
```

### Approach 3 — Two Pointers

```python
class Solution:

    # Approach-3 (Two Pointers)
    # T.C: O(n)
    # S.C: O(1)

    def firstMatchingIndex(self, s: str) -> int:
        left = 0
        right = len(s) - 1

        while left <= right:
            if s[left] == s[right]:
                return left

            left += 1
            right -= 1

        return -1
```

### Python implementation notes

- `len(s)` gives the string length.
- Python uses zero-based indexing.
- `range((n + 1) // 2)` includes the middle index when `n` is odd.
- `//` performs integer division.
- Strings are immutable, but no modification is required.
- Only one `Solution` class should be used in a submission.

---

## 21. Edge Cases

| Case | Input | Output | Explanation |
|---|---|---:|---|
| Minimum length | `"a"` | `0` | Character compares with itself |
| Two different characters | `"ab"` | `-1` | Only pair differs |
| Two equal characters | `"aa"` | `0` | First pair matches |
| Odd length | `"abc"` | `1` | Middle matches itself |
| Even, no match | `"abcd"` | `-1` | Both pairs differ |
| First pair matches | `"abccba"` | `0` | Outer pair matches |
| Match at index one | `"abcacbd"` | `1` | Second pair matches |
| All characters equal | `"aaaa"` | `0` | Outer pair matches |
| Odd, outer pair differs | `"xyz"` | `1` | Center matches itself |
| Central pair matches | `"abcc"` | `1` | Inner pair matches |

### Additional edge-case reasoning

#### Single character

There is only one possible index, zero. The character compares with itself.

#### Two characters

There is one distinct symmetric pair. If the two characters differ, there is no valid answer.

#### Odd-length string

The center always provides a valid index, so `-1` is impossible.

#### Even-length string

There is no self-comparing center position. It is possible that every pair differs.

#### All characters equal

The first and last characters match, so the answer is zero.

---

## 22. Test Cases

| No. | Input | Expected Output | Reason |
|---:|---|---:|---|
| 1 | `"abcacbd"` | `1` | Match at index 1 |
| 2 | `"abc"` | `1` | Middle matches itself |
| 3 | `"abcdab"` | `-1` | No symmetric match |
| 4 | `"a"` | `0` | Single character |
| 5 | `"ab"` | `-1` | Only pair differs |
| 6 | `"aa"` | `0` | First pair matches |
| 7 | `"abba"` | `0` | First and last match |
| 8 | `"abcd"` | `-1` | Both pairs differ |
| 9 | `"abcc"` | `1` | Inner pair matches |
| 10 | `"aaaa"` | `0` | All characters equal |
| 11 | `"xyz"` | `1` | Middle matches itself |
| 12 | `"abcde"` | `2` | Center is a guaranteed match |
| 13 | `"abccba"` | `0` | First pair matches |
| 14 | `"abcdefg"` | `3` | Odd-length center |
| 15 | `"abca"` | `0` | First and last match |

### Test validation checklist

For every test case, verify:

1. The returned index is within the string bounds.
2. The returned index satisfies the symmetric equality.
3. Every smaller index fails the equality condition.
4. If `-1` is returned, no symmetric pair matches.
5. For odd lengths, the answer cannot be `-1`.

---

## 23. Common Mistakes

### Mistake 1 — Returning the character instead of its index

Incorrect:

```java
return s.charAt(i);
```

Correct:

```java
return i;
```

The function must return an integer index.

### Mistake 2 — Using the wrong mirrored index

Incorrect:

```text
n - i
```

Correct:

```text
n - i - 1
```

The last valid index is `n - 1`, not `n`.

### Mistake 3 — Starting from the right side

If we start from the right, we may find a valid pair but not necessarily the smallest index.

Always return the left-side index while processing from the outside inward.

### Mistake 4 — Stopping before checking the middle

Incorrect:

```java
while (left < right)
```

This skips the center when the string length is odd.

Correct:

```java
while (left <= right)
```

### Mistake 5 — Forgetting the `-1` result

If no pair matches in an even-length string, the function must return `-1`.

### Mistake 6 — Checking whether the string is a palindrome

A palindrome check asks whether every symmetric pair matches.

This problem asks for the first index at which a symmetric pair matches.

These are different requirements.

### Mistake 7 — Using a set or frequency map

Character frequencies do not determine whether mirrored positions are equal.

A direct comparison is enough.

### Mistake 8 — Sorting the string

Sorting changes the original positions and destroys the symmetric relationship.

Do not sort the input.

### Mistake 9 — Ignoring odd-length behavior

Every odd-length string has a guaranteed match at its center.

A solution that returns `-1` for an odd-length input is incorrect.

### Mistake 10 — Continuing after finding a match

Once a match is found during increasing-index traversal, return immediately.

Continuing is unnecessary and risks returning a later index.

---

## 24. Odd-Length String Insight

For odd `n`, the middle index is:

```text
mid = n / 2
```

The mirrored index is:

```text
n - mid - 1
```

For odd `n`, this is also `mid`.

Therefore:

```text
s[mid] == s[mid]
```

This is always true.

### Consequence

For every odd-length string:

```text
answer != -1
```

The answer is at most the middle index. It may be smaller if an outer symmetric pair matches earlier.

### Example

```text
s = "abcdefg"
```

Comparisons:

```text
a != g
b != f
c != e
d == d
```

Answer:

```text
3
```

---

## 25. Interview Explanation

### Short explanation

I will use a two-pointer approach. I initialize one pointer at the beginning and another at the end of the string. I compare the characters at both pointers. If they are equal, I return the left pointer because it is the smallest valid index. Otherwise, I move both pointers inward. If the pointers cross without finding a match, I return `-1`.

### Detailed explanation

The problem asks for the smallest index `i` for which the character at index `i` equals the character at index `n - i - 1`.

This means we only need to compare symmetric positions.

I start with `left = 0` and `right = n - 1`. Since the left pointer always increases, any match found is encountered in increasing index order. Therefore, the first match is guaranteed to be the smallest valid index.

After an unsuccessful comparison, I move both pointers toward the center. This avoids checking the same symmetric pair twice.

The condition `left <= right` ensures that the middle character of an odd-length string is also checked.

The algorithm takes `O(n)` time and `O(1)` auxiliary space.

### Interview complexity statement

```text
Time Complexity: O(n)
Space Complexity: O(1)
```

---

## 26. Follow-Up Questions

### Q1. Why can we stop at the middle?

After the middle, every symmetric pair would be checked again in reverse order.

### Q2. Why does an odd-length string always have an answer?

Its middle character is compared with itself.

### Q3. Can an even-length string return `-1`?

Yes. If all distinct symmetric pairs contain different characters, no valid index exists.

### Q4. Why do we return the left pointer?

The left pointer represents the current candidate index, and candidates are checked in increasing order.

### Q5. What is the maximum number of comparisons?

At most `ceil(n / 2)` for the optimized approaches.

### Q6. Does this algorithm modify the string?

No. It only reads characters.

### Q7. Is this a palindrome problem?

Not exactly. A palindrome requires every symmetric pair to match. This problem requires only the first symmetric pair that matches.

### Q8. Can we solve it using one loop?

Yes. Use the mirrored index formula and iterate from zero through the middle.

### Q9. Why is the space complexity constant?

Only a fixed number of integer variables are used.

### Q10. Which approach should be submitted?

The optimized half scan or the two-pointer approach. Both are linear time and constant extra space.

---

## 27. Related DSA Concepts

### Two Pointers

Two pointers are useful when a problem involves examining elements from opposite ends or moving inward through a sequence.

Typical applications:

- Palindrome validation.
- Reversing an array.
- Pair sum in a sorted array.
- Comparing symmetric elements.
- Removing duplicates in sorted arrays.

### String Indexing

String indexing allows constant-time access to a character at a known position.

The key operation here is:

```text
s[i]
```

### Linear Search

The algorithm checks candidate indices in increasing order and stops at the first valid one.

### Symmetry

The index transformation:

```text
i -> n - i - 1
```

maps each position to its mirror around the center.

### Early Return

Returning immediately after finding the first valid candidate avoids unnecessary work.

---

## 28. Pattern Recognition

Consider using two pointers when a problem contains phrases such as:

- From both ends.
- Symmetric positions.
- Move inward.
- First matching pair.
- Compare left and right.
- Opposite ends of a string.
- Center of a sequence.

### Recognition checklist

| Clue | Possible technique |
|---|---|
| Compare first and last | Two pointers |
| Move toward the center | Two pointers |
| Need smallest valid index | Left-to-right candidate order |
| Need only mirrored pairs | Symmetric indexing |
| Stop at first valid result | Early return |
| No extra data structure required | Constant-space scan |

---

## 29. Optimization Notes

### Avoid scanning duplicate pairs

A full scan is correct, but the second half repeats comparisons.

The half-scan optimization checks only the distinct pairs.

### Avoid unnecessary allocations

There is no need to convert the string into a character array.

Direct indexing is sufficient.

### Avoid extra data structures

A hash map, set, stack, or array is unnecessary.

### Keep the return condition simple

```text
if s[i] == s[n - i - 1]:
    return i
```

This directly expresses the requirement.

### Prefer readable boundaries

For the half scan:

```text
i < (n + 1) / 2
```

For two pointers:

```text
left <= right
```

Both include the center when required.

---

## 30. Final Recommendation

### Recommended solution — Optimized Half Linear Scan

```java
class Solution {
    // Approach (Optimized Half Linear Scan)
    // T.C: O(n)
    // S.C: O(1)

    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < (n + 1) / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
```

### Why this is the best default choice

- It checks every distinct symmetric pair.
- It processes indices in increasing order.
- It handles even and odd lengths correctly.
- It returns immediately on the first match.
- It uses `O(1)` auxiliary space.
- It is short and easy to explain in an interview.

The two-pointer implementation is equally valid and is a good choice when you want to demonstrate the two-pointers pattern explicitly.

---

## 31. Repository Structure

Recommended folder:

```text
C:\Leetcode_Solutions
│
└── 3800-3899
    │
    └── 3884-First Matching Character From Both Ends
        │
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```

### File responsibilities

| File | Purpose |
|---|---|
| `README.md` | Problem explanation, approaches, diagrams, complexity and dry runs |
| `Solution.java` | Java implementation |
| `Solution.cpp` | C++ implementation |
| `Solution.py` | Python implementation |

Use the problem number first so that the repository remains easy to navigate.

---

## 32. VS Code Setup

Open PowerShell and run:

```powershell
cd C:\Leetcode_Solutions

mkdir "3800-3899"
cd "3800-3899"

mkdir "3884-First Matching Character From Both Ends"
cd "3884-First Matching Character From Both Ends"

ni README.md
ni Solution.java
ni Solution.cpp
ni Solution.py

code .
```

Paste the README content into `README.md`.

Paste the selected Java, C++, and Python implementations into their respective files.

---

## 33. GitHub Upload

After saving all four files, run:

```powershell
cd C:\Leetcode_Solutions

git status

git add "3800-3899/3884-First Matching Character From Both Ends"

git status

git commit -m "Add solutions for LeetCode 3884"

git push origin main
```

### Verify the upload

Open your GitHub repository and navigate to:

```text
3800-3899/
└── 3884-First Matching Character From Both Ends/
```

Confirm that all four files are present.

---

## 34. Key Takeaways

1. The mirrored index is `n - i - 1`.
2. The smallest valid index must be found by scanning from left to right.
3. A full linear scan is correct but repeats symmetric comparisons.
4. Checking only the first half is sufficient.
5. Two pointers provide a natural way to compare both ends.
6. Use `left <= right` to include the middle character.
7. Every odd-length string has a guaranteed matching index.
8. An even-length string can return `-1`.
9. No additional data structure is needed.
10. The optimal time complexity is `O(n)`.
11. The auxiliary space complexity is `O(1)`.
12. The recommended solution is the optimized half scan.

### Final complexity

| Metric | Complexity |
|---|---|
| Time | `O(n)` |
| Auxiliary Space | `O(1)` |
| Maximum comparisons | `ceil(n / 2)` |

---

## 35. References

- [LeetCode 3884 — First Matching Character From Both Ends](https://leetcode.com/problems/first-matching-character-from-both-ends/)
- [Two Pointers — LeetCode Explore](https://leetcode.com/explore/)
- [Java String Documentation](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
- [C++ `std::string` Reference](https://en.cppreference.com/w/cpp/string/basic_string.html)
- [Python String Documentation](https://docs.python.org/3/library/stdtypes.html#text-sequence-type-str)

---

**Problem:** 3884. First Matching Character From Both Ends

**Recommended Technique:** Optimized Half Linear Scan / Two Pointers

**Time Complexity:** `O(n)`

**Auxiliary Space Complexity:** `O(1)`

**Difficulty:** Easy

---

## Appendix A — Symmetric Index Reference Tables

### String length: 1

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 0 | Middle compares with itself |

### String length: 2

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 1 | Distinct symmetric pair |

### String length: 3

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 2 | Distinct symmetric pair |
| 1 | 1 | Middle compares with itself |

### String length: 4

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 3 | Distinct symmetric pair |
| 1 | 2 | Distinct symmetric pair |

### String length: 5

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 4 | Distinct symmetric pair |
| 1 | 3 | Distinct symmetric pair |
| 2 | 2 | Middle compares with itself |

### String length: 6

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 5 | Distinct symmetric pair |
| 1 | 4 | Distinct symmetric pair |
| 2 | 3 | Distinct symmetric pair |

### String length: 7

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 6 | Distinct symmetric pair |
| 1 | 5 | Distinct symmetric pair |
| 2 | 4 | Distinct symmetric pair |
| 3 | 3 | Middle compares with itself |

### String length: 8

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 7 | Distinct symmetric pair |
| 1 | 6 | Distinct symmetric pair |
| 2 | 5 | Distinct symmetric pair |
| 3 | 4 | Distinct symmetric pair |

### String length: 9

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 8 | Distinct symmetric pair |
| 1 | 7 | Distinct symmetric pair |
| 2 | 6 | Distinct symmetric pair |
| 3 | 5 | Distinct symmetric pair |
| 4 | 4 | Middle compares with itself |

### String length: 10

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 9 | Distinct symmetric pair |
| 1 | 8 | Distinct symmetric pair |
| 2 | 7 | Distinct symmetric pair |
| 3 | 6 | Distinct symmetric pair |
| 4 | 5 | Distinct symmetric pair |

### String length: 11

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 10 | Distinct symmetric pair |
| 1 | 9 | Distinct symmetric pair |
| 2 | 8 | Distinct symmetric pair |
| 3 | 7 | Distinct symmetric pair |
| 4 | 6 | Distinct symmetric pair |
| 5 | 5 | Middle compares with itself |

### String length: 12

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 11 | Distinct symmetric pair |
| 1 | 10 | Distinct symmetric pair |
| 2 | 9 | Distinct symmetric pair |
| 3 | 8 | Distinct symmetric pair |
| 4 | 7 | Distinct symmetric pair |
| 5 | 6 | Distinct symmetric pair |

### String length: 13

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 12 | Distinct symmetric pair |
| 1 | 11 | Distinct symmetric pair |
| 2 | 10 | Distinct symmetric pair |
| 3 | 9 | Distinct symmetric pair |
| 4 | 8 | Distinct symmetric pair |
| 5 | 7 | Distinct symmetric pair |
| 6 | 6 | Middle compares with itself |

### String length: 14

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 13 | Distinct symmetric pair |
| 1 | 12 | Distinct symmetric pair |
| 2 | 11 | Distinct symmetric pair |
| 3 | 10 | Distinct symmetric pair |
| 4 | 9 | Distinct symmetric pair |
| 5 | 8 | Distinct symmetric pair |
| 6 | 7 | Distinct symmetric pair |

### String length: 15

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 14 | Distinct symmetric pair |
| 1 | 13 | Distinct symmetric pair |
| 2 | 12 | Distinct symmetric pair |
| 3 | 11 | Distinct symmetric pair |
| 4 | 10 | Distinct symmetric pair |
| 5 | 9 | Distinct symmetric pair |
| 6 | 8 | Distinct symmetric pair |
| 7 | 7 | Middle compares with itself |

### String length: 16

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 15 | Distinct symmetric pair |
| 1 | 14 | Distinct symmetric pair |
| 2 | 13 | Distinct symmetric pair |
| 3 | 12 | Distinct symmetric pair |
| 4 | 11 | Distinct symmetric pair |
| 5 | 10 | Distinct symmetric pair |
| 6 | 9 | Distinct symmetric pair |
| 7 | 8 | Distinct symmetric pair |

### String length: 17

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 16 | Distinct symmetric pair |
| 1 | 15 | Distinct symmetric pair |
| 2 | 14 | Distinct symmetric pair |
| 3 | 13 | Distinct symmetric pair |
| 4 | 12 | Distinct symmetric pair |
| 5 | 11 | Distinct symmetric pair |
| 6 | 10 | Distinct symmetric pair |
| 7 | 9 | Distinct symmetric pair |
| 8 | 8 | Middle compares with itself |

### String length: 18

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 17 | Distinct symmetric pair |
| 1 | 16 | Distinct symmetric pair |
| 2 | 15 | Distinct symmetric pair |
| 3 | 14 | Distinct symmetric pair |
| 4 | 13 | Distinct symmetric pair |
| 5 | 12 | Distinct symmetric pair |
| 6 | 11 | Distinct symmetric pair |
| 7 | 10 | Distinct symmetric pair |
| 8 | 9 | Distinct symmetric pair |

### String length: 19

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 18 | Distinct symmetric pair |
| 1 | 17 | Distinct symmetric pair |
| 2 | 16 | Distinct symmetric pair |
| 3 | 15 | Distinct symmetric pair |
| 4 | 14 | Distinct symmetric pair |
| 5 | 13 | Distinct symmetric pair |
| 6 | 12 | Distinct symmetric pair |
| 7 | 11 | Distinct symmetric pair |
| 8 | 10 | Distinct symmetric pair |
| 9 | 9 | Middle compares with itself |

### String length: 20

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 19 | Distinct symmetric pair |
| 1 | 18 | Distinct symmetric pair |
| 2 | 17 | Distinct symmetric pair |
| 3 | 16 | Distinct symmetric pair |
| 4 | 15 | Distinct symmetric pair |
| 5 | 14 | Distinct symmetric pair |
| 6 | 13 | Distinct symmetric pair |
| 7 | 12 | Distinct symmetric pair |
| 8 | 11 | Distinct symmetric pair |
| 9 | 10 | Distinct symmetric pair |

### String length: 21

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 20 | Distinct symmetric pair |
| 1 | 19 | Distinct symmetric pair |
| 2 | 18 | Distinct symmetric pair |
| 3 | 17 | Distinct symmetric pair |
| 4 | 16 | Distinct symmetric pair |
| 5 | 15 | Distinct symmetric pair |
| 6 | 14 | Distinct symmetric pair |
| 7 | 13 | Distinct symmetric pair |
| 8 | 12 | Distinct symmetric pair |
| 9 | 11 | Distinct symmetric pair |
| 10 | 10 | Middle compares with itself |

### String length: 22

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 21 | Distinct symmetric pair |
| 1 | 20 | Distinct symmetric pair |
| 2 | 19 | Distinct symmetric pair |
| 3 | 18 | Distinct symmetric pair |
| 4 | 17 | Distinct symmetric pair |
| 5 | 16 | Distinct symmetric pair |
| 6 | 15 | Distinct symmetric pair |
| 7 | 14 | Distinct symmetric pair |
| 8 | 13 | Distinct symmetric pair |
| 9 | 12 | Distinct symmetric pair |
| 10 | 11 | Distinct symmetric pair |

### String length: 23

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 22 | Distinct symmetric pair |
| 1 | 21 | Distinct symmetric pair |
| 2 | 20 | Distinct symmetric pair |
| 3 | 19 | Distinct symmetric pair |
| 4 | 18 | Distinct symmetric pair |
| 5 | 17 | Distinct symmetric pair |
| 6 | 16 | Distinct symmetric pair |
| 7 | 15 | Distinct symmetric pair |
| 8 | 14 | Distinct symmetric pair |
| 9 | 13 | Distinct symmetric pair |
| 10 | 12 | Distinct symmetric pair |
| 11 | 11 | Middle compares with itself |

### String length: 24

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 23 | Distinct symmetric pair |
| 1 | 22 | Distinct symmetric pair |
| 2 | 21 | Distinct symmetric pair |
| 3 | 20 | Distinct symmetric pair |
| 4 | 19 | Distinct symmetric pair |
| 5 | 18 | Distinct symmetric pair |
| 6 | 17 | Distinct symmetric pair |
| 7 | 16 | Distinct symmetric pair |
| 8 | 15 | Distinct symmetric pair |
| 9 | 14 | Distinct symmetric pair |
| 10 | 13 | Distinct symmetric pair |
| 11 | 12 | Distinct symmetric pair |

### String length: 25

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 24 | Distinct symmetric pair |
| 1 | 23 | Distinct symmetric pair |
| 2 | 22 | Distinct symmetric pair |
| 3 | 21 | Distinct symmetric pair |
| 4 | 20 | Distinct symmetric pair |
| 5 | 19 | Distinct symmetric pair |
| 6 | 18 | Distinct symmetric pair |
| 7 | 17 | Distinct symmetric pair |
| 8 | 16 | Distinct symmetric pair |
| 9 | 15 | Distinct symmetric pair |
| 10 | 14 | Distinct symmetric pair |
| 11 | 13 | Distinct symmetric pair |
| 12 | 12 | Middle compares with itself |

### String length: 26

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 25 | Distinct symmetric pair |
| 1 | 24 | Distinct symmetric pair |
| 2 | 23 | Distinct symmetric pair |
| 3 | 22 | Distinct symmetric pair |
| 4 | 21 | Distinct symmetric pair |
| 5 | 20 | Distinct symmetric pair |
| 6 | 19 | Distinct symmetric pair |
| 7 | 18 | Distinct symmetric pair |
| 8 | 17 | Distinct symmetric pair |
| 9 | 16 | Distinct symmetric pair |
| 10 | 15 | Distinct symmetric pair |
| 11 | 14 | Distinct symmetric pair |
| 12 | 13 | Distinct symmetric pair |

### String length: 27

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 26 | Distinct symmetric pair |
| 1 | 25 | Distinct symmetric pair |
| 2 | 24 | Distinct symmetric pair |
| 3 | 23 | Distinct symmetric pair |
| 4 | 22 | Distinct symmetric pair |
| 5 | 21 | Distinct symmetric pair |
| 6 | 20 | Distinct symmetric pair |
| 7 | 19 | Distinct symmetric pair |
| 8 | 18 | Distinct symmetric pair |
| 9 | 17 | Distinct symmetric pair |
| 10 | 16 | Distinct symmetric pair |
| 11 | 15 | Distinct symmetric pair |
| 12 | 14 | Distinct symmetric pair |
| 13 | 13 | Middle compares with itself |

### String length: 28

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 27 | Distinct symmetric pair |
| 1 | 26 | Distinct symmetric pair |
| 2 | 25 | Distinct symmetric pair |
| 3 | 24 | Distinct symmetric pair |
| 4 | 23 | Distinct symmetric pair |
| 5 | 22 | Distinct symmetric pair |
| 6 | 21 | Distinct symmetric pair |
| 7 | 20 | Distinct symmetric pair |
| 8 | 19 | Distinct symmetric pair |
| 9 | 18 | Distinct symmetric pair |
| 10 | 17 | Distinct symmetric pair |
| 11 | 16 | Distinct symmetric pair |
| 12 | 15 | Distinct symmetric pair |
| 13 | 14 | Distinct symmetric pair |

### String length: 29

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 28 | Distinct symmetric pair |
| 1 | 27 | Distinct symmetric pair |
| 2 | 26 | Distinct symmetric pair |
| 3 | 25 | Distinct symmetric pair |
| 4 | 24 | Distinct symmetric pair |
| 5 | 23 | Distinct symmetric pair |
| 6 | 22 | Distinct symmetric pair |
| 7 | 21 | Distinct symmetric pair |
| 8 | 20 | Distinct symmetric pair |
| 9 | 19 | Distinct symmetric pair |
| 10 | 18 | Distinct symmetric pair |
| 11 | 17 | Distinct symmetric pair |
| 12 | 16 | Distinct symmetric pair |
| 13 | 15 | Distinct symmetric pair |
| 14 | 14 | Middle compares with itself |

### String length: 30

| Index | Mirrored index | Pair type |
|---:|---:|---|
| 0 | 29 | Distinct symmetric pair |
| 1 | 28 | Distinct symmetric pair |
| 2 | 27 | Distinct symmetric pair |
| 3 | 26 | Distinct symmetric pair |
| 4 | 25 | Distinct symmetric pair |
| 5 | 24 | Distinct symmetric pair |
| 6 | 23 | Distinct symmetric pair |
| 7 | 22 | Distinct symmetric pair |
| 8 | 21 | Distinct symmetric pair |
| 9 | 20 | Distinct symmetric pair |
| 10 | 19 | Distinct symmetric pair |
| 11 | 18 | Distinct symmetric pair |
| 12 | 17 | Distinct symmetric pair |
| 13 | 16 | Distinct symmetric pair |
| 14 | 15 | Distinct symmetric pair |


## Appendix B — Submission Checklist

- [ ] The method name is exactly `firstMatchingIndex`.
- [ ] The method returns an integer.
- [ ] The mirrored index is calculated as `n - i - 1`.
- [ ] Candidate indices are processed in increasing order.
- [ ] The middle index is included for odd-length strings.
- [ ] The method returns `-1` when no pair matches.
- [ ] No unnecessary sorting or auxiliary collection is used.
- [ ] The submitted class name is `Solution`.
- [ ] Only one active `Solution` class is present in the submission.

## Appendix C — Quick Revision Card

| Question | Answer |
|---|---|
| What is compared? | `s[i]` and `s[n-i-1]` |
| What must be returned? | Smallest matching index |
| What if no pair matches? | `-1` |
| Which indices are enough? | First `ceil(n/2)` indices |
| What happens for odd length? | Middle always matches itself |
| Best technique? | Half scan or two pointers |
| Time complexity? | `O(n)` |
| Auxiliary space? | `O(1)` |
| Why early return? | The first match is the smallest index |

## Appendix D — Compact Dry-Run Checklist

For each input:

1. Write down the string length.
2. Calculate the mirror index for the current left index.
3. Compare the two characters.
4. If they match, stop and return the left index.
5. Otherwise, move to the next distinct pair.
6. If all distinct pairs fail, return `-1`.
7. For odd lengths, ensure the middle position is included.
