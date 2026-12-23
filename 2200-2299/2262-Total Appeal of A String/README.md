# 2262. Total Appeal of A String

[![LeetCode](https://img.shields.io/badge/LeetCode-2262-orange?logo=leetcode)](https://leetcode.com/problems/total-appeal-of-a-string/)
[![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)](https://leetcode.com/problems/total-appeal-of-a-string/)
[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Understanding Appeal](#3-understanding-appeal)
4. [Examples](#4-examples)
5. [Constraints](#5-constraints)
6. [Key Observations](#6-key-observations)
7. [Approach 1: Brute Force](#7-approach-1-brute-force)
8. [Approach 2: Contribution Counting](#8-approach-2-contribution-counting)
9. [Mathematical Derivation](#9-mathematical-derivation)
10. [Approach 3: Dynamic Programming](#10-approach-3-dynamic-programming)
11. [Detailed Dry Run](#11-detailed-dry-run)
12. [Java Solutions](#12-java-solutions)
13. [C++ Solutions](#13-c-solutions)
14. [Python Solutions](#14-python-solutions)
15. [Correctness Proof](#15-correctness-proof)
16. [Complexity Analysis](#16-complexity-analysis)
17. [Edge Cases](#17-edge-cases)
18. [Common Mistakes](#18-common-mistakes)
19. [Interview Explanation](#19-interview-explanation)
20. [Key Takeaways](#20-key-takeaways)

---

## 1. Problem Overview

| Property | Value |
|---|---|
| Problem Number | 2262 |
| Problem Name | Total Appeal of A String |
| Platform | LeetCode |
| Difficulty | Hard |
| Main Topic | String |
| Core Technique | Contribution Counting |
| Supporting Concept | Last Occurrence |
| Alternative Technique | Dynamic Programming |
| Optimal Time | `O(n)` |
| Auxiliary Space | `O(26) = O(1)` |

### Main Goal

We are given a string `s`. The appeal of a string is the number of distinct characters in it.

We must calculate the sum of the appeal of every non-empty substring of `s`.

The challenge is that the number of substrings is quadratic. We therefore need to avoid explicitly generating all substrings.

**Main insight:** Count the contribution of every character occurrence across all substrings, instead of calculating the appeal of each substring independently.

---

## 2. Problem Statement

Given a string `s`, define the appeal of a string as the number of distinct characters present in it.

Return the total appeal of all non-empty substrings of `s`.

A substring is a contiguous, non-empty sequence of characters from the original string.

If `n` is the length of `s`, every substring is identified by a pair of indices `(l, r)` satisfying:

```text
0 <= l <= r < n
```

The required answer is:

\[
\text{Answer}=\sum_{l=0}^{n-1}\sum_{r=l}^{n-1}
\operatorname{distinct}(s[l\ldots r])
\]

### Important Clarifications

- Only contiguous substrings are considered.
- The empty string is not included.
- A character contributes only once to the appeal of a particular substring, even if it appears multiple times.
- We need the sum across all substrings, not the number of distinct substrings.
- The same character can contribute to many different substrings.

---

## 3. Understanding Appeal

The appeal of a string is the number of unique characters it contains.

For example:

```text
String: "abbca"
Distinct characters: a, b, c
Appeal: 3
```

| String | Distinct Characters | Appeal |
|---|---|---:|
| `"a"` | `{a}` | 1 |
| `"aa"` | `{a}` | 1 |
| `"ab"` | `{a, b}` | 2 |
| `"aba"` | `{a, b}` | 2 |
| `"abc"` | `{a, b, c}` | 3 |
| `"aabb"` | `{a, b}` | 2 |
| `"zzzz"` | `{z}` | 1 |
| `"abca"` | `{a, b, c}` | 3 |

### Appeal Is Not the Length

For `"aaaa"`, the length is 4 but the appeal is 1.

### Appeal Is Not the Sum of Frequencies

For `"aabbbcc"`, the character frequencies are `a = 2`, `b = 3`, and `c = 2`. Its appeal is still only 3.

Each distinct character contributes exactly one to the appeal.

---

## 4. Examples

### Example 1

```text
Input:
s = "abbca"

Output:
28
```

All non-empty substrings and their appeal values:

| Substring | Appeal |
|---|---:|
| `"a"` | 1 |
| `"ab"` | 2 |
| `"abb"` | 2 |
| `"abbc"` | 3 |
| `"abbca"` | 3 |
| `"b"` | 1 |
| `"bb"` | 1 |
| `"bbc"` | 2 |
| `"bbca"` | 3 |
| `"b"` | 1 |
| `"bc"` | 2 |
| `"bca"` | 3 |
| `"c"` | 1 |
| `"ca"` | 2 |
| `"a"` | 1 |

Adding the appeal values:

```text
1 + 2 + 2 + 3 + 3
+ 1 + 1 + 2 + 3
+ 1 + 2 + 3
+ 1 + 2
+ 1
= 28
```

### Example 2

```text
Input:
s = "code"

Output:
20
```

All characters are distinct.

| Substring | Appeal |
|---|---:|
| `"c"` | 1 |
| `"co"` | 2 |
| `"cod"` | 3 |
| `"code"` | 4 |
| `"o"` | 1 |
| `"od"` | 2 |
| `"ode"` | 3 |
| `"d"` | 1 |
| `"de"` | 2 |
| `"e"` | 1 |

```text
1 + 2 + 3 + 4 + 1 + 2 + 3 + 1 + 2 + 1 = 20
```

### Example 3: All Characters Equal

```text
Input:
s = "aaa"

Output:
6
```

There are six non-empty substrings. Every one of them contains only one distinct character, so every appeal is 1.

```text
1 + 1 + 1 + 1 + 1 + 1 = 6
```

---

## 5. Constraints

```text
1 <= s.length <= 100000
s consists of lowercase English letters.
```

The number of non-empty substrings of a string of length `n` is:

\[
\frac{n(n+1)}{2}
\]

For `n = 100000`:

\[
\frac{100000\times100001}{2}=5,000,050,000
\]

More than five billion substrings may exist. An `O(n²)` algorithm is not suitable for the maximum input size.

The alphabet contains only 26 lowercase English letters, so a fixed array of size 26 is sufficient to store the previous occurrence of every character.

---

## 6. Key Observations

### Observation 1: Fixing the Ending Index

For a fixed ending index `i`, there are exactly `i + 1` substrings ending at that index:

```text
s[0...i]
s[1...i]
s[2...i]
...
s[i...i]
```

This suggests processing the string from left to right.

### Observation 2: A Character Is Counted Once Per Substring

If a substring contains `"a"` three times, its appeal includes only one contribution for `'a'`.

We must identify exactly one occurrence of each distinct character in each substring.

### Observation 3: Assign Each Character to Its First Occurrence in a Substring

For every substring and every distinct character inside it, choose the first occurrence of that character within that substring.

This gives each character-substring contribution exactly one representative index.

### Observation 4: The Previous Occurrence Controls the Left Boundary

Suppose the current character is at index `i`, and its previous occurrence is at index `prev`.

For index `i` to be the first occurrence of this character inside a substring, the substring must start strictly after `prev`.

Therefore, valid starting positions are:

```text
prev + 1, prev + 2, ..., i
```

Their count is:

\[
i-prev
\]

If the character has never appeared before, `prev = -1`, so all `i + 1` possible starting positions are valid.

### Observation 5: The Right Boundary Has an Independent Choice

The substring must include index `i`, so it may end at any position from `i` through `n - 1`.

Number of choices:

\[
n-i
\]

### Observation 6: Multiply the Two Choices

The starting and ending positions can be selected independently.

Therefore, the contribution of the character at index `i` is:

\[
\boxed{(i-prev)(n-i)}
\]

### Observation 7: Update the Last Occurrence

After processing index `i`, set:

```text
last[s[i]] = i
```

This ensures the next occurrence of the same character uses the correct previous index.

---

## 7. Approach 1: Brute Force

### Intuition

Generate every non-empty substring and maintain its distinct-character count incrementally.

For every starting position:

1. Reset a frequency array.
2. Extend the ending position.
3. When a character appears for the first time in the current substring, increase the distinct count.
4. Add the current distinct count to the answer.

This directly follows the definition of appeal.

### Algorithm

1. Initialize `answer = 0`.
2. Iterate over every starting index `left`.
3. Create a frequency array of size 26.
4. Initialize `distinct = 0`.
5. Iterate over every ending index `right`, from `left` to `n - 1`.
6. Calculate the index of `s[right]`.
7. If its frequency is zero, increment `distinct`.
8. Increase its frequency.
9. Add `distinct` to `answer`.
10. Return `answer`.

### Pseudocode

```text
function appealSum(s):
    n = length(s)
    answer = 0

    for left from 0 to n - 1:
        frequency = array of 26 zeros
        distinct = 0

        for right from left to n - 1:
            c = s[right] - 'a'

            if frequency[c] == 0:
                distinct = distinct + 1

            frequency[c] = frequency[c] + 1
            answer = answer + distinct

    return answer
```

### Dry Run: `s = "aba"`

Starting at index 0:

| Substring | Distinct Count | Added to Answer |
|---|---:|---:|
| `"a"` | 1 | 1 |
| `"ab"` | 2 | 2 |
| `"aba"` | 2 | 2 |

Starting at index 1:

| Substring | Distinct Count | Added to Answer |
|---|---:|---:|
| `"b"` | 1 | 1 |
| `"ba"` | 2 | 2 |

Starting at index 2:

| Substring | Distinct Count | Added to Answer |
|---|---:|---:|
| `"a"` | 1 | 1 |

Total:

```text
1 + 2 + 2 + 1 + 2 + 1 = 9
```

### Complexity Analysis

**Time Complexity: `O(n²)`**

There are:

\[
\frac{n(n+1)}{2}
\]

non-empty substrings. Each extension performs constant-time frequency operations.

**Space Complexity: `O(26) = O(1)`**

The frequency array always contains 26 entries.

### Advantages

- Very easy to understand.
- Directly follows the problem definition.
- Useful for checking small examples.
- Helps establish the relationship between appeal and distinct-character counting.

### Disadvantages

- Quadratic time complexity.
- Too slow for the maximum constraint.
- Repeatedly processes overlapping substrings.

**Conclusion:** This is a useful baseline, but not the recommended submission.

---

## 8. Approach 2: Contribution Counting

### Intuition

Instead of calculating the appeal of every substring, calculate how many substrings receive one unit of appeal from each character occurrence.

Consider:

```text
s = "aba"
Index: 0 1 2
       a b a
```

For the first `'a'` at index 0, its contribution is counted in substrings where it is the first `'a'`:

```text
"a"
"ab"
"aba"
```

There are 3 such substrings.

For `'b'` at index 1, its contribution is counted in:

```text
"b"
"ab"
"ba"
"aba"
```

There are 4 such substrings.

For the final `'a'` at index 2, its previous occurrence is at index 0.

Valid starting positions are 1 and 2, and the only valid ending position is 2. Therefore, the substrings assigned to this occurrence are:

```text
"ba"
"a"
```

The substring `"aba"` is excluded because it already contains an earlier `'a'` at index 0.

The contributions are:

```text
3 + 4 + 2 = 9
```

This matches the sum of all substring appeals.

### Core Formula

For a character at index `i`:

- `prev` = previous occurrence of the same character.
- `n` = length of the string.

Number of valid starting positions:

\[
i-prev
\]

Number of valid ending positions:

\[
n-i
\]

Contribution:

\[
\boxed{(i-prev)(n-i)}
\]

Add this contribution to the answer.

### Why Does This Count the First Occurrence?

A substring `[l, r]` contains index `i` as the first occurrence of its character exactly when:

\[
prev < l \leq i \leq r
\]

The condition `prev < l <= i` gives `i - prev` possible starts.

The condition `i <= r < n` gives `n - i` possible ends.

Each combination identifies one valid substring.

### Algorithm

1. Let `n` be the length of `s`.
2. Create an array `last` of size 26.
3. Initialize every entry to `-1`.
4. Initialize `answer = 0`.
5. Iterate through every index `i`.
6. Find the character index `c = s[i] - 'a'`.
7. Read `prev = last[c]`.
8. Add `(i - prev) * (n - i)` to the answer.
9. Update `last[c] = i`.
10. Return the answer.

### Pseudocode

```text
function appealSum(s):
    n = length(s)
    last = array of 26 values initialized to -1
    answer = 0

    for i from 0 to n - 1:
        c = s[i] - 'a'
        prev = last[c]

        contribution = (i - prev) * (n - i)
        answer = answer + contribution

        last[c] = i

    return answer
```

### Complexity Analysis

**Time Complexity: `O(n)`**

Every character is visited exactly once. Each iteration performs a constant number of array operations and arithmetic operations.

**Space Complexity: `O(26) = O(1)`**

The last-occurrence array contains exactly 26 entries.

### Advantages

- Linear time.
- Constant auxiliary space for the fixed alphabet.
- No substring generation.
- Easy to implement and explain.
- Suitable for the maximum input size.

**Conclusion:** This is the recommended optimal approach.

---

## 9. Mathematical Derivation

We derive the formula:

\[
(i-prev)(n-i)
\]

Let:

- `n` be the length of the string.
- `i` be the current index.
- `c = s[i]`.
- `prev` be the previous occurrence of `c` before index `i`.

### Step 1: A Substring Must Include Index `i`

A substring `[l, r]` that uses this occurrence must satisfy:

\[
l\leq i\leq r
\]

### Step 2: The Starting Position Must Be After `prev`

We assign the character's contribution to its first occurrence inside the substring.

If the substring starts at or before `prev`, it contains an earlier occurrence of the same character. Therefore, index `i` cannot be its first occurrence.

The starting position must satisfy:

\[
prev < l \leq i
\]

Possible starting positions:

```text
prev + 1, prev + 2, ..., i
```

Count:

\[
i-prev
\]

If no previous occurrence exists, `prev = -1`, giving `i + 1` valid starts.

### Step 3: Count Ending Positions

The substring must include index `i`, so:

\[
i\leq r<n
\]

Possible ending positions:

```text
i, i + 1, ..., n - 1
```

Count:

\[
n-i
\]

### Step 4: Multiply Independent Choices

Every valid starting position can be paired with every valid ending position.

Therefore:

\[
\text{contribution}(i)=(i-prev)(n-i)
\]

### Step 5: Sum Contributions

Every substring has exactly one first occurrence of each distinct character it contains.

Therefore, every distinct-character contribution is assigned to exactly one index.

The total appeal is:

\[
\boxed{
\text{Answer}=
\sum_{i=0}^{n-1}(i-prev_i)(n-i)
}
\]

Here `prev_i` is the previous occurrence of `s[i]`, or `-1` if it has not appeared before.

### Example: `s = "aba"`

| Index | Character | Previous Index | Contribution |
|---:|:---:|---:|---:|
| 0 | a | -1 | `(0 - (-1)) * (3 - 0) = 3` |
| 1 | b | -1 | `(1 - (-1)) * (3 - 1) = 4` |
| 2 | a | 0 | `(2 - 0) * (3 - 2) = 2` |

Total:

```text
3 + 4 + 2 = 9
```

This matches the sum of all substring appeals.

---

## 10. Approach 3: Dynamic Programming

### Intuition

We can also maintain the sum of the appeals of all substrings ending at the current index.

Let:

```text
endingAppeal
```

be the sum of appeals of all substrings ending at index `i`.

When we append character `c` at index `i`, every previous substring ending at `i - 1` can be extended by `c`. There is also one new substring consisting only of `c`.

Among the substrings ending at `i`, exactly `i - prev` of them do not contain an earlier occurrence of `c`. Those substrings gain one new distinct character.

Therefore:

\[
endingAppeal_i=endingAppeal_{i-1}+(i-prev)
\]

The total answer is the sum of `endingAppeal` for every index.

### Algorithm

1. Initialize `last[26]` to `-1`.
2. Initialize `endingAppeal = 0`.
3. Initialize `answer = 0`.
4. For every index `i`:
   - Find `prev = last[s[i]]`.
   - Add `i - prev` to `endingAppeal`.
   - Add `endingAppeal` to `answer`.
   - Update the last occurrence.
5. Return `answer`.

### Pseudocode

```text
function appealSum(s):
    last = array of 26 values initialized to -1
    endingAppeal = 0
    answer = 0

    for i from 0 to n - 1:
        c = s[i] - 'a'

        endingAppeal += i - last[c]
        answer += endingAppeal

        last[c] = i

    return answer
```

### Dry Run: `s = "aba"`

| Index | Character | Previous Index | Increase in Ending Appeal | Ending Appeal | Total Answer |
|---:|:---:|---:|---:|---:|---:|
| 0 | a | -1 | 1 | 1 | 1 |
| 1 | b | -1 | 2 | 3 | 4 |
| 2 | a | 0 | 2 | 5 | 9 |

The ending appeals are:

```text
End at 0: "a"        -> 1
End at 1: "ab", "b"  -> 2 + 1 = 3
End at 2: "aba", "ba", "a" -> 2 + 2 + 1 = 5
```

Total:

```text
1 + 3 + 5 = 9
```

### Complexity

- Time: `O(n)`
- Auxiliary Space: `O(26) = O(1)`

This approach is also optimal.

---

## 11. Detailed Dry Run

Consider:

```text
s = "abbca"
n = 5
```

Initialize:

```text
last = [-1, -1, -1, ..., -1]
answer = 0
```

We use:

\[
\text{contribution}=(i-prev)(n-i)
\]

### Iteration 1

```text
i = 0
s[i] = 'a'
prev = -1
```

\[
(0-(-1))(5-0)=1\times5=5
\]

Update:

```text
last['a'] = 0
answer = 5
```

### Iteration 2

```text
i = 1
s[i] = 'b'
prev = -1
```

\[
(1-(-1))(5-1)=2\times4=8
\]

Update:

```text
last['b'] = 1
answer = 13
```

### Iteration 3

```text
i = 2
s[i] = 'b'
prev = 1
```

\[
(2-1)(5-2)=1\times3=3
\]

Update:

```text
last['b'] = 2
answer = 16
```

### Iteration 4

```text
i = 3
s[i] = 'c'
prev = -1
```

\[
(3-(-1))(5-3)=4\times2=8
\]

Update:

```text
last['c'] = 3
answer = 24
```

### Iteration 5

```text
i = 4
s[i] = 'a'
prev = 0
```

\[
(4-0)(5-4)=4\times1=4
\]

Update:

```text
last['a'] = 4
answer = 28
```

### Complete Dry Run Table

| Index | Character | Previous Index | `i - prev` | `n - i` | Contribution | Running Total |
|---:|:---:|---:|---:|---:|---:|---:|
| 0 | a | -1 | 1 | 5 | 5 | 5 |
| 1 | b | -1 | 2 | 4 | 8 | 13 |
| 2 | b | 1 | 1 | 3 | 3 | 16 |
| 3 | c | -1 | 4 | 2 | 8 | 24 |
| 4 | a | 0 | 4 | 1 | 4 | 28 |

Final answer:

```text
28
```

---

## 12. Java Solutions

### Approach 1: Brute Force Enumeration

**T.C:** `O(n²)`  
**S.C:** `O(26) = O(1)`

```java
class Solution {

    public long appealSum(String s) {
        int n = s.length();
        long answer = 0;

        for (int left = 0; left < n; left++) {
            int[] freq = new int[26];
            int distinct = 0;

            for (int right = left; right < n; right++) {
                int index = s.charAt(right) - 'a';

                if (freq[index] == 0) {
                    distinct++;
                }

                freq[index]++;
                answer += distinct;
            }
        }

        return answer;
    }
}
```

### Approach 2: Contribution Counting + Last Occurrence

**T.C:** `O(n)`  
**S.C:** `O(26) = O(1)`

```java
import java.util.Arrays;

class Solution {

    public long appealSum(String s) {
        int n = s.length();

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long answer = 0;

        for (int i = 0; i < n; i++) {
            int index = s.charAt(i) - 'a';
            int previous = last[index];

            long contribution =
                (long) (i - previous) * (n - i);

            answer += contribution;
            last[index] = i;
        }

        return answer;
    }
}
```

### Approach 3: Dynamic Programming

**T.C:** `O(n)`  
**S.C:** `O(26) = O(1)`

```java
import java.util.Arrays;

class Solution {

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long endingAppeal = 0;
        long answer = 0;

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';

            endingAppeal += i - last[index];
            answer += endingAppeal;

            last[index] = i;
        }

        return answer;
    }
}
```

### Java Implementation Notes

- Use `long` for the answer.
- Cast before multiplication so the multiplication itself uses 64-bit arithmetic.
- `Arrays.fill(last, -1)` represents characters that have not appeared yet.
- A fixed-size array is simpler and faster than a map for a 26-character alphabet.

---

## 13. C++ Solutions

### Approach 1: Brute Force Enumeration

**T.C:** `O(n²)`  
**S.C:** `O(26) = O(1)`

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    long long appealSum(string s) {
        int n = (int)s.size();
        long long answer = 0;

        for (int left = 0; left < n; left++) {
            vector<int> freq(26, 0);
            int distinct = 0;

            for (int right = left; right < n; right++) {
                int index = s[right] - 'a';

                if (freq[index] == 0) {
                    distinct++;
                }

                freq[index]++;
                answer += distinct;
            }
        }

        return answer;
    }
};
```

### Approach 2: Contribution Counting + Last Occurrence

**T.C:** `O(n)`  
**S.C:** `O(26) = O(1)`

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    long long appealSum(string s) {
        int n = (int)s.size();

        vector<int> last(26, -1);
        long long answer = 0;

        for (int i = 0; i < n; i++) {
            int index = s[i] - 'a';
            int previous = last[index];

            long long contribution =
                1LL * (i - previous) * (n - i);

            answer += contribution;
            last[index] = i;
        }

        return answer;
    }
};
```

### Approach 3: Dynamic Programming

**T.C:** `O(n)`  
**S.C:** `O(26) = O(1)`

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    long long appealSum(string s) {
        vector<int> last(26, -1);

        long long endingAppeal = 0;
        long long answer = 0;

        for (int i = 0; i < (int)s.size(); i++) {
            int index = s[i] - 'a';

            endingAppeal += i - last[index];
            answer += endingAppeal;

            last[index] = i;
        }

        return answer;
    }
};
```

### C++ Implementation Notes

- Use `long long` for the answer and intermediate multiplication.
- `1LL` ensures that multiplication is performed using 64-bit arithmetic.
- `vector<int>(26, -1)` initializes every previous occurrence to `-1`.
- No sorting, set, or map is required.

---

## 14. Python Solutions

### Approach 1: Brute Force Enumeration

**T.C:** `O(n²)`  
**S.C:** `O(26) = O(1)`

```python
class Solution:

    def appealSum(self, s: str) -> int:
        n = len(s)
        answer = 0

        for left in range(n):
            freq = [0] * 26
            distinct = 0

            for right in range(left, n):
                index = ord(s[right]) - ord('a')

                if freq[index] == 0:
                    distinct += 1

                freq[index] += 1
                answer += distinct

        return answer
```

### Approach 2: Contribution Counting + Last Occurrence

**T.C:** `O(n)`  
**S.C:** `O(26) = O(1)`

```python
class Solution:

    def appealSum(self, s: str) -> int:
        n = len(s)

        last = [-1] * 26
        answer = 0

        for i, ch in enumerate(s):
            index = ord(ch) - ord('a')
            previous = last[index]

            contribution = (i - previous) * (n - i)

            answer += contribution
            last[index] = i

        return answer
```

### Approach 3: Dynamic Programming

**T.C:** `O(n)`  
**S.C:** `O(26) = O(1)`

```python
class Solution:

    def appealSum(self, s: str) -> int:
        last = [-1] * 26

        ending_appeal = 0
        answer = 0

        for i, ch in enumerate(s):
            index = ord(ch) - ord('a')

            ending_appeal += i - last[index]
            answer += ending_appeal

            last[index] = i

        return answer
```

### Python Implementation Notes

- Python integers automatically support large values.
- `last` stores the latest index for each lowercase letter.
- `enumerate` provides both the current index and character.
- The optimal implementation performs one pass through the string.

---

## 15. Correctness Proof

We prove that the contribution-counting algorithm returns the sum of the appeals of all non-empty substrings.

### Lemma 1

For a character occurrence at index `i`, let `prev` be the previous occurrence of the same character. The number of possible starting positions for substrings in which index `i` is the first occurrence of that character is exactly:

\[
i-prev
\]

**Proof:**

For index `i` to be the first occurrence of its character in a substring, the substring must not include the previous occurrence at index `prev`.

Therefore, its starting index `l` must satisfy:

\[
prev < l \leq i
\]

The valid starting positions are:

\[
prev+1, prev+2,\ldots,i
\]

There are exactly `i - prev` such positions.

If no previous occurrence exists, `prev = -1`, and there are `i + 1` valid starts, from 0 through `i`.

Hence, Lemma 1 holds.

### Lemma 2

For a fixed valid starting position, the number of possible ending positions for a substring containing index `i` is exactly:

\[
n-i
\]

**Proof:**

The substring must end at index `r` satisfying:

\[
i\leq r<n
\]

The valid ending positions are:

\[
i,i+1,\ldots,n-1
\]

There are exactly `n - i` choices.

Hence, Lemma 2 holds.

### Lemma 3

The number of substrings in which index `i` is the first occurrence of its character is:

\[
(i-prev)(n-i)
\]

**Proof:**

By Lemma 1, there are `i - prev` valid starting positions.

By Lemma 2, there are `n - i` valid ending positions for each start.

Every valid start can be paired with every valid end. Therefore, the number of such substrings is:

\[
(i-prev)(n-i)
\]

Hence, Lemma 3 holds.

### Theorem

The algorithm computes the total appeal of all non-empty substrings correctly.

**Proof:**

Consider any non-empty substring.

For every distinct character in that substring, there is exactly one first occurrence of that character within the substring.

The algorithm counts that character's contribution at precisely that first occurrence: the substring starts after the previous occurrence and ends at or after the current occurrence.

By Lemma 3, the contribution added for each index is exactly the number of substrings in which that index represents its character.

Consequently:

- Every distinct character in every substring is counted once.
- No character is counted twice in the same substring.
- No distinct-character contribution is omitted.

Summing the contributions over all indices is therefore equal to the sum of the appeals of all non-empty substrings.

Hence, the algorithm is correct.

---

## 16. Complexity Analysis

Let `n` be the length of the input string and `A` be the alphabet size.

For this problem:

```text
A = 26
```

| Approach | Time Complexity | Auxiliary Space | Suitable for Maximum Constraints? |
|---|---|---|---|
| Brute Force | `O(n²)` | `O(26)` | No |
| Contribution + Last Occurrence | `O(n + A)` | `O(A)` | Yes |
| Ending-Substring DP | `O(n + A)` | `O(A)` | Yes |

Since the alphabet size is fixed:

```text
O(n + 26) = O(n)
O(26) = O(1)
```

### Why Is the Optimal Solution Linear?

The algorithm:

1. Reads each character once.
2. Performs one lookup in a fixed-size array.
3. Calculates one contribution.
4. Updates one last-occurrence entry.

No nested loop is needed.

### Why Is a 64-Bit Answer Required?

The number of substrings alone can be:

\[
\frac{n(n+1)}{2}
\]

For `n = 100000`:

\[
5,000,050,000
\]

This already exceeds the maximum signed 32-bit integer value. The total appeal can be even larger.

Use:

| Language | Required Type |
|---|---|
| Java | `long` |
| C++ | `long long` |
| Python | `int` |

---

## 17. Edge Cases

### Case 1: Single Character

```text
s = "a"
```

Only one substring exists:

```text
"a" -> 1
```

Answer:

```text
1
```

### Case 2: All Characters Are the Same

```text
s = "aaaa"
```

Every substring has appeal 1.

Number of substrings:

\[
\frac{4\times5}{2}=10
\]

Answer:

```text
10
```

### Case 3: All Characters Are Distinct

```text
s = "abcd"
```

Every substring's appeal equals its length.

```text
1 + 2 + 3 + 4
+ 1 + 2 + 3
+ 1 + 2
+ 1
= 20
```

### Case 4: Repeated Characters at the Beginning

```text
s = "aabc"
```

The last-occurrence array correctly handles the first and later occurrences.

### Case 5: Repeated Characters at the End

```text
s = "abca"
```

The final `'a'` uses the previous `'a'` index to determine the valid starting positions.

### Case 6: Alternating Characters

```text
s = "ababab"
```

The last-occurrence array is updated after every character, so repeated alternating characters are handled naturally.

### Case 7: Maximum Length

```text
n = 100000
```

The optimal algorithm still performs only one pass and uses a fixed-size array.

---

## 18. Common Mistakes

### Mistake 1: Generating Every Substring

A nested loop over all start and end positions takes `O(n²)` time.

**Correction:** Count each character's contribution directly.

### Mistake 2: Counting Frequency Instead of Distinctness

A character appearing several times in one substring contributes only one to that substring's appeal.

**Correction:** Use the previous occurrence to identify substrings where the current occurrence is the first one.

### Mistake 3: Initializing Last Occurrences to Zero

If entries are initialized to zero, the first occurrence of a character is handled incorrectly.

**Correction:** Initialize all entries to `-1`.

### Mistake 4: Using the Wrong Formula

The correct formula is:

\[
(i-prev)(n-i)
\]

The first factor counts valid starts. The second factor counts valid ends.

### Mistake 5: Forgetting to Update the Last Occurrence

After calculating the contribution, update:

```text
last[currentCharacter] = i
```

Otherwise, later occurrences use an outdated previous index.

### Mistake 6: Using a 32-Bit Integer

The answer can exceed the 32-bit signed integer range.

**Correction:** Use `long` in Java and `long long` in C++.

### Mistake 7: Casting After Multiplication

Avoid:

```java
long contribution = (long) ((i - previous) * (n - i));
```

The multiplication may overflow before the cast.

Use:

```java
long contribution = (long) (i - previous) * (n - i);
```

### Mistake 8: Confusing First and Last Occurrence

This formula assigns each character-substring contribution to the **first occurrence of that character inside the substring**.

For a fixed index `i`, the substring must start after the previous occurrence and end at or after `i`.

That is why the formula is:

\[
(i-prev)(n-i)
\]

---

## 19. Interview Explanation

A concise interview explanation:

> The brute-force approach would enumerate every substring and count its distinct characters, which takes quadratic time. Since the string length can be up to one hundred thousand, that is too slow.
>
> Instead, I use contribution counting. Every substring contributes one to its appeal for each distinct character it contains.
>
> I assign that contribution to the first occurrence of the character within the substring. While scanning the string from left to right, I maintain the previous index of each character.
>
> For a character at index `i`, if its previous occurrence is at `prev`, the substring must start after `prev` and include `i`. There are `i - prev` possible starting positions. It can end at any position from `i` through the end of the string, giving `n - i` possible ending positions.
>
> Therefore, the contribution is `(i - prev) * (n - i)`.
>
> I add this contribution to a 64-bit answer and update the last occurrence. Each character is processed once, so the time complexity is O(n), and the last-occurrence array uses O(1) space because there are only 26 lowercase letters.

### Short Interview Version

```text
last[26] = -1
answer = 0

for i from 0 to n - 1:
    c = s[i] - 'a'
    prev = last[c]

    answer += (i - prev) * (n - i)

    last[c] = i

return answer
```

---

## 20. Key Takeaways

1. The appeal of a string is the number of distinct characters in it.
2. The answer is the sum of appeals over all non-empty substrings.
3. Enumerating all substrings is too slow for large inputs.
4. Contribution counting avoids explicit substring generation.
5. Each character-substring pair is assigned to the first occurrence of that character inside the substring.
6. The previous occurrence determines the valid starting positions.
7. The number of valid starting positions is `i - prev`.
8. The number of valid ending positions is `n - i`.
9. The contribution of index `i` is `(i - prev) * (n - i)`.
10. A 26-element last-occurrence array is sufficient.
11. The answer must use a 64-bit integer in Java and C++.
12. The optimal solution runs in `O(n)` time and `O(1)` auxiliary space.

### Final Recommended Approach

```text
last[26] = -1
answer = 0

for i from 0 to n - 1:
    c = s[i] - 'a'
    prev = last[c]

    answer += (i - prev) * (n - i)

    last[c] = i

return answer
```

**Time Complexity:** `O(n)`

**Auxiliary Space:** `O(1)`

**Recommended Technique:** Contribution Counting + Last Occurrence Tracking

---

**Problem:** [2262. Total Appeal of A String](https://leetcode.com/problems/total-appeal-of-a-string/)
