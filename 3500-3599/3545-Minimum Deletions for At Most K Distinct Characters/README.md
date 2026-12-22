# [3545. Minimum Deletions for At Most K Distinct Characters](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)
![Greedy](https://img.shields.io/badge/Pattern-Greedy-orange)
![Hash%20Table](https://img.shields.io/badge/Topic-Hash%20Table-blue)
![Sorting](https://img.shields.io/badge/Topic-Sorting-yellow)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-181717?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Website-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Examples](#3-examples)
4. [Constraints](#4-constraints)
5. [Understanding the Problem](#5-understanding-the-problem)
6. [Key Observations](#6-key-observations)
7. [Greedy Insight](#7-greedy-insight)
8. [Mathematical Formulation](#8-mathematical-formulation)
9. [Approach 1: Frequency Counting and Sorting](#9-approach-1-frequency-counting-and-sorting)
10. [Approach 2: Repeated Minimum Selection](#10-approach-2-repeated-minimum-selection)
11. [Dry Runs](#11-dry-runs)
12. [Java Solutions](#12-java-solutions)
13. [C++ Solutions](#13-c-solutions)
14. [Python Solutions](#14-python-solutions)
15. [Correctness Proof](#15-correctness-proof)
16. [Complexity Analysis](#16-complexity-analysis)
17. [Edge Cases](#17-edge-cases)
18. [Common Mistakes](#18-common-mistakes)
19. [Alternative Implementations](#19-alternative-implementations)
20. [Interview Explanation](#20-interview-explanation)
21. [Key Takeaways](#21-key-takeaways)

---

## 1. Problem Overview

| Property | Value |
|---|---|
| Problem Number | 3545 |
| Problem Name | Minimum Deletions for At Most K Distinct Characters |
| Platform | LeetCode |
| Difficulty | Easy |
| Primary Pattern | Greedy |
| Supporting Concepts | Frequency Counting, Hash Table, Sorting |
| Input | String `s`, integer `k` |
| Output | Minimum number of deletions |
| Character Set | Lowercase English letters |
| Optimal Time | O(n), fixed alphabet |
| Auxiliary Space | O(1), fixed alphabet |

### Main Goal

Delete the minimum number of characters so that the resulting string contains at most `k` distinct characters.

The important point is that we do not need to construct the resulting string. We only need to determine the minimum number of characters that must be removed.

### One-Line Idea

Count each character's frequency, remove the least frequent character types until at most `k` types remain, and sum the frequencies of the removed types.

---

## 2. Problem Statement

You are given a string `s` consisting of lowercase English letters, and an integer `k`.

Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most `k`.

Return the minimum number of deletions required to achieve this.

### Meaning of a Deletion

One deletion removes one occurrence of a character.

For example:

```text
Original: "aaabbc"
Delete one 'a': "aabbc"
Delete another 'a': "abbc"
Delete the final 'a': "bbc"
```

A character stops contributing to the distinct-character count only after all of its occurrences have been deleted.

This observation is the foundation of the solution.

---

## 3. Examples

### Example 1

```text
Input:  s = "abc", k = 2
Output: 1
```

The string has three distinct characters: `a`, `b`, and `c`. Each appears once.

Only two distinct characters are allowed, so we must remove one complete character type. Deleting any one of the three characters is optimal.

```text
"abc" -> "ab"
```

One deletion is sufficient.

### Example 2

```text
Input:  s = "aabb", k = 2
Output: 0
```

The string already contains exactly two distinct characters. No deletion is needed.

### Example 3

```text
Input:  s = "yyyzz", k = 1
Output: 2
```

Frequencies:

| Character | Frequency |
|---|---:|
| y | 3 |
| z | 2 |

We can keep only one distinct character. Removing `z` costs two deletions, while removing `y` would cost three.

```text
"yyyzz" -> "yyy"
```

The minimum number of deletions is two.

---

## 4. Constraints

```text
1 <= s.length <= 16
1 <= k <= 16
s consists only of lowercase English letters.
```

### Constraint Observations

- There are at most 26 possible character types.
- A frequency array of size 26 is sufficient.
- The input is non-empty.
- `k` is at least one.
- We only need to count and compare frequencies.
- We do not need to preserve or rebuild the remaining string.

Although the input size is small, the greedy frequency solution is efficient and also works for much longer strings.

---

## 5. Understanding the Problem

Consider:

```text
s = "aaabbc"
k = 2
```

The frequency table is:

| Character | Frequency |
|---|---:|
| a | 3 |
| b | 2 |
| c | 1 |

There are three distinct character types, but at most two may remain.

We must eliminate one character type.

Possible choices:

| Character removed | Deletions required |
|---|---:|
| a | 3 |
| b | 2 |
| c | 1 |

Removing `c` is the cheapest option.

The answer is therefore:

```text
1
```

### Why Does Partial Deletion Not Help?

If we delete one `a`:

```text
"aaabbc" -> "aabbc"
```

The distinct characters are still:

```text
{a, b, c}
```

The distinct count remains three.

To remove a character type from the set of distinct characters, all its occurrences must be deleted.

### What Information Matters?

Only the frequency of each distinct character matters.

The positions and ordering of the characters do not affect the minimum deletion count.

---

## 6. Key Observations

### Observation 1: A Character Type Must Be Removed Completely

If a character appears `f` times, there are only two useful choices:

- Keep the character type: zero deletions for that type.
- Remove the character type: exactly `f` deletions.

Deleting only some occurrences does not reduce the number of distinct characters.

### Observation 2: Calculate the Number of Types to Remove

Let:

- `distinct` be the number of distinct characters.
- `k` be the maximum allowed distinct characters.

If `distinct <= k`, the answer is zero.

Otherwise, the number of character types that must disappear is:

```text
removeCount = distinct - k
```

### Observation 3: Frequency Is the Removal Cost

A character appearing once costs one deletion to remove.

A character appearing five times costs five deletions to remove.

Therefore, the frequency is exactly the cost associated with eliminating that character type.

### Observation 4: Remove the Least Frequent Types

To minimize the total deletion count, remove the character types with the smallest frequencies.

This is a greedy choice: at every selection, choose the cheapest remaining character type.

### Observation 5: Keep the Most Frequent Types

The same strategy can be described in reverse:

- Remove the least frequent character types.
- Keep the most frequent `k` character types.

Both descriptions produce the same minimum cost.

---

## 7. Greedy Insight

Suppose the character frequencies are:

```text
[5, 1, 3, 2]
```

And:

```text
k = 2
```

There are four distinct character types. We must remove two:

```text
removeCount = 4 - 2 = 2
```

Sort the frequencies:

```text
[1, 2, 3, 5]
```

Remove the two smallest frequencies:

```text
1 + 2 = 3
```

The minimum deletion count is:

```text
3
```

The remaining character types have frequencies three and five.

### Greedy Principle

When we must remove a fixed number of items and each item has an independent removal cost, choosing the items with the smallest costs minimizes the total cost.

For this problem:

- Item: a distinct character type.
- Cost: the frequency of that character.
- Required removals: `distinct - k`.

---

## 8. Mathematical Formulation

Let the distinct characters be:

\[
c_1,c_2,\ldots,c_m
\]

Let their frequencies be:

\[
f_1,f_2,\ldots,f_m
\]

The number of distinct characters that must be removed is:

\[
d=\max(0,m-k)
\]

Sort the frequencies in non-decreasing order:

\[
f_1\le f_2\le \cdots \le f_m
\]

The answer is:

\[
\boxed{\text{answer}=\sum_{i=1}^{d}f_i}
\]

If `d = 0`, the sum is empty and the answer is zero.

### Equivalent Formulation: Keep the Largest Frequencies

Instead of removing the `d` smallest frequencies, keep the largest `k` frequencies.

Since the sum of all frequencies equals the length of the string:

\[
\text{answer}
=
n-\left(\text{sum of the largest }k\text{ frequencies}\right)
\]

This is mathematically equivalent to summing the `d` smallest frequencies.

### Fixed Alphabet Formulation

The alphabet contains 26 lowercase English letters.

We can create:

```text
freq[26]
```

Sort all 26 entries, including zero frequencies.

Since the problem guarantees `k <= 16`, the answer can also be calculated by summing the first `26-k` entries of the sorted array.

Absent characters have frequency zero, so they do not affect the sum.

---

## 9. Approach 1: Frequency Counting and Sorting

### Intuition

Count every character, collect its positive frequency, and sort those frequencies in ascending order.

If there are more than `k` distinct characters, add the smallest `distinct-k` frequencies.

### Algorithm

1. Create a frequency array of size 26.
2. Traverse the string and count each character.
3. Collect only positive frequencies.
4. If the number of frequencies is at most `k`, return zero.
5. Sort the frequency list in ascending order.
6. Calculate `removeCount = distinct - k`.
7. Add the first `removeCount` frequencies.
8. Return the sum.

### Pseudocode

```text
function minDeletion(s, k):

    freq = array of 26 zeros

    for each character ch in s:
        freq[ch - 'a']++

    counts = empty list

    for each count in freq:
        if count > 0:
            append count to counts

    if size(counts) <= k:
        return 0

    sort counts in ascending order

    removeCount = size(counts) - k
    answer = 0

    for i from 0 to removeCount - 1:
        answer += counts[i]

    return answer
```

### Walkthrough

```text
s = "aaabbc"
k = 2
```

Count frequencies:

```text
a -> 3
b -> 2
c -> 1
```

Collect:

```text
[3, 2, 1]
```

Sort:

```text
[1, 2, 3]
```

Number of distinct characters:

```text
3
```

Required removals:

```text
3 - 2 = 1
```

Sum the smallest one frequency:

```text
answer = 1
```

### Complexity

Let `n` be the string length, `m` the number of distinct characters, and `Σ=26` the alphabet size.

- Counting: `O(n)`.
- Collecting frequencies: `O(Σ)`.
- Sorting: `O(m log m)`.
- Summation: `O(m)`.

Total:

\[
O(n+\Sigma+m\log m)
\]

Since `m <= 26`, the alphabet-dependent work is bounded by a constant:

\[
\boxed{O(n)\text{ time}}
\]

Auxiliary space is:

\[
\boxed{O(1)}
\]

for a fixed alphabet.

### Advantages

- Simple and readable.
- Directly represents the greedy decision.
- Efficient for the lowercase alphabet.
- Easy to implement in all three languages.
- Easy to explain in interviews.

---

## 10. Approach 2: Repeated Minimum Selection

### Intuition

Sorting is not necessary for a fixed alphabet.

After counting frequencies, repeatedly find the smallest positive frequency, add it to the answer, and mark that frequency as removed.

Stop after removing `distinct-k` character types.

### Algorithm

1. Count the frequency of each lowercase letter.
2. Count the number of positive frequencies.
3. Calculate `removeCount = max(0, distinct-k)`.
4. Repeat `removeCount` times:
   - Find the smallest positive frequency.
   - Add it to the answer.
   - Set that frequency to zero.
5. Return the answer.

### Pseudocode

```text
function minDeletion(s, k):

    freq = array of 26 zeros

    for each character ch in s:
        freq[ch - 'a']++

    distinct = number of positive entries in freq
    removeCount = max(0, distinct - k)

    answer = 0

    repeat removeCount times:

        smallest = infinity
        smallestIndex = -1

        for i from 0 to 25:
            if freq[i] > 0 and freq[i] < smallest:
                smallest = freq[i]
                smallestIndex = i

        answer += smallest
        freq[smallestIndex] = 0

    return answer
```

### Complexity

Each minimum search scans 26 entries, and there are at most 26 selections.

\[
O(n+26^2)=O(n)
\]

for the fixed alphabet.

Auxiliary space:

\[
O(1)
\]

### Advantages

- Does not require sorting.
- Demonstrates repeated greedy selection.
- Uses only the fixed frequency array.
- Makes the minimum-cost choice explicit.

Approach 1 is recommended because it is shorter and more conventional.

---

## 11. Dry Runs

### Dry Run 1: All Frequencies Are Equal

Input:

```text
s = "abc"
k = 2
```

Frequency table:

| Character | Frequency |
|---|---:|
| a | 1 |
| b | 1 |
| c | 1 |

Distinct count:

```text
3
```

Required removals:

```text
3 - 2 = 1
```

Sorted frequencies:

```text
[1, 1, 1]
```

Minimum deletion count:

```text
1
```

Output:

```text
1
```

Any one character can be removed.

### Dry Run 2: No Deletion Required

Input:

```text
s = "aabb"
k = 2
```

Frequency table:

| Character | Frequency |
|---|---:|
| a | 2 |
| b | 2 |

Distinct count is two, which is already at most `k`.

Output:

```text
0
```

### Dry Run 3: Remove the Least Frequent Character

Input:

```text
s = "yyyzz"
k = 1
```

Frequencies:

```text
y -> 3
z -> 2
```

Sorted frequencies:

```text
[2, 3]
```

Required removals:

```text
2 - 1 = 1
```

Answer:

```text
2
```

### Dry Run 4: Remove Multiple Character Types

Input:

```text
s = "aaabbbccdde"
k = 2
```

Frequency table:

| Character | Frequency |
|---|---:|
| a | 3 |
| b | 3 |
| c | 2 |
| d | 2 |
| e | 1 |

Sorted frequencies:

```text
[1, 2, 2, 3, 3]
```

Distinct count:

```text
5
```

Required removals:

```text
5 - 2 = 3
```

Minimum deletion count:

```text
1 + 2 + 2 = 5
```

Output:

```text
5
```

### Dry Run 5: Keep Only the Most Frequent Type

Input:

```text
s = "aaaaabbbcc"
k = 1
```

Frequencies:

```text
a -> 5
b -> 3
c -> 2
```

Sorted:

```text
[2, 3, 5]
```

Remove two character types:

```text
2 + 3 = 5
```

Keep `a`.

Output:

```text
5
```

### Dry Run 6: One Distinct Character

Input:

```text
s = "aaaaaa"
k = 1
```

There is only one distinct character, so no deletion is needed.

Output:

```text
0
```

### Dry Run 7: Tied Minimum Frequencies

Input:

```text
s = "aabbccdd"
k = 2
```

Frequencies:

```text
[2, 2, 2, 2]
```

We must remove two character types.

Any two can be removed:

```text
2 + 2 = 4
```

Output:

```text
4
```

---

## 12. Java Solutions

### Approach 1: Frequency Counting + Greedy Sorting

```java
import java.util.*;

class Solution {

    // Approach-1 (Frequency Counting + Greedy Sorting)
    // T.C: O(n + m log m) = O(n), since m <= 26
    // S.C: O(1), fixed alphabet

    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count the frequency of every character.
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store only positive frequencies.
        List<Integer> counts = new ArrayList<>();

        for (int count : freq) {
            if (count > 0) {
                counts.add(count);
            }
        }

        // No deletion is required.
        if (counts.size() <= k) {
            return 0;
        }

        // Sort frequencies in ascending order.
        Collections.sort(counts);

        int removeCount = counts.size() - k;
        int answer = 0;

        // Remove the least frequent character types.
        for (int i = 0; i < removeCount; i++) {
            answer += counts.get(i);
        }

        return answer;
    }
}
```

### Approach 2: Repeated Minimum Selection

```java
class Solution2 {

    // Approach-2 (Frequency Counting + Repeated Minimum Selection)
    // T.C: O(n + 26 * 26) = O(n)
    // S.C: O(1)

    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequencies.
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Count distinct characters.
        int distinct = 0;

        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        int removeCount = Math.max(0, distinct - k);
        int answer = 0;

        // Repeatedly select the smallest positive frequency.
        for (int step = 0; step < removeCount; step++) {

            int minFreq = Integer.MAX_VALUE;
            int minIndex = -1;

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 && freq[i] < minFreq) {
                    minFreq = freq[i];
                    minIndex = i;
                }
            }

            answer += minFreq;
            freq[minIndex] = 0;
        }

        return answer;
    }
}
```

---

## 13. C++ Solutions

### Approach 1: Frequency Counting + Greedy Sorting

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Frequency Counting + Greedy Sorting)
    // T.C: O(n + m log m) = O(n), since m <= 26
    // S.C: O(1), fixed alphabet

    int minDeletion(string s, int k) {

        vector<int> freq(26, 0);

        // Count the frequency of every character.
        for (char ch : s) {
            freq[ch - 'a']++;
        }

        // Store only positive frequencies.
        vector<int> counts;

        for (int count : freq) {
            if (count > 0) {
                counts.push_back(count);
            }
        }

        // No deletion is required.
        if (counts.size() <= k) {
            return 0;
        }

        // Sort frequencies in ascending order.
        sort(counts.begin(), counts.end());

        int removeCount = (int)counts.size() - k;
        int answer = 0;

        // Remove the least frequent character types.
        for (int i = 0; i < removeCount; i++) {
            answer += counts[i];
        }

        return answer;
    }
};
```

### Approach 2: Repeated Minimum Selection

```cpp
class Solution2 {

public:

    // Approach-2 (Frequency Counting + Repeated Minimum Selection)
    // T.C: O(n + 26 * 26) = O(n)
    // S.C: O(1)

    int minDeletion(string s, int k) {

        vector<int> freq(26, 0);

        // Count frequencies.
        for (char ch : s) {
            freq[ch - 'a']++;
        }

        // Count distinct characters.
        int distinct = 0;

        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        int removeCount = max(0, distinct - k);
        int answer = 0;

        // Repeatedly select the smallest positive frequency.
        for (int step = 0; step < removeCount; step++) {

            int minFreq = INT_MAX;
            int minIndex = -1;

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 && freq[i] < minFreq) {
                    minFreq = freq[i];
                    minIndex = i;
                }
            }

            answer += minFreq;
            freq[minIndex] = 0;
        }

        return answer;
    }
};
```

---

## 14. Python Solutions

### Approach 1: Frequency Counting + Greedy Sorting

```python
class Solution:

    # Approach-1 (Frequency Counting + Greedy Sorting)
    # T.C: O(n + m log m) = O(n), since m <= 26
    # S.C: O(1), fixed alphabet

    def minDeletion(self, s: str, k: int) -> int:

        freq = [0] * 26

        # Count the frequency of every character.
        for ch in s:
            freq[ord(ch) - ord('a')] += 1

        # Store only positive frequencies.
        counts = [count for count in freq if count > 0]

        # No deletion is required.
        if len(counts) <= k:
            return 0

        # Sort frequencies in ascending order.
        counts.sort()

        remove_count = len(counts) - k

        # Sum the least frequent character types.
        return sum(counts[:remove_count])
```

### Approach 2: Repeated Minimum Selection

```python
class Solution2:

    # Approach-2 (Frequency Counting + Repeated Minimum Selection)
    # T.C: O(n + 26 * 26) = O(n)
    # S.C: O(1)

    def minDeletion(self, s: str, k: int) -> int:

        freq = [0] * 26

        # Count frequencies.
        for ch in s:
            freq[ord(ch) - ord('a')] += 1

        # Count distinct characters.
        distinct = sum(count > 0 for count in freq)

        remove_count = max(0, distinct - k)
        answer = 0

        # Repeatedly select the smallest positive frequency.
        for _ in range(remove_count):

            min_freq = float('inf')
            min_index = -1

            for i in range(26):
                if 0 < freq[i] < min_freq:
                    min_freq = freq[i]
                    min_index = i

            answer += min_freq
            freq[min_index] = 0

        return answer
```

---

## 15. Correctness Proof

We prove that removing the `distinct-k` least frequent character types gives the minimum possible number of deletions.

### Lemma 1

To eliminate a character type from the resulting string, all occurrences of that character must be deleted.

**Proof:**

A character remains distinct if at least one occurrence is present.

Deleting only some occurrences leaves at least one occurrence, so the distinct-character count does not decrease.

Therefore, all occurrences must be deleted to eliminate a character type. The cost is its frequency.

### Lemma 2

If the original string contains `m` distinct character types, at least `m-k` types must be eliminated when `m > k`.

**Proof:**

If we eliminate `x` character types, the remaining number is `m-x`.

We need:

\[
m-x\le k
\]

Therefore:

\[
x\ge m-k
\]

So at least `m-k` types must disappear. Eliminating exactly this number is sufficient.

### Lemma 3

The `d` smallest frequencies give the minimum deletion cost among all selections of `d` character types.

**Proof:**

Sort the frequencies:

\[
f_1\le f_2\le\cdots\le f_m
\]

Suppose a selected removal set contains a frequency larger than an unselected frequency.

Replacing the larger selected frequency with the smaller unselected frequency preserves the number of removed character types and cannot increase the deletion cost.

Repeatedly applying this exchange produces a set containing the `d` smallest frequencies.

Thus, this set has minimum total cost.

### Theorem

The algorithm returns the minimum number of deletions required to leave at most `k` distinct characters.

**Proof:**

By Lemma 2, at least `d=max(0,m-k)` character types must be removed.

By Lemma 1, removing a type costs its complete frequency.

By Lemma 3, choosing the `d` smallest frequencies minimizes the total cost.

Removing exactly those types leaves at most `k` distinct characters and has minimum cost.

Therefore, the algorithm is optimal.

---

## 16. Complexity Analysis

Let:

- `n` = length of the string.
- `m` = number of distinct characters.
- `Σ` = alphabet size, equal to 26.

### Approach 1: Sorting

| Operation | Complexity |
|---|---:|
| Initialize frequency array | O(26) |
| Count frequencies | O(n) |
| Collect positive frequencies | O(26) |
| Sort frequencies | O(m log m) |
| Sum removed frequencies | O(m) |

Total:

\[
O(n+26+m\log m)
\]

Since `m <= 26`:

\[
\boxed{O(n)\text{ time}}
\]

Auxiliary space:

\[
\boxed{O(1)}
\]

for the fixed lowercase alphabet.

### Approach 2: Repeated Minimum Selection

| Operation | Complexity |
|---|---:|
| Count frequencies | O(n) |
| Count distinct characters | O(26) |
| Find minimum repeatedly | O(26²) |
| Update selected frequencies | O(26) |

Total:

\[
O(n+26^2)
\]

For a fixed alphabet:

\[
\boxed{O(n)\text{ time}}
\]

Auxiliary space:

\[
\boxed{O(1)}
\]

### Comparison

| Approach | Time | Auxiliary Space |
|---|---:|---:|
| Frequency + Sorting | O(n + m log m), effectively O(n) | O(1) |
| Repeated Minimum Selection | O(n + 26²), effectively O(n) | O(1) |

**Recommendation:** Use Approach 1. It is shorter, cleaner, and communicates the greedy decision directly.

---

## 17. Edge Cases

| Case | Input | Expected Output | Reason |
|---|---|---:|---|
| Already within limit | `s="aabb", k=2` | 0 | Two distinct characters are allowed |
| One distinct character | `s="aaaa", k=1` | 0 | No character type needs removal |
| All characters different | `s="abcde", k=2` | 3 | Remove three types |
| Equal frequencies | `s="aabbcc", k=1` | 4 | Remove any two types |
| Highly frequent character | `s="aaaaabcc", k=1` | 3 | Keep `a`, remove `b` and `c` |
| Multiple removals | `s="aaabbbccdde", k=2` | 5 | Remove frequencies 1, 2, and 2 |
| Minimum allowed k | `s="abc", k=1` | 2 | Keep one type and remove two |

### Important Edge-Case Checks

- If `distinct == k`, return zero.
- If `distinct < k`, return zero.
- If all frequencies are equal, any required number of types can be removed.
- If one character dominates the frequency table, it is usually beneficial to keep it.
- Never count a zero-frequency letter as a present distinct character when building the positive-frequency list.

---

## 18. Common Mistakes

### Mistake 1: Deleting Only One Occurrence

Incorrect idea:

```text
There are too many distinct characters.
Delete one occurrence of a character.
```

This may leave the character present and does not reduce the distinct count.

Correct idea: delete all occurrences of a selected character type.

### Mistake 2: Removing the Most Frequent Characters

Removing a highly frequent type costs more deletions.

Correct idea: remove the least frequent types first.

### Mistake 3: Forgetting the No-Deletion Case

If:

```text
distinct <= k
```

the answer is zero.

Use:

```text
removeCount = max(0, distinct - k)
```

or explicitly return zero.

### Mistake 4: Sorting the Original String

Sorting the letters themselves does not identify the cheapest character types.

Sort the frequency values instead.

### Mistake 5: Using String Length to Calculate the Number of Types to Remove

Incorrect:

```text
removeCount = s.length() - k
```

Correct:

```text
removeCount = distinctCount - k
```

The restriction applies to distinct characters, not total string length.

### Mistake 6: Building a New String

The question asks only for the minimum deletion count.

Constructing the remaining string is unnecessary.

### Mistake 7: Mishandling Equal Frequencies

When two character types have equal frequencies, either one can be removed. The answer remains the same.

---

## 19. Alternative Implementations

### Alternative 1: Sort All 26 Frequency Entries

Instead of collecting only positive frequencies, sort the full array of 26 entries.

Because the problem guarantees `k <= 16`, sum the first `26-k` values.

```text
freq = array of 26 zeros

count each character
sort(freq)

answer = sum(freq[0 : 26-k])
```

Zero entries correspond to absent letters and do not affect the sum.

### Alternative 2: Min-Heap

A min-heap can store the positive frequencies.

Repeatedly remove the smallest frequency until only `k` frequencies remain.

```text
count frequencies
push each positive frequency into a min-heap

while heap size > k:
    answer += pop minimum

return answer
```

Complexity:

- Time: `O(n + m log m)`.
- Space: `O(m)`.

A heap is unnecessary for an alphabet of only 26 letters, but it generalizes to larger collections.

### Alternative 3: Frequency Map

A hash map can count frequencies when the character set is not fixed.

```text
frequency = empty map

for ch in s:
    frequency[ch]++

counts = values of frequency
sort counts
```

Then sum the smallest `distinct-k` values.

---

## 20. Interview Explanation

### Short Explanation

I count the frequency of each character. If the string already contains at most `k` distinct characters, I return zero.

Otherwise, I need to eliminate `distinct-k` character types. Eliminating a character requires deleting all its occurrences, so its frequency is the deletion cost.

I sort the frequencies in ascending order and sum the smallest required number of frequencies. This is optimal because removing a less frequent character always costs no more than removing a more frequent one.

### Step-by-Step Interview Answer

1. Create a frequency array of size 26.
2. Count each lowercase character.
3. Collect all positive frequencies.
4. Calculate the number of types to remove.
5. Sort the frequencies.
6. Sum the smallest required frequencies.
7. Return the result.

### Why Is This Greedy?

Every character type has a fixed removal cost equal to its frequency.

We must remove a fixed number of character types. Therefore, choosing the types with the lowest removal costs minimizes the total number of deletions.

### Complexity Answer

For a string of length `n` and a fixed alphabet of 26 letters:

- Time complexity: `O(n + 26 log 26)`, which simplifies to `O(n)`.
- Auxiliary space complexity: `O(1)`.

---

## 21. Key Takeaways

1. Use frequency counting when a problem depends on distinct character types.
2. Partial deletion does not eliminate a character type.
3. Removing a character type costs its complete frequency.
4. The number of types to remove is `max(0, distinct-k)`.
5. Remove the least frequent character types first.
6. Sorting frequencies makes the greedy decision straightforward.
7. A fixed array of size 26 is sufficient for lowercase English letters.
8. The resulting string does not need to be constructed.
9. The solution runs in linear time for a fixed alphabet.
10. This is a classic greedy optimization problem based on frequency counting.

---

## Final Recommended Solution

**Frequency Counting + Greedy Sorting**

```java
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        List<Integer> counts = new ArrayList<>();

        for (int count : freq) {
            if (count > 0) {
                counts.add(count);
            }
        }

        if (counts.size() <= k) {
            return 0;
        }

        Collections.sort(counts);

        int answer = 0;
        int removeCount = counts.size() - k;

        for (int i = 0; i < removeCount; i++) {
            answer += counts.get(i);
        }

        return answer;
    }
}
```

### Final Complexity

\[
\boxed{\text{Time: }O(n)}
\]

\[
\boxed{\text{Auxiliary Space: }O(1)}
\]

The alphabet size is fixed at 26. Counting and sorting the frequency values therefore require only constant additional work beyond scanning the input string.

---

**Problem:** [3545. Minimum Deletions for At Most K Distinct Characters](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/)

**Recommended Pattern:** Greedy + Frequency Counting + Sorting

**Recommended Approach:** Remove the least frequent character types first.
