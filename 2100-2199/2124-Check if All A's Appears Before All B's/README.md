# 2124. Check if All A's Appears Before All B's — Linear Scan, State Tracking & String Validation

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

**LeetCode:** [2124. Check if All A's Appears Before All B's](https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/)  
**Difficulty:** Easy  
**Primary Pattern:** String  
**Core Technique:** Linear Scan + State Tracking  
**Recommended Approach:** One-Pass State Tracking

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Examples](#3-examples)
4. [Constraints](#4-constraints)
5. [Understanding the Requirement](#5-understanding-the-requirement)
6. [Key Observation](#6-key-observation)
7. [Approach 1 — One-Pass State Tracking](#7-approach-1--one-pass-state-tracking)
8. [Approach 2 — First B Position](#8-approach-2--first-b-position)
9. [Approach 3 — Last A and First B](#9-approach-3--last-a-and-first-b)
10. [Pseudocode](#10-pseudocode)
11. [Flowcharts](#11-flowcharts)
12. [Dry Runs](#12-dry-runs)
13. [Correctness Proof](#13-correctness-proof)
14. [Complexity Analysis](#14-complexity-analysis)
15. [Java Solution](#15-java-solution)
16. [C++ Solution](#16-c-solution)
17. [Python Solution](#17-python-solution)
18. [Common Mistakes](#18-common-mistakes)
19. [Edge Cases](#19-edge-cases)
20. [Testing Checklist](#20-testing-checklist)
21. [Interview Explanation](#21-interview-explanation)
22. [Key Takeaways](#22-key-takeaways)
23. [Related Concepts](#23-related-concepts)
24. [Repository Structure](#24-repository-structure)
25. [VS Code Setup](#25-vs-code-setup)
26. [Git Upload Commands](#26-git-upload-commands)

---

# 1. Problem Overview

We are given a string `s` that contains only the characters `'a'` and `'b'`.

We need to determine whether every occurrence of `'a'` appears before every occurrence of `'b'`.

In other words, the string must have this structure:

```text
zero or more 'a' characters + zero or more 'b' characters
```

A valid string can look like:

```text
""
"a"
"aaaa"
"b"
"bbbb"
"aaabbb"
"ab"
```

An invalid string contains at least one `'a'` that appears after a `'b'`.

Examples:

```text
"b a"  -> invalid
"aba"  -> invalid
"baaa" -> invalid
```

The main challenge is simply to identify whether the transition from `'a'` to `'b'` ever reverses.

---

# 2. Problem Statement

Given a string `s` consisting only of `'a'` and `'b'`, return `true` if all occurrences of `'a'` appear before all occurrences of `'b'` in the string.

Otherwise, return `false`.

The string is valid when no `'a'` occurs after the first `'b'`.

---

# 3. Examples

## Example 1

**Input**
```text
s = "aaabbb"
```

**Output**
```text
true
```

**Explanation**

All `'a'` characters appear before all `'b'` characters.

The string follows the required pattern:

```text
aaa | bbb
```

There is no `'a'` after a `'b'`.

## Example 2

**Input**
```text
s = "abab"
```

**Output**
```text
false
```

**Explanation**

The first `'b'` appears at index `1`, but another `'a'` appears at index `2`.

Therefore, an `'a'` appears after a `'b'`, violating the condition.

## Example 3

**Input**
```text
s = "bbb"
```

**Output**
```text
true
```

**Explanation**

There are no `'a'` characters. The condition is satisfied vacuously.

## Example 4

**Input**
```text
s = "aaa"
```

**Output**
```text
true
```

**Explanation**

There are no `'b'` characters, so no `'a'` can appear after a `'b'`.

---

# 4. Constraints

```text
1 <= s.length <= 100

s[i] is either 'a' or 'b'.
```

## 4.1 Constraint Analysis

- The input contains only two possible characters.
- The string length is small, but a linear scan is still the simplest and most efficient solution.
- We do not need sorting, extra arrays, or a complex data structure.
- A constant number of variables is sufficient.

---

# 5. Understanding the Requirement

The condition does **not** require both characters to be present.

All of the following are valid:

```text
"a"
"aaaa"
"b"
"bbbb"
"ab"
"aaabbb"
```

The only forbidden pattern is an `'a'` appearing after an earlier `'b'`.

## 5.1 Valid Pattern

```text
a a a a b b b b
          ^
     transition
```

Once we encounter the first `'b'`, every remaining character must also be `'b'`.

## 5.2 Invalid Pattern

```text
a a b b a b
        ^
   invalid 'a'
```

The `'a'` at the marked position occurs after a `'b'`.

## 5.3 Equivalent Conditions

The string is valid if and only if any one of these equivalent statements is true:

1. No `'a'` occurs after the first `'b'`.
2. There is no adjacent substring `"ba"`.
3. The last occurrence of `'a'` is before the first occurrence of `'b'`, whenever both exist.
4. The string consists of zero or more `'a'` characters followed by zero or more `'b'` characters.

These equivalent forms lead to several simple implementations.

---

# 6. Key Observation

The important observation is:

> After the first `'b'` has appeared, encountering an `'a'` makes the string invalid.

We only need to remember whether a `'b'` has already been seen.

Use a boolean variable:

```text
seenB = false
```

Traverse the string from left to right.

- If the current character is `'b'`, set `seenB = true`.
- If the current character is `'a'` and `seenB` is already true, return `false`.
- If the traversal finishes without finding such an `'a'`, return `true`.

This gives an `O(n)` time and `O(1)` auxiliary-space solution.

---

# 7. Approach 1 — One-Pass State Tracking

<badge color="success">Recommended</badge>

**Technique:** Linear Scan + Boolean State

## 7.1 Intuition

We process the string from left to right.

Before seeing the first `'b'`, any character is valid because the only possible character before it is `'a'` or another `'b'` that starts the suffix.

Once we see a `'b'`, we enter the `'b'` section.

If an `'a'` appears after that point, the required order is broken.

We do not need to store the position of the first `'b'`. A boolean flag is enough.

## 7.2 Algorithm

1. Initialize `seenB = false`.
2. Traverse every character in `s`.
3. If the current character is `'b'`, set `seenB = true`.
4. Otherwise, the current character is `'a'`.
5. If `seenB == true`, return `false`.
6. If the loop finishes, return `true`.

## 7.3 Why Does This Work?

The flag represents whether the string has entered its `'b'` section.

Before the first `'b'`, every `'a'` is allowed.

After the first `'b'`, only `'b'` is allowed.

Therefore, the first occurrence of an `'a'` while `seenB` is true proves that the string is invalid.

## 7.4 Example

```text
s = "aaabb"
```

| Index | Character | `seenB` before | Action | Result |
|---:|:---:|:---:|---|---|
| 0 | a | false | No violation | Continue |
| 1 | a | false | No violation | Continue |
| 2 | a | false | No violation | Continue |
| 3 | b | false | Set `seenB = true` | Continue |
| 4 | b | true | Still valid | Continue |

The traversal finishes, so return:

```text
true
```

## 7.5 Invalid Example

```text
s = "aabab"
```

| Index | Character | `seenB` before | Action |
|---:|:---:|:---:|---|
| 0 | a | false | Continue |
| 1 | a | false | Continue |
| 2 | b | false | Set `seenB = true` |
| 3 | a | true | Violation found |

Return:

```text
false
```

## 7.6 Complexity

Let `n` be the length of the string.

- **Time Complexity:** `O(n)` — each character is visited at most once.
- **Space Complexity:** `O(1)` — only one boolean variable is used.

---

# 8. Approach 2 — First B Position

**Technique:** Find + Linear Scan

## 8.1 Intuition

The first `'b'` marks the beginning of the suffix where only `'b'` characters are allowed.

Find the index of the first `'b'`.

Then inspect every character from that position onward.

If any `'a'` appears, the string is invalid.

If no `'a'` appears in that suffix, the string is valid.

## 8.2 Algorithm

1. Find the first index of `'b'`.
2. If no `'b'` exists, return `true`.
3. Traverse from the first `'b'` to the end.
4. If an `'a'` is found, return `false`.
5. Otherwise, return `true`.

## 8.3 Example

```text
s = "aaababb"
```

The first `'b'` is at index `3`.

```text
a a a | b a b b
        ^
   first 'b'
```

The suffix contains an `'a'`.

Therefore:

```text
return false
```

## 8.4 Complexity

- **Time Complexity:** `O(n)` — finding the first `'b'` and checking the suffix take at most linear time.
- **Space Complexity:** `O(1)` — no additional data structure is required.

---

# 9. Approach 3 — Last A and First B

**Technique:** Character Position Comparison

## 9.1 Intuition

For all `'a'` characters to appear before all `'b'` characters, the last `'a'` must occur before the first `'b'`.

Let:

```text
lastA  = index of the last 'a'
firstB = index of the first 'b'
```

The condition is:

```text
lastA < firstB
```

If there is no `'a'` or no `'b'`, the string is automatically valid.

## 9.2 Algorithm

1. Find the last index of `'a'`.
2. Find the first index of `'b'`.
3. If either character does not exist, return `true`.
4. Otherwise, return whether `lastA < firstB`.

## 9.3 Example

```text
s = "aaabbb"
```

```text
lastA  = 2
firstB = 3
```

Since:

```text
2 < 3
```

Return:

```text
true
```

Invalid example:

```text
s = "ababa"
```

```text
lastA  = 4
firstB = 1
```

Since:

```text
4 < 1
```

is false, return `false`.

## 9.4 Complexity

- **Time Complexity:** `O(n)` — finding the first and last positions takes linear time.
- **Space Complexity:** `O(1)` — only two integer positions are stored.

---

# 10. Pseudocode

## 10.1 Approach 1 — State Tracking

```text
function checkString(s):

    seenB = false

    for character in s:

        if character == 'b':
            seenB = true

        else if seenB == true:
            return false

    return true
```

## 10.2 Approach 2 — First B Position

```text
function checkString(s):

    firstB = indexOfFirst('b')

    if firstB does not exist:
        return true

    for i from firstB to length(s) - 1:

        if s[i] == 'a':
            return false

    return true
```

## 10.3 Approach 3 — Position Comparison

```text
function checkString(s):

    lastA = lastIndexOf('a')
    firstB = firstIndexOf('b')

    if lastA does not exist:
        return true

    if firstB does not exist:
        return true

    return lastA < firstB
```

---

# 11. Flowcharts

## 11.1 Approach 1 — One-Pass State Tracking

```mermaid
flowchart TD
    A([Start]) --> B[Initialize seenB = false]
    B --> C[Read next character]
    C --> D{More characters?}
    D -- No --> E([Return true])
    D -- Yes --> F{Character is b?}
    F -- Yes --> G[Set seenB = true]
    G --> C
    F -- No --> H{seenB is true?}
    H -- Yes --> I([Return false])
    H -- No --> C
```

## 11.2 Approach 2 — First B Position

```mermaid
flowchart TD
    A([Start]) --> B[Find first occurrence of b]
    B --> C{Was b found?}
    C -- No --> D([Return true])
    C -- Yes --> E[Scan from first b to end]
    E --> F{Character is a?}
    F -- Yes --> G([Return false])
    F -- No --> H{More characters?}
    H -- Yes --> E
    H -- No --> I([Return true])
```

## 11.3 Approach 3 — Position Comparison

```mermaid
flowchart TD
    A([Start]) --> B[Find last index of a]
    B --> C[Find first index of b]
    C --> D{Either character missing?}
    D -- Yes --> E([Return true])
    D -- No --> F{lastA < firstB?}
    F -- Yes --> G([Return true])
    F -- No --> H([Return false])
```

---

# 12. Dry Runs

## 12.1 Dry Run 1 — All A's Before All B's

**Input**

```text
s = "aaabbb"
```

Initial state:

```text
seenB = false
```

| Index | Character | State before | Operation | State after |
|---:|:---:|:---:|---|:---:|
| 0 | a | false | No `b` has appeared | false |
| 1 | a | false | No `b` has appeared | false |
| 2 | a | false | No `b` has appeared | false |
| 3 | b | false | Mark that `b` is seen | true |
| 4 | b | true | Valid `b` after `b` | true |
| 5 | b | true | Valid `b` after `b` | true |

No invalid character is found.

**Output**

```text
true
```

## 12.2 Dry Run 2 — A Appears After B

**Input**

```text
s = "abab"
```

Initial state:

```text
seenB = false
```

| Index | Character | State before | Operation |
|---:|:---:|:---:|---|
| 0 | a | false | Continue |
| 1 | b | false | Set `seenB = true` |
| 2 | a | true | Invalid ordering |

The character at index `2` is `'a'`, but a `'b'` has already appeared.

**Output**

```text
false
```

The algorithm can stop immediately when the violation is found.

## 12.3 Dry Run 3 — Only B's

**Input**

```text
s = "bbbb"
```

Every character is `'b'`.

The flag becomes true at the first character and remains true.

No `'a'` appears after it.

**Output**

```text
true
```

## 12.4 Dry Run 4 — Only A's

**Input**

```text
s = "aaaa"
```

The flag is never set to true.

No violation occurs.

**Output**

```text
true
```

## 12.5 Dry Run 5 — Transition at the Beginning

**Input**

```text
s = "baaa"
```

At index `0`, the algorithm sees `'b'` and sets `seenB = true`.

At index `1`, it sees `'a'`.

An `'a'` appears after a `'b'`.

**Output**

```text
false
```

---

# 13. Correctness Proof

We prove that the one-pass state-tracking algorithm returns `true` if and only if all `'a'` characters appear before all `'b'` characters.

## Invariant

After processing the first `i` characters:

- `seenB` is true if and only if at least one `'b'` has appeared among those characters.
- If the algorithm has not returned `false`, no `'a'` has appeared after any previously encountered `'b'`.

## Case 1 — The Algorithm Returns False

The algorithm returns `false` only when:

```text
current character == 'a'
and
seenB == true
```

Because `seenB` is true, some earlier character was `'b'`.

Therefore, the current `'a'` appears after an earlier `'b'`.

This violates the required ordering.

Hence, returning `false` is correct.

## Case 2 — The Algorithm Returns True

The algorithm returns `true` only after processing every character without finding an `'a'` after a `'b'`.

Therefore, once the first `'b'` appears, every remaining character must be `'b'`.

All `'a'` characters consequently appear before all `'b'` characters.

Hence, returning `true` is correct.

## Theorem

The algorithm returns `true` exactly when the input string satisfies the required ordering condition. Therefore, the algorithm is correct.

---

# 14. Complexity Analysis

Let `n` be the length of the input string.

## 14.1 Approach 1 — One-Pass State Tracking

Each character is visited at most once.

```text
Time Complexity:  O(n)
Space Complexity: O(1)
```

## 14.2 Approach 2 — First B Position

Finding the first `'b'` takes at most `O(n)` time. Scanning the suffix takes at most another `O(n)` time.

```text
Time Complexity:  O(n)
Space Complexity: O(1)
```

## 14.3 Approach 3 — Last A and First B

Finding the first and last positions requires at most linear scans.

```text
Time Complexity:  O(n)
Space Complexity: O(1)
```

## 14.4 Comparison

| Approach | Main idea | Time | Auxiliary Space |
|---|---|---:|---:|
| 1. State Tracking | Remember whether `b` has appeared | `O(n)` | `O(1)` |
| 2. First B Position | Validate the suffix beginning at first `b` | `O(n)` | `O(1)` |
| 3. Position Comparison | Compare last `a` with first `b` | `O(n)` | `O(1)` |

**Best choice:** Approach 1. It is a single straightforward pass, can stop early, and uses constant extra space.

---

# 15. Java Solution

## Approach 1 — One-Pass State Tracking

**T.C:** `O(n)`  
**S.C:** `O(1)`

```java
class Solution {
    public boolean checkString(String s) {
        boolean seenB = false;

        for (char ch : s.toCharArray()) {
            if (ch == 'b') {
                seenB = true;
            } else if (seenB) {
                return false;
            }
        }

        return true;
    }
}
```

## Approach 2 — First B Position

**T.C:** `O(n)`  
**S.C:** `O(1)`

```java
class Solution2 {
    public boolean checkString(String s) {
        int firstB = s.indexOf('b');

        if (firstB == -1) {
            return true;
        }

        for (int i = firstB; i < s.length(); i++) {
            if (s.charAt(i) == 'a') {
                return false;
            }
        }

        return true;
    }
}
```

## Approach 3 — Last A and First B

**T.C:** `O(n)`  
**S.C:** `O(1)`

```java
class Solution3 {
    public boolean checkString(String s) {
        int lastA = s.lastIndexOf('a');
        int firstB = s.indexOf('b');

        return lastA == -1 || firstB == -1 || lastA < firstB;
    }
}
```

**Java submission note:** LeetCode expects the class name `Solution`. Submit one approach at a time. The additional classes are provided to keep the alternatives together for learning.

---

# 16. C++ Solution

## Approach 1 — One-Pass State Tracking

**T.C:** `O(n)`  
**S.C:** `O(1)`

```cpp
class Solution {
public:
    bool checkString(string s) {
        bool seenB = false;

        for (char ch : s) {
            if (ch == 'b') {
                seenB = true;
            }
            else if (seenB) {
                return false;
            }
        }

        return true;
    }
};
```

## Approach 2 — First B Position

**T.C:** `O(n)`  
**S.C:** `O(1)`

```cpp
class Solution2 {
public:
    bool checkString(string s) {
        int firstB = s.find('b');

        if (firstB == string::npos) {
            return true;
        }

        for (int i = firstB; i < (int)s.size(); i++) {
            if (s[i] == 'a') {
                return false;
            }
        }

        return true;
    }
};
```

## Approach 3 — Last A and First B

**T.C:** `O(n)`  
**S.C:** `O(1)`

```cpp
class Solution3 {
public:
    bool checkString(string s) {
        int lastA = s.rfind('a');
        int firstB = s.find('b');

        if (lastA == string::npos || firstB == string::npos) {
            return true;
        }

        return lastA < firstB;
    }
};
```

**C++ submission note:** Submit one class named `Solution` at a time. The `Solution2` and `Solution3` versions are alternative implementations.

---

# 17. Python Solution

## Approach 1 — One-Pass State Tracking

**T.C:** `O(n)`  
**S.C:** `O(1)`

```python
class Solution:
    def checkString(self, s: str) -> bool:
        seen_b = False

        for ch in s:
            if ch == 'b':
                seen_b = True
            elif seen_b:
                return False

        return True
```

## Approach 2 — First B Position

**T.C:** `O(n)`  
**S.C:** `O(1)`

```python
class Solution2:
    def checkString(self, s: str) -> bool:
        first_b = s.find('b')

        if first_b == -1:
            return True

        for i in range(first_b, len(s)):
            if s[i] == 'a':
                return False

        return True
```

## Approach 3 — Last A and First B

**T.C:** `O(n)`  
**S.C:** `O(1)`

```python
class Solution3:
    def checkString(self, s: str) -> bool:
        last_a = s.rfind('a')
        first_b = s.find('b')

        return last_a == -1 or first_b == -1 or last_a < first_b
```

**Python submission note:** Submit the desired implementation using the class name `Solution`. The other class names are included to show alternative approaches together.

---

# 18. Common Mistakes

## Mistake 1 — Checking Only the First Character

A string beginning with `'a'` is not necessarily valid.

For example:

```text
"ababa"
```

It begins with `'a'`, but it contains an `'a'` after a `'b'`.

**Correct approach:** Scan the entire string or compare the first `'b'` with the last `'a'`.

## Mistake 2 — Requiring Both Characters to Exist

These strings are valid:

```text
"aaaa"
"bbbb"
```

Do not return `false` merely because one character is missing.

## Mistake 3 — Returning True Immediately After Finding B

Finding a `'b'` does not guarantee that the remaining suffix is valid.

For example:

```text
"abba"
```

The final `'a'` makes the string invalid.

## Mistake 4 — Reversing the Condition

The invalid condition is:

```text
seenB == true and current character == 'a'
```

It is not invalid to encounter a `'b'` after an `'a'`.

## Mistake 5 — Using Sorting

Sorting the string would destroy its original order and cannot tell us whether the original string was valid.

A direct scan is sufficient.

## Mistake 6 — Using Nested Loops

Checking every pair of positions is unnecessary.

One pass is enough.

## Mistake 7 — Incorrect Position Comparison

The correct comparison is:

```text
lastA < firstB
```

If both characters exist and `lastA == firstB` is impossible because one position cannot contain both characters.

If either character is missing, the result is `true`.

---

# 19. Edge Cases

| Input | Output | Reason |
|---|---|---|
| `"a"` | `true` | Only `a` |
| `"b"` | `true` | Only `b` |
| `"aaaa"` | `true` | No `b` appears |
| `"bbbb"` | `true` | No `a` appears |
| `"ab"` | `true` | Correct transition |
| `"aabb"` | `true` | All `a` characters precede `b` |
| `"aaabbb"` | `true` | Valid grouped sequence |
| `"ba"` | `false` | `a` appears after `b` |
| `"aba"` | `false` | Final `a` violates ordering |
| `"abba"` | `false` | Final `a` violates ordering |
| `"baba"` | `false` | `a` appears after the first `b` |
| `"abab"` | `false` | Second character transition is reversed |

## 19.1 Boundary Cases

### First Character Is B

```text
s = "baaa"
```

The first `'b'` appears immediately. Any later `'a'` makes the string invalid.

### Last Character Is A

If the string contains a `'b'` before its final `'a'`, it is invalid.

Example:

```text
s = "bbba"
```

### Transition Between the Two Characters

```text
s = "aaaaabbbbb"
```

This is valid because there is exactly one transition from `'a'` to `'b'`.

---

# 20. Testing Checklist

- [ ] A string containing only `'a'` returns `true`.
- [ ] A string containing only `'b'` returns `true`.
- [ ] A valid `a...ab...b` string returns `true`.
- [ ] A string beginning with `'b'` and followed by `'a'` returns `false`.
- [ ] A string with an `'a'` after the first `'b'` returns `false`.
- [ ] The algorithm handles a transition at the first possible position.
- [ ] The algorithm handles a transition at the last possible position.
- [ ] The algorithm stops as soon as an invalid character is found.
- [ ] No sorting or extra collection is used.
- [ ] Auxiliary space remains `O(1)`.

---

# 21. Interview Explanation

A concise explanation:

> We need to check whether all `a` characters appear before all `b` characters. I use a boolean variable `seenB` to track whether I have encountered a `b`.
>
> I traverse the string once. Whenever I see a `b`, I set `seenB` to true. If I later encounter an `a` while `seenB` is true, the ordering is invalid, so I return false immediately.
>
> If the traversal completes without finding such a character, I return true.
>
> Every character is processed at most once, so the time complexity is `O(n)`, and only one boolean variable is used, so the auxiliary space complexity is `O(1)`.

## 21.1 Interview Follow-Up Questions

**Q1. Why is one boolean variable sufficient?**

We only need to know whether a `'b'` has appeared. The exact position is unnecessary.

**Q2. What is the invalid condition?**

An `'a'` is encountered after at least one `'b'`.

**Q3. Can a string containing only `'b'` be valid?**

Yes. There is no `'a'` that violates the ordering.

**Q4. Can a string containing only `'a'` be valid?**

Yes. There is no `'b'` that starts a suffix.

**Q5. Can we solve it using indices?**

Yes. Find the last `'a'` and the first `'b'`. If either is absent, return true; otherwise, check whether `lastA < firstB`.

**Q6. Can we solve it in constant time?**

Not in general, because an invalid character may occur at any position. In the worst case, every character must be inspected, so the time complexity is `O(n)`.

**Q7. Can the algorithm stop early?**

Yes. It can return false as soon as it finds an `'a'` after a previously seen `'b'`.

---

# 22. Key Takeaways

1. The required pattern is zero or more `'a'` characters followed by zero or more `'b'` characters.
2. The first `'b'` marks the beginning of the suffix.
3. No `'a'` is allowed after that point.
4. A boolean variable is enough to track whether a `'b'` has appeared.
5. The string can contain only `'a'` or only `'b'` and still be valid.
6. The problem can also be solved by comparing the last `'a'` position with the first `'b'` position.
7. The optimal solution takes `O(n)` time and `O(1)` auxiliary space.

---

# 23. Related Concepts

| Concept | Connection |
|---|---|
| String Traversal | Process characters from left to right |
| State Tracking | Maintain whether a condition has already occurred |
| Two-Pointer Thinking | Compare positions of two character types |
| Early Termination | Stop when an invalid condition is found |
| Invariant | Maintain a property throughout traversal |
| Pattern Validation | Check whether a string follows a required structure |

## 23.1 Generalization

The same technique works for strings that must follow a two-phase pattern:

```text
X...XY...Y
```

For example:

- All zeros before all ones.
- All opening-phase symbols before closing-phase symbols.
- All low-priority tasks before high-priority tasks in a fixed sequence.
- A sequence that permits only one transition from state A to state B.

The general rule is:

> Once the sequence enters the second phase, it must never return to the first phase.

---

# 24. Repository Structure

```text
C:\Leetcode_Solutions
│
└── 2100-2199
    │
    └── 2124-Check if All A's Appears Before All B's
        │
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```

## File Responsibilities

| File | Purpose |
|---|---|
| `README.md` | Problem explanation, approaches, flowcharts, dry runs, proof and complexity |
| `Solution.java` | Java implementations |
| `Solution.cpp` | C++ implementations |
| `Solution.py` | Python implementations |

---

# 25. VS Code Setup

Open PowerShell and run:

```powershell
cd C:\Leetcode_Solutions

mkdir "2100-2199"
cd "2100-2199"

mkdir "2124-Check if All A's Appears Before All B's"
cd "2124-Check if All A's Appears Before All B's"

ni README.md
ni Solution.java
ni Solution.cpp
ni Solution.py

code .
```

If the `2100-2199` folder already exists, skip its `mkdir` command and directly enter it.

---

# 26. Git Upload Commands

After adding the README and all three solution files:

```powershell
cd C:\Leetcode_Solutions

git status

git add "2100-2199/2124-Check if All A's Appears Before All B's"

git status

git commit -m "Add solutions for LeetCode 2124"

git push origin main
```

---

## Final Summary

| Property | Result |
|---|---|
| Problem | 2124. Check if All A's Appears Before All B's |
| Difficulty | Easy |
| Main pattern | String |
| Recommended technique | One-Pass State Tracking |
| Alternative techniques | First B Position; Last A vs. First B |
| Time complexity | `O(n)` |
| Auxiliary space | `O(1)` |

**Final intuition:** Once the first `'b'` appears, only `'b'` characters are allowed. If an `'a'` appears afterward, return `false`; otherwise, return `true`.
