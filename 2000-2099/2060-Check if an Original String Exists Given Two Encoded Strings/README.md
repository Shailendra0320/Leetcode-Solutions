# [2060. Check if an Original String Exists Given Two Encoded Strings](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/)

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)
![Topic](https://img.shields.io/badge/Topic-String-blue)
![Topic](https://img.shields.io/badge/Topic-Dynamic%20Programming-purple)
![Technique](https://img.shields.io/badge/Technique-Memoized%20DFS-orange)
![Languages](https://img.shields.io/badge/Languages-Java%20%7C%20C%2B%2B%20%7C%20Python-informational)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Statement](#1-problem-statement)
2. [Examples](#2-examples)
3. [Constraints](#3-constraints)
4. [Understanding the Encoding](#4-understanding-the-encoding)
5. [Key Observation](#5-key-observation)
6. [State Design](#6-state-design)
7. [Approach 1: DFS with Memoization and Length Difference](#7-approach-1-dfs-with-memoization-and-length-difference)
8. [Approach 2: Bottom-Up Dynamic Programming](#8-approach-2-bottom-up-dynamic-programming)
9. [Detailed Transition Derivation](#9-detailed-transition-derivation)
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

An original string consists only of lowercase English letters. It can be encoded using the following process:

1. Split the original string into a sequence of non-empty substrings.
2. Choose any number of those substrings, possibly none.
3. Replace each chosen substring with its length written as a decimal string.
4. Concatenate all remaining letters and encoded lengths in their original order.

You are given two encoded strings, `s1` and `s2`. Each contains lowercase English letters and digits from `1` to `9`.

Return `true` if there exists at least one original string that could produce both `s1` and `s2`. Otherwise, return `false`.

**Important:** A sequence of digits can be interpreted in multiple ways. For example, `"123"` can represent:

- `1 + 2 + 3 = 6` wildcard characters.
- `12 + 3 = 15` wildcard characters.
- `1 + 23 = 24` wildcard characters.
- `123` wildcard characters.

Each numeric interpretation represents an unknown sequence of lowercase letters of that length.

**Official problem:** [LeetCode 2060 — Check if an Original String Exists Given Two Encoded Strings](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/)

---

## 2. Examples

### Example 1

**Input:**

```text
s1 = "internationalization"
s2 = "i18n"
```

**Output:**

```text
true
```

**Explanation:**

Both strings can represent the original string `"internationalization"`.

For `s1`, the original string is kept as it is.

For `s2`:

```text
"i" + "18" + "n"
```

The number `18` represents the eighteen characters between `i` and `n`.

Therefore, both encodings can represent the same original string.

### Example 2

**Input:**

```text
s1 = "l123e"
s2 = "44"
```

**Output:**

```text
true
```

**Explanation:**

One possible original string is:

```text
leetcode
```

The first encoding can be interpreted as:

```text
"l" + "1" + "2" + "3" + "e"
```

The second encoding can be interpreted as:

```text
"4" + "4"
```

Both represent eight characters, and the original string can be divided into matching sections.

### Example 3

**Input:**

```text
s1 = "a5b"
s2 = "c5b"
```

**Output:**

```text
false
```

**Explanation:**

The first character of the original string must be `a` according to `s1`, but it must be `c` according to `s2`.

The numeric portions cannot resolve this direct letter conflict.

### Example 4

**Input:**

```text
s1 = "112s"
s2 = "g841"
```

**Output:**

```text
true
```

The consecutive digits can be split into different valid numeric groups. We must consider all possible groupings rather than treating each entire digit sequence as one fixed number.

---

## 3. Constraints

- \(1 \le |s1|, |s2| \le 40\)
- `s1` and `s2` contain lowercase English letters and digits from `1` to `9`.
- The number of consecutive digits in either string does not exceed `3`.

### Constraint observations

1. The strings are short, but the number of possible digit interpretations can be large.
2. A digit is never zero, so every encoded number has a positive value.
3. Up to three consecutive digits may form a number as large as `999`.
4. We must not explicitly construct every possible decoded string.
5. Dynamic programming is suitable because many different paths can reach the same pair of positions and the same unmatched-length difference.

---

## 4. Understanding the Encoding

Letters are fixed characters. Digits represent unknown characters.

For example:

```text
s1 = "a2b"
```

means:

```text
a + two unknown letters + b
```

The two unknown letters can be any lowercase English characters.

Similarly:

```text
s2 = "3ab"
```

means:

```text
three unknown letters + a + b
```

The two encodings may still represent the same original string if their unknown portions line up correctly.

### Why direct string comparison does not work

We cannot simply compare:

```text
s1[i] == s2[j]
```

because a digit represents one or more unknown characters rather than a literal character.

We also cannot always convert a complete consecutive digit sequence into one number. For example:

```text
"123"
```

has four possible interpretations:

```text
1 + 2 + 3
12 + 3
1 + 23
123
```

All possible splits must be considered.

### The central idea

Track how many decoded characters one string is currently ahead of the other.

This lets us compare the two encoded strings without generating their decoded original strings.

---

## 5. Key Observation

Suppose we have processed some prefixes of both encoded strings.

There are three possibilities:

1. `s1` has more decoded characters pending.
2. `s2` has more decoded characters pending.
3. Both decoded prefixes are aligned.

We represent this using a signed integer `diff`:

- `diff > 0`: `s1` has `diff` extra decoded characters.
- `diff < 0`: `s2` has `-diff` extra decoded characters.
- `diff == 0`: both decoded prefixes are aligned.

For example:

```text
diff = 3
```

means the processed portion of `s1` represents three more characters than the processed portion of `s2`.

Those extra characters do not need to be stored. We only need their count because digits represent arbitrary lowercase letters.

### When can two literal letters be compared?

Two literal letters can be compared directly only when:

\[
diff=0
\]

If both current characters are letters:

- If they are equal, consume both.
- If they are different, this state cannot lead to a valid answer.

If `diff > 0`, consume a literal character from `s2` to match one of the extra characters represented by `s1`.

If `diff < 0`, consume a literal character from `s1`.

---

## 6. State Design

Define:

\[
dfs(i,j,diff)
\]

where:

- `i` is the current index in `s1`.
- `j` is the current index in `s2`.
- `diff` is the unmatched decoded-length difference.

The function returns whether the remaining suffixes can be processed to represent the same continuation of an original string.

### Base case

If both strings are fully consumed, a match exists only when no unmatched decoded characters remain:

\[
i=|s1|,\quad j=|s2|,\quad diff=0
\]

Therefore:

```text
if i == len(s1) and j == len(s2):
    return diff == 0
```

If only one string has ended, the other string may still contain literal characters or digit expansions. The recursion must continue to determine whether those can be matched by the outstanding difference.

### Memoization

The same state can be reached through different ways of splitting digit sequences.

Store the result for each:

```text
(i, j, diff)
```

This prevents repeated exploration of identical subproblems.

---

## 7. Approach 1: DFS with Memoization and Length Difference

<badge color="success">Recommended</badge>

### Intuition

Use recursive search to explore every valid interpretation of digit sequences.

Whenever we see a digit, try forming every possible number beginning at that position, using one, two, or three consecutive digits.

The parsed number changes `diff`:

- A number from `s1` increases `diff`.
- A number from `s2` decreases `diff`.

When a length difference exists, consume literal letters from the shorter side until the difference is reduced.

When the difference is zero, two literal letters must match exactly.

### Transition 1: Parse digits from `s1`

Suppose the current position in `s1` contains digits.

Try all valid numeric prefixes:

```text
"1"
"12"
"123"
```

For each parsed number `value`:

\[
dfs(i+length,j,diff+value)
\]

The decoded length represented by `s1` increases.

### Transition 2: Parse digits from `s2`

Similarly, for every numeric prefix beginning at `s2[j]`:

\[
dfs(i,j+length,diff-value)
\]

The decoded length represented by `s2` increases.

### Transition 3: `s1` is ahead

If:

\[
diff>0
\]

then `s1` has unmatched decoded characters.

If `s2[j]` is a literal letter, it can match one of those characters:

\[
dfs(i,j+1,diff-1)
\]

We advance only `s2`.

### Transition 4: `s2` is ahead

If:

\[
diff<0
\]

then `s2` has unmatched decoded characters.

If `s1[i]` is a literal letter, it can match one of them:

\[
dfs(i+1,j,diff+1)
\]

We advance only `s1`.

### Transition 5: Both sides are aligned

If:

\[
diff=0
\]

and both current characters are letters, they must be equal.

If they match:

\[
dfs(i+1,j+1,0)
\]

Otherwise, return `false` from this state.

### Algorithm

1. Create a memoization map for states `(i, j, diff)`.
2. Start the recursion at `(0, 0, 0)`.
3. If the state is already memoized, return its result.
4. If both strings are exhausted, return whether `diff == 0`.
5. If the current character in `s1` is a digit, parse every possible one-, two-, or three-digit prefix and explore each transition.
6. Do the same for `s2`.
7. If `diff > 0`, consume a literal character from `s2`.
8. If `diff < 0`, consume a literal character from `s1`.
9. If `diff == 0` and both current characters are letters, require them to be equal and consume both.
10. Store and return the result.

### Pseudocode

```text
function possiblyEquals(s1, s2):
    memo = empty map

    function dfs(i, j, diff):
        if state (i, j, diff) exists in memo:
            return memo[state]

        if i == length(s1) and j == length(s2):
            return diff == 0

        result = false

        if i < length(s1) and s1[i] is a digit:
            value = 0

            for k from i to min(i + 2, length(s1) - 1):
                if s1[k] is not a digit:
                    break

                value = value * 10 + digit(s1[k])

                if dfs(k + 1, j, diff + value):
                    result = true
                    break

        if not result and j < length(s2) and s2[j] is a digit:
            value = 0

            for k from j to min(j + 2, length(s2) - 1):
                if s2[k] is not a digit:
                    break

                value = value * 10 + digit(s2[k])

                if dfs(i, k + 1, diff - value):
                    result = true
                    break

        if not result and diff > 0:
            if j < length(s2) and s2[j] is a letter:
                result = dfs(i, j + 1, diff - 1)

        else if not result and diff < 0:
            if i < length(s1) and s1[i] is a letter:
                result = dfs(i + 1, j, diff + 1)

        else if not result and diff == 0:
            if i < length(s1) and j < length(s2):
                if s1[i] is a letter and s2[j] is a letter:
                    if s1[i] == s2[j]:
                        result = dfs(i + 1, j + 1, 0)

        memo[state] = result
        return result

    return dfs(0, 0, 0)
```

### Why do we try every digit prefix?

Consider:

```text
s1 = "123a"
```

The digit section can represent:

- 1, then 2, then 3 unknown characters.
- 12, then 3 unknown characters.
- 1, then 23 unknown characters.
- 123 unknown characters.

A valid match might require any one of these interpretations. Trying every prefix guarantees that none is skipped.

### Complexity Analysis

Let:

- \(m=|s1|\)
- \(n=|s2|\)
- \(D\) be the number of distinct reachable `diff` values.

The memoization table can contain at most:

\[
O(mnD)
\]

states.

Each state tries at most three numeric prefixes from each string, plus constant-time letter transitions.

Therefore:

- **Time Complexity:** \(O(mnD)\)
- **Space Complexity:** \(O(mnD)\) for memoization, plus recursion stack.

A safe coarse bound for `D` is based on the maximum total numeric expansion represented by the input. Since each digit run has at most three digits and runs are separated by letters, this is finite and manageable for the given length limit.

The practical number of reachable states is substantially smaller than a naive enumeration of all decoded strings.

---

## 8. Approach 2: Bottom-Up Dynamic Programming

### Intuition

The same state can be represented iteratively.

Instead of recursively asking whether a state can reach the end, maintain all reachable states while scanning the two encoded strings.

Use:

\[
dp[i][j]
\]

as a set of possible `diff` values after processing the first `i` characters of `s1` and first `j` characters of `s2`.

Initially:

\[
dp[0][0]=\{0\}
\]

All other state sets are empty.

For every reachable difference, apply the same transitions as the memoized DFS.

### Transition rules

For every `diff` in `dp[i][j]`:

**If a digit sequence begins at `s1[i]`:**

Parse each valid numeric prefix and insert:

\[
diff+value
\]

into the state at the corresponding advanced `i` position.

**If a digit sequence begins at `s2[j]`:**

Parse each valid numeric prefix and insert:

\[
diff-value
\]

into the state at the corresponding advanced `j` position.

**If `diff > 0`:**

A literal character from `s2` can consume one outstanding character:

\[
dp[i][j+1]\ni diff-1
\]

**If `diff < 0`:**

A literal character from `s1` can consume one outstanding character:

\[
dp[i+1][j]\ni diff+1
\]

**If `diff == 0`:**

If both current characters are equal letters, advance both:

\[
dp[i+1][j+1]\ni 0
\]

The answer is whether zero belongs to:

\[
dp[m][n]
\]

### Pseudocode

```text
function possiblyEquals(s1, s2):
    create dp[0..m][0..n] as sets
    dp[0][0].add(0)

    for i from 0 to m:
        for j from 0 to n:
            for diff in dp[i][j]:

                if i < m and s1[i] is a digit:
                    parse every numeric prefix value
                    add diff + value to its destination state

                if j < n and s2[j] is a digit:
                    parse every numeric prefix value
                    add diff - value to its destination state

                if diff > 0 and j < n and s2[j] is a letter:
                    add diff - 1 to dp[i][j + 1]

                else if diff < 0 and i < m and s1[i] is a letter:
                    add diff + 1 to dp[i + 1][j]

                else if diff == 0:
                    if i < m and j < n:
                        if both are letters and equal:
                            add 0 to dp[i + 1][j + 1]

    return 0 is in dp[m][n]
```

### Complexity

Let \(D\) be the number of distinct reachable differences.

- **Time Complexity:** \(O(mnD)\), with at most a constant number of digit-prefix transitions per state.
- **Space Complexity:** \(O(mnD)\).

### Comparison with DFS

| Feature | Approach 1 | Approach 2 |
|---|---|---|
| Technique | DFS + memoization | Bottom-up DP |
| State | `(i, j, diff)` | `dp[i][j]` set of differences |
| Explores | Only states reached recursively | Reachable states in scan order |
| Early success | Can stop as soon as a valid path is found | Usually checks the final state |
| Implementation | Natural recursive transitions | Explicit state propagation |
| Space | Memoization + recursion | DP sets |

The memoized DFS is generally easier to explain and implement for this problem.

---

## 9. Detailed Transition Derivation

Let:

```text
s1 = "a2b"
s2 = "3ab"
```

Initially:

```text
i = 0
j = 0
diff = 0
```

Both current characters are letters:

```text
s1[i] = 'a'
s2[j] = '3'
```

The second string begins with a digit, so parse it:

```text
3
```

The transition is:

```text
dfs(0, 1, -3)
```

Now `s2` is ahead by three decoded characters.

The current character in `s1` is `'a'`. Since `diff < 0`, consume it to match one outstanding character:

```text
dfs(1, 1, -2)
```

The next character in `s1` is digit `2`. Parse it:

```text
dfs(2, 1, 0)
```

Now both sides are aligned. The current characters are:

```text
s1[2] = 'b'
s2[1] = 'a'
```

They do not match, so this path fails.

This demonstrates why the algorithm must explore different possible digit interpretations and why literal letters can only be compared when `diff == 0`.

---

## 10. Dry Run

Consider:

```text
s1 = "internationalization"
s2 = "i18n"
```

One valid interpretation of `s2` is:

```text
i + 18 unknown characters + n
```

### Step 1: Match the first letter

Both strings start with `i`.

```text
i == i
```

Advance both positions:

```text
i = 1
j = 1
diff = 0
```

### Step 2: Parse the number in `s2`

At `s2[1]`, we find the digit `1`.

The next digit is `8`, so we also explore the two-digit number `18`.

Choose:

```text
18
```

Update:

```text
diff = 0 - 18 = -18
```

Now `s2` represents eighteen more decoded characters than the processed portion of `s1`.

### Step 3: Consume the eighteen literal characters from `s1`

The next eighteen letters of `s1` match the eighteen unknown characters represented by `18`.

Each consumed letter increases `diff` by one:

```text
-18 -> -17 -> -16 -> ... -> -1 -> 0
```

After consuming all eighteen characters, both sides are aligned again.

### Step 4: Match the final letter

Both remaining characters are `n`.

```text
n == n
```

Advance both positions.

### Step 5: Finish

Both strings are exhausted and:

```text
diff = 0
```

Therefore:

```text
true
```

---

## 11. Java Solutions

### Approach 1 — DFS with Memoization

```java
import java.util.*;

class Solution {

    // Approach-1 (DFS + Memoization + Length Difference)
    // T.C: O(m * n * D)
    // S.C: O(m * n * D)

    private String s1, s2;
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean result = false;

        // Parse every possible numeric prefix from s1.
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int value = 0;

            for (int k = i; k < s1.length() && k < i + 3; k++) {
                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                value = value * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + value)) {
                    result = true;
                    break;
                }
            }
        }

        // Parse every possible numeric prefix from s2.
        if (!result && j < s2.length()
                && Character.isDigit(s2.charAt(j))) {

            int value = 0;

            for (int k = j; k < s2.length() && k < j + 3; k++) {
                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                value = value * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - value)) {
                    result = true;
                    break;
                }
            }
        }

        // s1 has extra decoded characters.
        if (!result && diff > 0) {
            if (j < s2.length()
                    && Character.isLetter(s2.charAt(j))) {
                result = dfs(i, j + 1, diff - 1);
            }
        }

        // s2 has extra decoded characters.
        else if (!result && diff < 0) {
            if (i < s1.length()
                    && Character.isLetter(s1.charAt(i))) {
                result = dfs(i + 1, j, diff + 1);
            }
        }

        // Both sides are aligned.
        else if (!result && diff == 0) {
            if (i < s1.length() && j < s2.length()
                    && Character.isLetter(s1.charAt(i))
                    && Character.isLetter(s2.charAt(j))
                    && s1.charAt(i) == s2.charAt(j)) {

                result = dfs(i + 1, j + 1, 0);
            }
        }

        memo.put(key, result);
        return result;
    }
}
```

### Approach 2 — Bottom-Up DP

```java
import java.util.*;

class Solution2 {

    // Approach-2 (Bottom-Up DP with Sets of Differences)
    // T.C: O(m * n * D)
    // S.C: O(m * n * D)

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        Set<Integer>[][] dp = new HashSet[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = new HashSet<>();
            }
        }

        dp[0][0].add(0);

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {

                for (int diff : new ArrayList<>(dp[i][j])) {

                    // Parse numbers from s1.
                    if (i < m && Character.isDigit(s1.charAt(i))) {
                        int value = 0;

                        for (int k = i; k < m && k < i + 3; k++) {
                            if (!Character.isDigit(s1.charAt(k))) {
                                break;
                            }

                            value = value * 10 + (s1.charAt(k) - '0');
                            dp[k + 1][j].add(diff + value);
                        }
                    }

                    // Parse numbers from s2.
                    if (j < n && Character.isDigit(s2.charAt(j))) {
                        int value = 0;

                        for (int k = j; k < n && k < j + 3; k++) {
                            if (!Character.isDigit(s2.charAt(k))) {
                                break;
                            }

                            value = value * 10 + (s2.charAt(k) - '0');
                            dp[i][k + 1].add(diff - value);
                        }
                    }

                    // s1 is ahead.
                    if (diff > 0 && j < n
                            && Character.isLetter(s2.charAt(j))) {
                        dp[i][j + 1].add(diff - 1);
                    }

                    // s2 is ahead.
                    else if (diff < 0 && i < m
                            && Character.isLetter(s1.charAt(i))) {
                        dp[i + 1][j].add(diff + 1);
                    }

                    // Both sides are aligned.
                    else if (diff == 0 && i < m && j < n
                            && Character.isLetter(s1.charAt(i))
                            && Character.isLetter(s2.charAt(j))
                            && s1.charAt(i) == s2.charAt(j)) {
                        dp[i + 1][j + 1].add(0);
                    }
                }
            }
        }

        return dp[m][n].contains(0);
    }
}
```

---

## 12. C++ Solutions

### Approach 1 — DFS with Memoization

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

private:
    string s1, s2;
    map<tuple<int, int, int>, bool> memo;

    bool dfs(int i, int j, int diff) {

        if (i == s1.size() && j == s2.size()) {
            return diff == 0;
        }

        auto state = make_tuple(i, j, diff);

        if (memo.count(state)) {
            return memo[state];
        }

        bool result = false;

        // Parse every possible numeric prefix from s1.
        if (i < s1.size() && isdigit(s1[i])) {
            int value = 0;

            for (int k = i; k < (int)s1.size() && k < i + 3; k++) {
                if (!isdigit(s1[k])) {
                    break;
                }

                value = value * 10 + (s1[k] - '0');

                if (dfs(k + 1, j, diff + value)) {
                    result = true;
                    break;
                }
            }
        }

        // Parse every possible numeric prefix from s2.
        if (!result && j < s2.size() && isdigit(s2[j])) {
            int value = 0;

            for (int k = j; k < (int)s2.size() && k < j + 3; k++) {
                if (!isdigit(s2[k])) {
                    break;
                }

                value = value * 10 + (s2[k] - '0');

                if (dfs(i, k + 1, diff - value)) {
                    result = true;
                    break;
                }
            }
        }

        // s1 is ahead.
        if (!result && diff > 0) {
            if (j < s2.size() && isalpha(s2[j])) {
                result = dfs(i, j + 1, diff - 1);
            }
        }

        // s2 is ahead.
        else if (!result && diff < 0) {
            if (i < s1.size() && isalpha(s1[i])) {
                result = dfs(i + 1, j, diff + 1);
            }
        }

        // Both sides are aligned.
        else if (!result && diff == 0) {
            if (i < s1.size() && j < s2.size()
                    && isalpha(s1[i]) && isalpha(s2[j])
                    && s1[i] == s2[j]) {
                result = dfs(i + 1, j + 1, 0);
            }
        }

        return memo[state] = result;
    }

public:

    // Approach-1 (DFS + Memoization + Length Difference)
    // T.C: O(m * n * D)
    // S.C: O(m * n * D)

    bool possiblyEquals(string s1, string s2) {
        this->s1 = s1;
        this->s2 = s2;
        memo.clear();

        return dfs(0, 0, 0);
    }
};
```

### Approach 2 — Bottom-Up DP

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution2 {

public:

    // Approach-2 (Bottom-Up DP with Sets of Differences)
    // T.C: O(m * n * D)
    // S.C: O(m * n * D)

    bool possiblyEquals(string s1, string s2) {
        int m = s1.size();
        int n = s2.size();

        vector<vector<unordered_set<int>>> dp(
            m + 1, vector<unordered_set<int>>(n + 1)
        );

        dp[0][0].insert(0);

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {

                for (int diff : dp[i][j]) {

                    // Parse numeric prefixes from s1.
                    if (i < m && isdigit(s1[i])) {
                        int value = 0;

                        for (int k = i; k < m && k < i + 3; k++) {
                            if (!isdigit(s1[k])) {
                                break;
                            }

                            value = value * 10 + (s1[k] - '0');
                            dp[k + 1][j].insert(diff + value);
                        }
                    }

                    // Parse numeric prefixes from s2.
                    if (j < n && isdigit(s2[j])) {
                        int value = 0;

                        for (int k = j; k < n && k < j + 3; k++) {
                            if (!isdigit(s2[k])) {
                                break;
                            }

                            value = value * 10 + (s2[k] - '0');
                            dp[i][k + 1].insert(diff - value);
                        }
                    }

                    // s1 is ahead.
                    if (diff > 0 && j < n && isalpha(s2[j])) {
                        dp[i][j + 1].insert(diff - 1);
                    }

                    // s2 is ahead.
                    else if (diff < 0 && i < m && isalpha(s1[i])) {
                        dp[i + 1][j].insert(diff + 1);
                    }

                    // Both sides are aligned.
                    else if (diff == 0 && i < m && j < n
                            && isalpha(s1[i]) && isalpha(s2[j])
                            && s1[i] == s2[j]) {
                        dp[i + 1][j + 1].insert(0);
                    }
                }
            }
        }

        return dp[m][n].count(0) > 0;
    }
};
```

---

## 13. Python Solutions

### Approach 1 — DFS with Memoization

```python
from functools import lru_cache


class Solution:

    # Approach-1 (DFS + Memoization + Length Difference)
    # T.C: O(m * n * D)
    # S.C: O(m * n * D)

    def possiblyEquals(self, s1: str, s2: str) -> bool:

        m, n = len(s1), len(s2)

        @lru_cache(None)
        def dfs(i: int, j: int, diff: int) -> bool:

            if i == m and j == n:
                return diff == 0

            # Parse every possible numeric prefix from s1.
            if i < m and s1[i].isdigit():
                value = 0

                for k in range(i, min(m, i + 3)):
                    if not s1[k].isdigit():
                        break

                    value = value * 10 + int(s1[k])

                    if dfs(k + 1, j, diff + value):
                        return True

            # Parse every possible numeric prefix from s2.
            if j < n and s2[j].isdigit():
                value = 0

                for k in range(j, min(n, j + 3)):
                    if not s2[k].isdigit():
                        break

                    value = value * 10 + int(s2[k])

                    if dfs(i, k + 1, diff - value):
                        return True

            # s1 is ahead.
            if diff > 0:
                if j < n and s2[j].isalpha():
                    return dfs(i, j + 1, diff - 1)

            # s2 is ahead.
            elif diff < 0:
                if i < m and s1[i].isalpha():
                    return dfs(i + 1, j, diff + 1)

            # Both sides are aligned.
            else:
                if i < m and j < n:
                    if s1[i].isalpha() and s2[j].isalpha():
                        if s1[i] == s2[j]:
                            return dfs(i + 1, j + 1, 0)

            return False

        return dfs(0, 0, 0)
```

### Approach 2 — Bottom-Up DP

```python
class Solution2:

    # Approach-2 (Bottom-Up DP with Sets of Differences)
    # T.C: O(m * n * D)
    # S.C: O(m * n * D)

    def possiblyEquals(self, s1: str, s2: str) -> bool:
        m, n = len(s1), len(s2)

        dp = [
            [set() for _ in range(n + 1)]
            for _ in range(m + 1)
        ]

        dp[0][0].add(0)

        for i in range(m + 1):
            for j in range(n + 1):

                for diff in list(dp[i][j]):

                    # Parse numeric prefixes from s1.
                    if i < m and s1[i].isdigit():
                        value = 0

                        for k in range(i, min(m, i + 3)):
                            if not s1[k].isdigit():
                                break

                            value = value * 10 + int(s1[k])
                            dp[k + 1][j].add(diff + value)

                    # Parse numeric prefixes from s2.
                    if j < n and s2[j].isdigit():
                        value = 0

                        for k in range(j, min(n, j + 3)):
                            if not s2[k].isdigit():
                                break

                            value = value * 10 + int(s2[k])
                            dp[i][k + 1].add(diff - value)

                    # s1 is ahead.
                    if diff > 0 and j < n and s2[j].isalpha():
                        dp[i][j + 1].add(diff - 1)

                    # s2 is ahead.
                    elif diff < 0 and i < m and s1[i].isalpha():
                        dp[i + 1][j].add(diff + 1)

                    # Both sides are aligned.
                    elif diff == 0 and i < m and j < n:
                        if s1[i].isalpha() and s2[j].isalpha():
                            if s1[i] == s2[j]:
                                dp[i + 1][j + 1].add(0)

        return 0 in dp[m][n]
```

---

## 14. Correctness Proof

We prove that the memoized DFS returns `true` exactly when the two encoded strings can represent the same original string.

### Lemma 1: Every valid numeric interpretation is explored

At a digit position, the algorithm parses every possible consecutive prefix of length one, two, or three.

These are all possible numeric groups because the problem guarantees that no digit run is longer than three.

Therefore, every valid way to split a digit run into encoded numbers is considered.

### Lemma 2: The `diff` state correctly represents the unmatched decoded length

Initially, both processed prefixes represent zero characters, so `diff = 0`.

Whenever a number is parsed from `s1`, its represented character count is added to `diff`.

Whenever a number is parsed from `s2`, its represented character count is subtracted from `diff`.

When a literal character is consumed from the side that is behind, the difference moves one step toward zero.

When both sides are aligned, matching equal letters advances both positions without changing the difference.

Thus, by induction over transitions, `diff` always represents the decoded-length imbalance between the processed prefixes.

### Lemma 3: The algorithm never accepts incompatible literal letters

Literal letters can be compared only when `diff == 0`.

At that point, both sides refer to the same position in the original string. The algorithm advances only if the letters are equal.

If they differ, that path is rejected.

Therefore, every accepted path respects all literal characters.

### Theorem

If the algorithm returns `true`, then it has found a sequence of valid numeric interpretations and matching literal characters that consume both encoded strings with final `diff = 0`. The two encodings therefore represent the same original string.

Conversely, if a common original string exists, its digit runs have some valid grouping into one-, two-, or three-digit numbers. Lemma 1 ensures that the algorithm explores those groupings. Lemmas 2 and 3 ensure that the corresponding matching sequence is represented by valid transitions and is not rejected. It reaches the terminal state with `diff = 0`.

Hence, the algorithm returns `true` if and only if a common original string exists.

---

## 15. Complexity Analysis

Let:

- \(m\) be the length of `s1`.
- \(n\) be the length of `s2`.
- \(D\) be the number of distinct reachable values of `diff`.

The state is identified by:

\[
(i,j,diff)
\]

There are at most \(m+1\) positions in `s1`, \(n+1\) positions in `s2`, and \(D\) reachable difference values.

Therefore, the number of memoized states is:

\[
O(mnD)
\]

At each state, the algorithm tries at most three digit-prefix interpretations from each string and a constant number of letter transitions.

Thus:

| Approach | Time Complexity | Space Complexity |
|---|---:|---:|
| DFS + Memoization | \(O(mnD)\) | \(O(mnD)\) |
| Bottom-Up DP | \(O(mnD)\) | \(O(mnD)\) |

The recursive approach additionally uses call-stack space proportional to the maximum recursion depth.

### What is `D`?

`D` is not the number of possible original strings. It is the number of distinct unmatched-length differences that can actually be reached.

A coarse bound can be obtained by considering the maximum possible sum of all numeric groups in both inputs. With at most 40 characters and digit runs of at most three digits, this bound is finite.

The key optimization is that paths reaching the same `(i, j, diff)` state are merged through memoization or a DP set.

---

## 16. Edge Cases

### Case 1: Identical strings

```text
s1 = "abc"
s2 = "abc"

Output = true
```

Every literal character matches.

### Case 2: Different literal characters

```text
s1 = "a"
s2 = "b"

Output = false
```

No digit expansion can resolve the mismatch.

### Case 3: One side is entirely numeric

```text
s1 = "3"
s2 = "abc"

Output = true
```

The number `3` can represent the three letters `abc`.

### Case 4: Multiple digit interpretations

```text
s1 = "123"
s2 = "24"

Output = true
```

The first string can be interpreted as `1 + 23`, representing 24 characters. The second can be interpreted as `24`.

### Case 5: Different numeric totals

```text
s1 = "2"
s2 = "3"

Output = false
```

The decoded lengths cannot be equal.

### Case 6: Matching suffix after numeric expansion

```text
s1 = "a2b"
s2 = "a2b"

Output = true
```

Both encodings can represent the same two unknown characters between `a` and `b`.

### Case 7: Three consecutive digits

```text
s1 = "123a"
s2 = "24a"
```

The algorithm must consider all valid splits of `123`, not just `123` as a single number.

---

## 17. Common Mistakes

1. **Treating a digit sequence as one fixed number.**  
   `"123"` can represent `1`, `12`, `23`, or `123` through different groupings.

2. **Generating all possible original strings.**  
   The number of possible strings is enormous. Track only positions and the length difference.

3. **Comparing letters while `diff` is non-zero.**  
   The two current positions do not necessarily refer to the same original-string position.

4. **Moving both pointers when one side is ahead.**  
   Consume a literal character only from the side that is behind.

5. **Using the wrong sign for `diff`.**  
   In this README, positive means `s1` is ahead; negative means `s2` is ahead.

6. **Forgetting to explore all digit prefixes.**  
   Try one-, two-, and three-digit numbers whenever those characters are available.

7. **Forgetting the terminal difference check.**  
   Both strings ending is not sufficient. `diff` must also be zero.

8. **Not memoizing states.**  
   Many different paths reach the same state. Without memoization, repeated work can grow rapidly.

9. **Using a state that omits `diff`.**  
   The same pair `(i, j)` can be reached with different unmatched lengths, and those states are not equivalent.

10. **Assuming unknown characters must be equal to a particular letter.**  
    A digit represents arbitrary lowercase characters. Only literal-to-literal comparisons require equality.

---

## 18. Interview Explanation

A concise explanation:

> I use dynamic programming with three state variables: the current index in the first encoded string, the current index in the second encoded string, and the difference between the decoded lengths of their processed prefixes.
>
> A positive difference means the first string is ahead, and a negative difference means the second string is ahead.
>
> Whenever I encounter digits, I try every valid one-, two-, or three-digit number because consecutive digits can be grouped in different ways. A number from the first string increases the difference, while a number from the second string decreases it.
>
> If one side is ahead, I consume literal characters from the other side to reduce the difference. When the difference is zero, two literal characters must match.
>
> I memoize each state `(i, j, diff)` so that the same subproblem is not solved repeatedly. The answer is true only when both strings are consumed and the final difference is zero.

### Important formulas

**Number parsed from `s1`:**

\[
diff'=diff+value
\]

**Number parsed from `s2`:**

\[
diff'=diff-value
\]

**Consume a literal from `s2` when `diff > 0`:**

\[
diff'=diff-1
\]

**Consume a literal from `s1` when `diff < 0`:**

\[
diff'=diff+1
\]

**Final condition:**

\[
i=m,\quad j=n,\quad diff=0
\]

---

## 19. Key Takeaways

- Digits represent lengths of unknown lowercase substrings.
- Consecutive digits can be split into multiple numeric groups.
- Do not construct the decoded strings explicitly.
- Track the two string positions and the decoded-length difference.
- Positive `diff` means the first string is ahead.
- Negative `diff` means the second string is ahead.
- Literal letters must match when the difference is zero.
- Memoization avoids recomputing identical states.
- The final state requires both strings to be exhausted and `diff` to equal zero.
- This is a classic hard string dynamic-programming problem involving state-space search.

### Final Approach Comparison

| Feature | DFS + Memoization | Bottom-Up DP |
|---|---|---|
| State | `(i, j, diff)` | `dp[i][j]` stores differences |
| Numeric parsing | All prefixes up to 3 digits | All prefixes up to 3 digits |
| Repeated states | Memoized | Merged in sets |
| Early return | Yes | Usually no |
| Time | \(O(mnD)\) | \(O(mnD)\) |
| Space | \(O(mnD)\) | \(O(mnD)\) |
| Recommendation | Best for implementation clarity | Useful for understanding state propagation |

**Recommended for submission:** Approach 1 — DFS + Memoization + Length Difference.

---

## Related Problems

- [LeetCode 97 — Interleaving String](https://leetcode.com/problems/interleaving-string/)
- [LeetCode 44 — Wildcard Matching](https://leetcode.com/problems/wildcard-matching/)
- [LeetCode 72 — Edit Distance](https://leetcode.com/problems/edit-distance/)
- [LeetCode 91 — Decode Ways](https://leetcode.com/problems/decode-ways/)
- [LeetCode 2060 — Check if an Original String Exists Given Two Encoded Strings](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/)

---

**Problem:** [2060. Check if an Original String Exists Given Two Encoded Strings](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/)  
**Difficulty:** Hard  
**Primary Pattern:** String + Dynamic Programming + Memoized DFS  
**State:** `(i, j, diff)`  
**Core Technique:** Explore digit groupings while tracking unmatched decoded length.
