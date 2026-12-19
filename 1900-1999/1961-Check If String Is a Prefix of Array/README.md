# [1961. Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)

<p align="center">
  <a href="https://github.com/Shailendra0320"><img src="https://img.shields.io/badge/GitHub-Shailendra0320-181717?style=for-the-badge&logo=github" alt="GitHub"></a>
  <a href="https://leetcode.com/u/Shailu03/"><img src="https://img.shields.io/badge/LeetCode-Main-orange?style=for-the-badge&logo=leetcode" alt="LeetCode Main"></a>
  <a href="https://leetcode.com/u/ShailendraLeetcode03/"><img src="https://img.shields.io/badge/LeetCode-Alternate-yellow?style=for-the-badge&logo=leetcode" alt="LeetCode Alternate"></a>
  <a href="https://shailendra0320.github.io/shailendra-portfolio/"><img src="https://img.shields.io/badge/Portfolio-Visit-blue?style=for-the-badge&logo=googlechrome" alt="Portfolio"></a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=flat-square" alt="Easy">
  <img src="https://img.shields.io/badge/Topic-Array-blue?style=flat-square" alt="Array">
  <img src="https://img.shields.io/badge/Topic-String-orange?style=flat-square" alt="String">
  <img src="https://img.shields.io/badge/Technique-Two_Pointers-purple?style=flat-square" alt="Two Pointers">
</p>

---

## Table of Contents

1. [Problem Statement](#1-problem-statement)
2. [Examples](#2-examples)
3. [Constraints](#3-constraints)
4. [Understanding the Problem](#4-understanding-the-problem)
5. [Key Observations](#5-key-observations)
6. [Approach 1 — Character-by-Character Matching](#6-approach-1--character-by-character-matching)
7. [Approach 2 — Build the Prefix Using StringBuilder](#7-approach-2--build-the-prefix-using-stringbuilder)
8. [Java Solutions](#8-java-solutions)
9. [C++ Solutions](#9-c-solutions)
10. [Python Solutions](#10-python-solutions)
11. [Dry Run](#11-dry-run)
12. [Correctness Proof](#12-correctness-proof)
13. [Complexity Analysis](#13-complexity-analysis)
14. [Edge Cases](#14-edge-cases)
15. [Common Mistakes](#15-common-mistakes)
16. [Interview Explanation](#16-interview-explanation)
17. [Related Concepts](#17-related-concepts)
18. [Key Takeaways](#18-key-takeaways)

---

## 1. Problem Statement

You are given a string `s` and an array of strings `words`.

Determine whether `s` is a **prefix string** of `words`.

A string `s` is a prefix string of `words` if it can be formed by concatenating the first `k` strings in `words`, where `k` is a positive integer and does not exceed `words.length`.

In other words, there must be some valid `k` such that:

```text
s = words[0] + words[1] + ... + words[k - 1]
```

Return `true` if such a prefix exists; otherwise, return `false`.

### Important points

- We must start from `words[0]`.
- We must preserve the original order of the words.
- We cannot skip any word.
- We must use a positive number of words.
- The concatenation must be exactly equal to `s`, not merely start with `s` or contain it.

---

## 2. Examples

### Example 1

**Input:**

```text
s = "iloveleetcode"
words = ["i", "love", "leetcode", "apples"]
```

**Output:**

```text
true
```

**Explanation:**

The first three strings concatenate to form `s`:

```text
words[0] + words[1] + words[2]
= "i" + "love" + "leetcode"
= "iloveleetcode"
```

Therefore, `s` is a prefix string of `words`.

### Example 2

**Input:**

```text
s = "iloveleetcode"
words = ["apples", "i", "love", "leetcode"]
```

**Output:**

```text
false
```

**Explanation:**

The concatenation must begin with the first word, `"apples"`. It is therefore impossible to form `"iloveleetcode"` using a prefix of this array.

---

## 3. Constraints

```text
1 <= words.length <= 100
1 <= words[i].length <= 20
1 <= s.length <= 1000
words[i] and s consist of only lowercase English letters.
```

The input is small enough for a simple linear traversal. No advanced data structure or dynamic programming is required.

---

## 4. Understanding the Problem

The problem asks whether a target string can be constructed by joining a consecutive group of words starting from the first array element.

Consider:

```text
s = "applepie"

words = ["app", "le", "pie", "cake"]
```

Build the string in the given order:

```text
Start:       ""
Take "app":  "app"
Take "le":   "apple"
Take "pie":  "applepie"
```

The constructed string is now exactly equal to `s`, so the answer is `true`. The remaining word `"cake"` is irrelevant.

Now consider:

```text
s = "applepie"

words = ["app", "pie", "le", "cake"]
```

The first two words produce `"apppie"`, not `"applepie"`. We cannot skip `"pie"` and use `"le"` first, so the answer is `false`.

The key is to match the words in their original order and stop as soon as the target has either been matched or made impossible.

---

## 5. Key Observations

### Observation 1: Only prefixes of the array are allowed

Valid concatenations look like:

```text
words[0]
words[0] + words[1]
words[0] + words[1] + words[2]
...
```

A concatenation beginning at `words[1]` is not valid.

### Observation 2: The end of a word matters

It is not enough for all characters of `s` to match part of a word. The complete target string must end exactly at a word boundary.

For example:

```text
s = "abc"
words = ["ab", "cd"]
```

Although the first three characters encountered begin with `"abc"`, the third character belongs to the second word, and the complete second word would make the concatenation `"abcd"`. Therefore, the answer is `false`.

### Observation 3: A mismatch makes the answer impossible

Since the order of the words cannot change, once a character differs from the corresponding character in `s`, no later word can repair that mismatch.

We can return `false` immediately.

### Observation 4: We can stop when `s` is fully matched

If the current word finishes exactly when the last character of `s` is matched, we have found a valid prefix. We do not need to inspect any remaining words.

### Observation 5: We do not need to construct a new string

A pointer into `s` is enough. Compare each character from the words array directly against the next required character in `s`.

This gives constant auxiliary space.

---

## 6. Approach 1 — Character-by-Character Matching

<badge color="success">Recommended</badge>

### Intuition

Maintain an index `j` that represents the next character of `s` that must be matched.

Traverse every word from left to right. For each character in the current word:

1. Check whether `j` has already reached the length of `s`.
   - If yes, the current word contains an extra character after the target has ended. Return `false`.
2. Compare the current word character with `s[j]`.
   - If they differ, return `false`.
3. If they match, increment `j`.

After finishing a complete word, check whether `j == s.length()`.

- If yes, the target ended exactly at a word boundary. Return `true`.
- Otherwise, process the next word.

If all words are processed and `s` is not completely matched, return `false`.

### Algorithm

1. Initialize `j = 0`.
2. Traverse `words` in its original order.
3. For each character `ch` in the current word:
   - If `j == s.length()`, return `false`.
   - If `ch != s[j]`, return `false`.
   - Increment `j`.
4. After the complete word has been processed:
   - If `j == s.length()`, return `true`.
5. If all words are exhausted, return `false`.

### Pseudocode

```text
function isPrefixString(s, words):
    j = 0
    n = length(s)

    for each word in words:
        for each character ch in word:

            if j == n:
                return false

            if ch != s[j]:
                return false

            j = j + 1

        if j == n:
            return true

    return false
```

### Why check after completing each word?

The target must be formed by concatenating complete words. Suppose the target ends in the middle of a word. Even if all target characters matched, the unused suffix of that word would still be part of the selected array prefix.

Therefore, success is checked only after a complete word has been processed.

### Complexity

Let:

- `M` = length of `s`.
- `T` = total number of characters across all strings in `words`.

**Time Complexity:**

\[
O(\min(M,T))
\]

The algorithm compares characters only until a mismatch occurs, the target is exceeded, or all words are processed. The boundary check may perform one additional constant-time check.

**Auxiliary Space Complexity:**

\[
O(1)
\]

Only an index and loop variables are used.

---

## 7. Approach 2 — Build the Prefix Using StringBuilder

### Intuition

This approach follows the definition of the problem directly.

Maintain a string `current`, initially empty. Append each word to it in order.

After appending a word:

1. If `current` is longer than `s`, return `false`.
2. If `current` has the same length as `s`, compare the two strings:
   - If equal, return `true`.
   - Otherwise, return `false`.

If the words finish before the target is formed, return `false`.

Use `StringBuilder` in Java to avoid repeatedly creating immutable strings.

### Algorithm

1. Initialize an empty string builder.
2. Iterate through `words`.
3. Append the current word.
4. If the accumulated length is greater than `s.length()`, return `false`.
5. If the accumulated length equals `s.length()`, return whether the accumulated string equals `s`.
6. If no word boundary produces the target length, return `false`.

### Pseudocode

```text
function isPrefixString(s, words):
    current = empty string builder

    for each word in words:
        append word to current

        if length(current) > length(s):
            return false

        if length(current) == length(s):
            return current == s

    return false
```

### Complexity

Let `M` be the length of `s`.

- **Time:** `O(M)` in the worst case with an efficient append builder, because the accumulated string is never allowed to grow beyond the target length before returning.
- **Auxiliary Space:** `O(M)` for the accumulated string.

This approach is straightforward and readable, but Approach 1 is preferable when constant auxiliary space is desired.

---

## 8. Java Solutions

### Approach 1 — Character-by-Character Matching

```java
class Solution {

    // Approach-1: Character-by-Character Matching
    // T.C: O(min(M, T))
    // S.C: O(1)

    public boolean isPrefixString(String s, String[] words) {

        int j = 0;
        int n = s.length();

        for (String word : words) {

            for (int i = 0; i < word.length(); i++) {

                // The target has ended, but this word has extra characters.
                if (j == n) {
                    return false;
                }

                // Current character does not match.
                if (word.charAt(i) != s.charAt(j)) {
                    return false;
                }

                j++;
            }

            // The target must end exactly at a word boundary.
            if (j == n) {
                return true;
            }
        }

        return false;
    }
}
```

### Approach 2 — StringBuilder

```java
class Solution2 {

    // Approach-2: Build Prefix Using StringBuilder
    // T.C: O(M)
    // S.C: O(M)

    public boolean isPrefixString(String s, String[] words) {

        StringBuilder current = new StringBuilder();

        for (String word : words) {

            current.append(word);

            if (current.length() > s.length()) {
                return false;
            }

            if (current.length() == s.length()) {
                return current.toString().equals(s);
            }
        }

        return false;
    }
}
```

---

## 9. C++ Solutions

### Approach 1 — Character-by-Character Matching

```cpp
class Solution {

public:

    // Approach-1: Character-by-Character Matching
    // T.C: O(min(M, T))
    // S.C: O(1)

    bool isPrefixString(string s, vector<string>& words) {

        int j = 0;
        int n = s.size();

        for (const string& word : words) {

            for (char ch : word) {

                // The target has ended, but this word has extra characters.
                if (j == n) {
                    return false;
                }

                // Current character does not match.
                if (ch != s[j]) {
                    return false;
                }

                j++;
            }

            // The target must end exactly at a word boundary.
            if (j == n) {
                return true;
            }
        }

        return false;
    }
};
```

### Approach 2 — String Concatenation

```cpp
class Solution2 {

public:

    // Approach-2: Build Prefix Using String
    // T.C: O(M) with bounded accumulated length
    // S.C: O(M)

    bool isPrefixString(string s, vector<string>& words) {

        string current;

        for (const string& word : words) {

            current += word;

            if (current.size() > s.size()) {
                return false;
            }

            if (current.size() == s.size()) {
                return current == s;
            }
        }

        return false;
    }
};
```

---

## 10. Python Solutions

### Approach 1 — Character-by-Character Matching

```python
from typing import List

class Solution:

    # Approach-1: Character-by-Character Matching
    # T.C: O(min(M, T))
    # S.C: O(1)

    def isPrefixString(
        self,
        s: str,
        words: List[str]
    ) -> bool:

        j = 0
        n = len(s)

        for word in words:

            for ch in word:

                # The target has ended, but this word has extra characters.
                if j == n:
                    return False

                # Current character does not match.
                if ch != s[j]:
                    return False

                j += 1

            # The target must end exactly at a word boundary.
            if j == n:
                return True

        return False
```

### Approach 2 — Build Prefix Using String

```python
from typing import List

class Solution2:

    # Approach-2: Build Prefix Using String
    # T.C: O(M) in the bounded-input traversal
    # S.C: O(M)

    def isPrefixString(
        self,
        s: str,
        words: List[str]
    ) -> bool:

        current = ""

        for word in words:

            current += word

            if len(current) > len(s):
                return False

            if len(current) == len(s):
                return current == s

        return False
```

---

## 11. Dry Run

Consider:

```text
s = "iloveleetcode"

words = ["i", "love", "leetcode", "apples"]
```

### Approach 1: Character-by-character matching

Initially:

```text
j = 0
n = 13
```

| Word | Characters checked | Matched portion of `s` | `j` |
|---|---|---|---:|
| `"i"` | `i == i` | `"i"` | 1 |
| `"love"` | `l == l`, `o == o`, `v == v`, `e == e` | `"ilove"` | 5 |
| `"leetcode"` | All eight characters match | `"iloveleetcode"` | 13 |

After processing `"leetcode"`:

```text
j == n
13 == 13
```

The target is fully matched at the end of a complete word.

**Return:**

```text
true
```

The algorithm does not need to inspect `"apples"`.

### Approach 2: StringBuilder / accumulated string

| Step | Appended word | Accumulated string | Length | Decision |
|---|---|---|---:|---|
| 1 | `"i"` | `"i"` | 1 | Continue |
| 2 | `"love"` | `"ilove"` | 5 | Continue |
| 3 | `"leetcode"` | `"iloveleetcode"` | 13 | Length matches; compare |

The accumulated string equals `s`.

**Return:**

```text
true
```

---

## 12. Correctness Proof

We prove that Approach 1 returns `true` if and only if `s` can be formed by concatenating a non-empty prefix of `words`.

### Loop Invariant

Before processing each character, `j` equals the number of characters already matched, and the characters processed so far are exactly equal to the first `j` characters of `s`.

### Case 1: The algorithm returns `true`

The algorithm returns `true` only after completing a word when `j == s.length()`.

By the loop invariant, all processed characters match `s` exactly. Since words are processed from index `0` in their original order, the processed characters are the concatenation of a prefix of `words`.

The equality `j == s.length()` proves that this concatenation has exactly the same characters and length as `s`.

Therefore, `s` is a prefix string of `words`.

### Case 2: The algorithm returns `false` due to a mismatch

If a character in a word differs from the corresponding character in `s`, every prefix containing that word has the same mismatch at that position. Later words cannot change the already processed characters.

Thus, no valid prefix can form `s`.

### Case 3: The algorithm returns `false` because the words end

If all words are processed but `j < s.length()`, some characters of `s` remain unmatched. No prefix of the available array can form the complete target.

### Case 4: The target ends before the current word ends

If `j == s.length()` before all characters of the current word have been processed, the selected prefix would contain extra characters. The concatenation would be longer than `s`, so it cannot be equal to `s`.

All possible outcomes are handled correctly. Hence, the algorithm is correct.

---

## 13. Complexity Analysis

Let:

- `M` = length of target string `s`.
- `T` = sum of the lengths of all strings in `words`.

### Approach 1 — Character-by-Character Matching

| Complexity | Value | Explanation |
|---|---|---|
| Time | `O(min(M, T))` | At most the target's characters are matched; processing stops on mismatch or at a word boundary. |
| Auxiliary Space | `O(1)` | Only a few integer and character variables are used. |

### Approach 2 — Build the Prefix

| Complexity | Value | Explanation |
|---|---|---|
| Time | `O(M)` | The accumulated string is bounded by the target length before the method returns. |
| Auxiliary Space | `O(M)` | The accumulated prefix can contain up to `M` characters. |

### Comparison

| Feature | Approach 1 | Approach 2 |
|---|---|---|
| Main technique | Direct matching | String construction |
| Creates a new string | No | Yes |
| Time | `O(min(M, T))` | `O(M)` |
| Auxiliary space | `O(1)` | `O(M)` |
| Readability | Simple | Very simple |
| Recommendation | **Best** | Alternative |

---

## 14. Edge Cases

| Scenario | `s` | `words` | Expected |
|---|---|---|---|
| Target matches first word | `"hello"` | `["hello", "world"]` | `true` |
| Target matches multiple words | `"helloworld"` | `["hello", "world"]` | `true` |
| First word differs | `"hello"` | `["world", "hello"]` | `false` |
| All words are too short | `"helloworld"` | `["hello"]` | `false` |
| First word is longer than target | `"cat"` | `["cats", "dog"]` | `false` |
| Mismatch in a later word | `"abcd"` | `["ab", "dc"]` | `false` |
| Extra words after a valid prefix | `"abc"` | `["a", "b", "c", "xyz"]` | `true` |
| Target ends inside a word | `"abc"` | `["ab", "cd"]` | `false` |

### Important edge case: Target ends inside a word

```text
s = "abc"
words = ["ab", "cd"]
```

After matching `"ab"`, the next word begins with `'c'`, which matches the last character of `s`. However, the word also contains `'d'`.

The target does not end at a word boundary, so the answer is `false`.

---

## 15. Common Mistakes

### Mistake 1: Starting from an arbitrary word

Incorrect idea:

```text
words[1] + words[2]
```

The definition requires the first `k` words, beginning at index `0`.

### Mistake 2: Allowing skipped words

If one word does not match, we cannot skip it and try the next word. The order and continuity are mandatory.

### Mistake 3: Returning true as soon as all target characters match inside a word

The target must end at the boundary of a complete word. If the current word has remaining characters, the concatenation is too long.

### Mistake 4: Forgetting the final unmatched characters

If all words are processed but the pointer has not reached `s.length()`, return `false`.

### Mistake 5: Checking only the total length

Equal total lengths do not guarantee equal strings.

For example:

```text
s = "abcd"
words = ["ab", "dc"]
```

Both have total length four, but the concatenation is `"abdc"`, so the answer is `false`.

---

## 16. Interview Explanation

A concise explanation for an interview:

> I use a pointer to track the next character of the target string that needs to be matched. I traverse the words in order and compare every character with the target. If a mismatch occurs, or the target ends before the current word is complete, I return false. After finishing each complete word, if the pointer reaches the target's length, I return true. If all words are exhausted first, I return false. This approach takes linear time in the number of characters examined and uses constant auxiliary space.

### Why is a greedy scan sufficient?

There is no choice about which word or character to process next. The array order is fixed. At every position, the current character either matches the required target character or makes the answer impossible.

Therefore, a single left-to-right scan is sufficient.

### Why is dynamic programming unnecessary?

There are no overlapping subproblems and no alternative paths to explore. The required sequence is fixed, so dynamic programming would add unnecessary complexity.

---

## 17. Related Concepts

- Array traversal
- String traversal
- Prefix matching
- Two pointers
- Simulation
- Character comparison
- Early termination
- StringBuilder
- Greedy validation

---

## 18. Key Takeaways

1. A prefix of an array must begin at index `0`.
2. The words must be used in their original order.
3. The target must end exactly at a word boundary.
4. A character mismatch makes the answer impossible immediately.
5. Direct character matching avoids creating an additional string.
6. The optimal approach uses `O(1)` auxiliary space.

### Final Recommendation

Use **Approach 1 — Character-by-Character Matching** for the LeetCode submission.

```text
Time Complexity:  O(min(M, T))
Space Complexity: O(1)
```

It is optimal, easy to explain, and directly checks the definition of a prefix string.

---

## Reference

- [LeetCode 1961 — Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)
- [LeetCode Editorial — Character-by-Character Comparison](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/editorial/)
