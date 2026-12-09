<div align="center">

# 2301. Match Substring After Replacement

### String Matching · Hash Table · Character Mapping · Brute Force

[![LeetCode](https://img.shields.io/badge/LeetCode-2301-orange?logo=leetcode)](https://leetcode.com/problems/match-substring-after-replacement/)
[![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)](https://leetcode.com/problems/match-substring-after-replacement/)
[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)

[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

**Determine whether `sub` can be transformed into a substring of `s` using the allowed one-step character replacements.**

</div>

---

## Table of Contents

- [Problem Overview](#problem-overview)
- [Problem Statement](#problem-statement)
- [Examples](#examples)
- [Constraints](#constraints)
- [Understanding the Replacement Rule](#understanding-the-replacement-rule)
- [Important Observations](#important-observations)
- [Approach 1: Brute Force with Mapping List](#approach-1-brute-force-with-mapping-list)
- [Approach 2: Hash Set of Replacement Pairs](#approach-2-hash-set-of-replacement-pairs)
- [Approach 3: Direct Character Mapping Table](#approach-3-direct-character-mapping-table)
- [Algorithm Walkthrough](#algorithm-walkthrough)
- [Dry Run](#dry-run)
- [Flowcharts](#flowcharts)
- [Correctness Proof](#correctness-proof)
- [Complexity Comparison](#complexity-comparison)
- [Edge Cases](#edge-cases)
- [Common Mistakes](#common-mistakes)
- [Java Solutions](#java-solutions)
- [C++ Solutions](#c-solutions)
- [Python Solutions](#python-solutions)
- [Interview Explanation](#interview-explanation)
- [Key Takeaways](#key-takeaways)
- [Related Topics](#related-topics)
- [References](#references)

---

## Problem Overview

| Property | Value |
|---|---|
| Problem Number | 2301 |
| Problem Name | Match Substring After Replacement |
| Difficulty | Hard |
| Main Pattern | String Matching |
| Supporting Pattern | Character Mapping |
| Data Structures | Array / Hash Set / Boolean Matrix |
| Matching Time | `O((n - m + 1) * m)` |
| Recommended Auxiliary Space | `O(1)` with a fixed ASCII table |

## Problem Statement

You are given two strings:

- `s`: the main string.
- `sub`: the target string that we want to match inside `s`.

You are also given a 2D character array `mappings`, where:

```text
mappings[i] = [oldCharacter, newCharacter]
```

This means that a character `oldCharacter` in `sub` may be replaced with `newCharacter`.

You may perform zero or more allowed replacements. Each character position in `sub` can be replaced at most once.

Return `true` if it is possible to transform `sub` into a substring of `s`. Otherwise, return `false`.

A substring is a contiguous, non-empty sequence of characters.

### What does a mapping mean?

For a mapping:

```text
['e', '3']
```

The character `e` in `sub` may become `3`.

The replacement is directional:

```text
e -> 3    Allowed
3 -> e    Not allowed by this mapping
```

The original character can also remain unchanged.

## Examples

### Example 1

**Input:**

```text
s = "fool3e7bar"
sub = "leet"
mappings = [["e","3"],["t","7"],["t","8"]]
```

**Output:**

```text
true
```

**Explanation:**

The substring `"l3e7"` appears in `s`.

```text
sub = "leet"

l -> l       Direct match
e -> 3       Allowed replacement
e -> e       Direct match
t -> 7       Allowed replacement

Transformed sub = "l3e7"
```

Since `"l3e7"` is a substring of `s`, return `true`.

### Example 2

**Input:**

```text
s = "fooleetbar"
sub = "f00l"
mappings = [["o","0"]]
```

**Output:**

```text
false
```

**Explanation:**

The mapping allows:

```text
o -> 0
```

It does not allow the reverse replacement:

```text
0 -> o
```

The target `"f00l"` cannot be transformed into a substring of `s`.

Therefore, return `false`.

### Example 3

**Input:**

```text
s = "Fool33tbaR"
sub = "leetd"
mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
```

**Output:**

```text
true
```

**Explanation:**

The substring `"l33tb"` appears in `s`.

```text
l -> l
e -> 3
e -> 3
t -> t
d -> b
```

Every character either remains unchanged or uses a permitted direct replacement.

Therefore, return `true`.

## Constraints

```text
1 <= sub.length <= s.length <= 5000
0 <= mappings.length <= 1000
mappings[i].length == 2
old_i != new_i
```

Both `s` and `sub` contain only uppercase English letters, lowercase English letters, and digits. Mapping characters belong to the same set.

---

## Understanding the Replacement Rule

The most important part of this problem is understanding the direction and scope of each mapping.

Suppose:

```text
mappings = [
    ['a', 'b'],
    ['b', 'c']
]
```

The allowed direct replacements are:

```text
a -> b
b -> c
```

The following replacement is not allowed:

```text
a -> c
```

Why?

Because the problem permits each character position in `sub` to be replaced at most once. We cannot take the character `a`, replace it with `b`, and then replace that same position again with `c`.

Therefore, we do not calculate transitive reachability or take a transitive closure of the mapping graph.

### Valid matching condition

For a candidate window beginning at index `start` in `s`, compare:

```text
sub[j]
s[start + j]
```

The pair is valid if:

1. Both characters are already equal.
2. The direct mapping `sub[j] -> s[start + j]` exists.

Mathematically:

\[
sub[j] = s[start+j]
\]

or

\[
(sub[j], s[start+j]) \in mappings
\]

Every aligned character pair must satisfy this condition.

### Example

```text
sub = "abc"
candidate = "xyc"

mappings = [
    ['a', 'x'],
    ['b', 'y']
]
```

| Position | `sub` character | Candidate character | Result |
|---:|---|---|---|
| 0 | `a` | `x` | Valid: `a -> x` |
| 1 | `b` | `y` | Valid: `b -> y` |
| 2 | `c` | `c` | Valid: unchanged |

The candidate window is valid.

### Repeated characters

A mapping may be used for multiple positions.

```text
sub = "aaaa"
candidate = "1111"

mappings = [
    ['a', '1']
]
```

Every occurrence of `a` can independently be replaced by `1`.

The restriction applies to each character position, not to using a mapping pair only once globally.

---

## Important Observations

### 1. The target substring must have exactly the same length

Replacement changes a character, not the length of the string.

If:

```text
m = sub.length
```

Every candidate window in `s` must have length `m`.

### 2. Only valid starting positions need to be checked

The last valid starting position is:

```text
s.length - sub.length
```

Therefore, enumerate:

```text
start = 0 ... s.length - sub.length
```

### 3. Character matching is independent at each position

There is no dependency between replacements at different positions.

Once the allowed replacement pairs are stored, every aligned pair can be checked independently.

### 4. Replacements are directional

If the mapping is:

```text
a -> b
```

It does not imply:

```text
b -> a
```

Always check the mapping from the character in `sub` to the character in the candidate window.

### 5. Do not generate transformed strings

Generating all possible transformed versions of `sub` is unnecessary and may create an enormous number of strings.

Instead, check each candidate window directly.

### 6. The constraints support checking every window

There are at most:

```text
n - m + 1
```

candidate windows.

Each window requires at most `m` character comparisons.

With `n <= 5000`, this direct matching strategy is suitable.

### 7. A fixed mapping table is convenient

The input alphabet consists of uppercase letters, lowercase letters, and digits. Every character is an ASCII character.

A table of size `128 x 128` can represent every possible direct mapping:

```text
canReplace[oldCharacter][newCharacter]
```

This makes each replacement lookup constant time.

---

# Approach 1: Brute Force with Mapping List

## Intuition

The simplest solution follows the problem statement directly.

For every possible starting position in `s`:

1. Compare the candidate window with `sub`.
2. If the characters are equal, continue.
3. Otherwise, search the complete `mappings` list for the corresponding replacement pair.
4. If no valid mapping exists, reject this candidate window.
5. If every character is valid, return `true`.

If all candidate windows fail, return `false`.

## Algorithm

1. Let `n = s.length` and `m = sub.length`.
2. Iterate through every possible starting position.
3. Assume the current window is valid.
4. Compare every character of `sub` with the corresponding character in `s`.
5. If the characters differ, search the mappings list.
6. If the required mapping is missing, mark the window invalid and stop checking it.
7. If the complete window is valid, return `true`.
8. If no window works, return `false`.

## Pseudocode

```text
function matchReplacement(s, sub, mappings):

    n = length(s)
    m = length(sub)

    for start from 0 to n - m:

        valid = true

        for j from 0 to m - 1:

            required = sub[j]
            actual = s[start + j]

            if required == actual:
                continue

            found = false

            for each mapping in mappings:

                if mapping[0] == required
                   and mapping[1] == actual:

                    found = true
                    break

            if not found:
                valid = false
                break

        if valid:
            return true

    return false
```

## Complexity Analysis

Let:

- `n` = length of `s`
- `m` = length of `sub`
- `k` = number of mappings

| Complexity | Value | Explanation |
|---|---|---|
| Time | `O((n - m + 1) * m * k)` | Every character mismatch may scan all mappings |
| Auxiliary Space | `O(1)` | No additional data structure is required |

This approach is easy to understand, but repeatedly searching the mappings list is unnecessary.

---

# Approach 2: Hash Set of Replacement Pairs

## Intuition

Instead of scanning the mappings list for every character mismatch, store all allowed replacement pairs in a hash set.

Represent a pair as:

```text
(oldCharacter, newCharacter)
```

For example:

```text
mappings = [
    ['e', '3'],
    ['t', '7'],
    ['t', '8']
]
```

Store:

```text
('e', '3')
('t', '7')
('t', '8')
```

Now, checking whether a replacement is allowed takes expected `O(1)` time.

## Algorithm

1. Create a hash set.
2. Insert every mapping pair into the set.
3. Enumerate every possible starting position in `s`.
4. Compare the aligned characters.
5. If they are equal, continue.
6. Otherwise, check whether `(sub[j], s[start + j])` exists in the set.
7. If the pair does not exist, reject the current window.
8. If all positions match, return `true`.
9. Return `false` if no window is valid.

## Pseudocode

```text
function matchReplacement(s, sub, mappings):

    allowed = empty hash set

    for each mapping in mappings:
        allowed.add((mapping[0], mapping[1]))

    n = length(s)
    m = length(sub)

    for start from 0 to n - m:

        valid = true

        for j from 0 to m - 1:

            required = sub[j]
            actual = s[start + j]

            if required != actual
               and (required, actual) not in allowed:

                valid = false
                break

        if valid:
            return true

    return false
```

## Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | Expected `O(k + (n - m + 1) * m)` | Build the set and check each candidate window |
| Auxiliary Space | `O(k)` | Store the mapping pairs |

This approach removes the repeated mapping-list scan and is a clean general-purpose solution.

---

# Approach 3: Direct Character Mapping Table

<badge color="success">Recommended</badge>

## Intuition

The input character set is limited to ASCII characters.

We can use a two-dimensional boolean array:

```text
canReplace[128][128]
```

The first dimension represents the original character in `sub`.

The second dimension represents the character we want to match in `s`.

For each mapping:

```text
[oldCharacter, newCharacter]
```

Mark:

```text
canReplace[oldCharacter][newCharacter] = true
```

Now, a character pair can be checked in constant time.

## Mapping Table Example

Consider:

```text
mappings = [
    ['e', '3'],
    ['t', '7'],
    ['t', '8']
]
```

The table contains:

| Original character | Replacement character | Table entry |
|---|---|---|
| `e` | `3` | `true` |
| `t` | `7` | `true` |
| `t` | `8` | `true` |

All other entries remain `false`.

For a character pair:

```text
sub[j] = 'e'
s[start + j] = '3'
```

Check:

```text
canReplace['e']['3']
```

The result is `true`.

## Algorithm

1. Create a `128 x 128` boolean table initialized to `false`.
2. Process all mappings.
3. For every mapping `[old, new]`, mark `canReplace[old][new] = true`.
4. Let `n = s.length` and `m = sub.length`.
5. Enumerate every valid starting position.
6. For every position `j`, compare the aligned characters.
7. If they are equal, continue.
8. Otherwise, check `canReplace[sub[j]][s[start + j]]`.
9. If the table entry is false, reject the current window.
10. If all positions are valid, return `true`.
11. If no window matches, return `false`.

## Pseudocode

```text
function matchReplacement(s, sub, mappings):

    canReplace = boolean array [128][128]
    initialize all entries to false

    for each mapping in mappings:

        oldCharacter = mapping[0]
        newCharacter = mapping[1]

        canReplace[oldCharacter][newCharacter] = true

    n = length(s)
    m = length(sub)

    for start from 0 to n - m:

        valid = true

        for j from 0 to m - 1:

            required = sub[j]
            actual = s[start + j]

            if required != actual
               and not canReplace[required][actual]:

                valid = false
                break

        if valid:
            return true

    return false
```

## Complexity Analysis

Let `n` be the length of `s`, `m` be the length of `sub`, and `k` be the number of mappings. Let `C = 128`.

| Complexity | Value | Explanation |
|---|---|---|
| Time | `O(C^2 + k + (n - m + 1) * m)` | Initialize the fixed table, add mappings, and check windows |
| Auxiliary Space | `O(C^2)` | Fixed-size boolean table |

Because the character alphabet is fixed, the table occupies constant auxiliary space.

The matching portion takes:

```text
O((n - m + 1) * m)
```

In the worst case, this is `O(n * m)`.

---

## Algorithm Walkthrough

Consider Example 1:

```text
s = "fool3e7bar"
sub = "leet"

mappings = [
    ['e', '3'],
    ['t', '7'],
    ['t', '8']
]
```

### Step 1: Build the mapping table

Mark these entries:

```text
canReplace['e']['3'] = true
canReplace['t']['7'] = true
canReplace['t']['8'] = true
```

### Step 2: Calculate the window length

```text
n = 10
m = 4
```

The possible starting indices are:

```text
0, 1, 2, 3, 4, 5, 6
```

### Step 3: Check candidate windows

| Start | Candidate window | Result |
|---:|---|---|
| 0 | `fool` | Invalid |
| 1 | `ool3` | Invalid |
| 2 | `ol3e` | Invalid |
| 3 | `l3e7` | Valid |

### Step 4: Verify the successful window

Compare:

```text
sub       = "leet"
candidate = "l3e7"
```

| Position | `sub[j]` | `s[start+j]` | Check | Result |
|---:|---|---|---|---|
| 0 | `l` | `l` | Equal | Valid |
| 1 | `e` | `3` | `canReplace['e']['3']` | Valid |
| 2 | `e` | `e` | Equal | Valid |
| 3 | `t` | `7` | `canReplace['t']['7']` | Valid |

Every character is valid.

Therefore:

```text
return true
```

---

# Dry Run

## Complete Dry Run

Input:

```text
s = "fool3e7bar"
sub = "leet"

mappings = [
    ['e', '3'],
    ['t', '7'],
    ['t', '8']
]
```

The mapping table contains:

```text
e -> 3
t -> 7
t -> 8
```

The matching condition is:

```text
sub[j] == s[start + j]
OR
canReplace[sub[j]][s[start + j]] == true
```

### Window 1: Start = 0

```text
candidate = "fool"
sub       = "leet"
```

| Position | Required | Actual | Valid? |
|---:|---|---|---|
| 0 | `l` | `f` | No |

The first character fails. Stop checking this window.

### Window 2: Start = 1

```text
candidate = "ool3"
sub       = "leet"
```

| Position | Required | Actual | Valid? |
|---:|---|---|---|
| 0 | `l` | `o` | No |

Reject this window.

### Window 3: Start = 2

```text
candidate = "ol3e"
sub       = "leet"
```

| Position | Required | Actual | Valid? |
|---:|---|---|---|
| 0 | `l` | `o` | No |

Reject this window.

### Window 4: Start = 3

```text
candidate = "l3e7"
sub       = "leet"
```

| Position | Required | Actual | Valid? |
|---:|---|---|---|
| 0 | `l` | `l` | Yes |
| 1 | `e` | `3` | Yes |
| 2 | `e` | `e` | Yes |
| 3 | `t` | `7` | Yes |

All four positions are valid.

Therefore, return:

```text
true
```

---

# Flowcharts

## Approach 1: Brute Force with Mapping List

```mermaid
flowchart TD
    A([Start]) --> B[Read s, sub and mappings]
    B --> C[Select a candidate starting index]
    C --> D[Compare aligned characters]
    D --> E{Characters equal?}
    E -- Yes --> H{More positions?}
    E -- No --> F[Search mappings list]
    F --> G{Required mapping found?}
    G -- No --> J[Reject current window]
    G -- Yes --> H
    H -- Yes --> D
    H -- No --> I[Return true]
    J --> K{More windows?}
    K -- Yes --> C
    K -- No --> L[Return false]
    I --> M([End])
    L --> M
```

## Approach 2: Hash Set of Replacement Pairs

```mermaid
flowchart TD
    A([Start]) --> B[Read input]
    B --> C[Create hash set]
    C --> D[Insert all replacement pairs]
    D --> E[Select candidate window]
    E --> F[Compare aligned characters]
    F --> G{Characters equal?}
    G -- Yes --> J{More positions?}
    G -- No --> H[Check pair in hash set]
    H --> I{Pair exists?}
    I -- No --> K[Reject current window]
    I -- Yes --> J
    J -- Yes --> F
    J -- No --> L[Return true]
    K --> M{More windows?}
    M -- Yes --> E
    M -- No --> N[Return false]
    L --> O([End])
    N --> O
```

## Approach 3: Direct Character Mapping Table

```mermaid
flowchart TD
    A([Start]) --> B[Read s, sub and mappings]
    B --> C[Initialize 128 x 128 table]
    C --> D[Mark every allowed old-to-new pair]
    D --> E[Select candidate window]
    E --> F[Compare aligned characters]
    F --> G{Characters equal?}
    G -- Yes --> J{More positions?}
    G -- No --> H[Check mapping table]
    H --> I{Replacement allowed?}
    I -- No --> K[Reject current window]
    I -- Yes --> J
    J -- Yes --> F
    J -- No --> L[Return true]
    K --> M{More windows?}
    M -- Yes --> E
    M -- No --> N[Return false]
    L --> O([End])
    N --> O
```

---

# Correctness Proof

We prove that the direct character mapping table algorithm returns `true` if and only if a valid transformation of `sub` can be found as a substring of `s`.

### Lemma 1: The mapping table represents every allowed direct replacement

For every mapping `[old, new]`, the algorithm sets:

```text
canReplace[old][new] = true
```

All entries are initially false.

Therefore, an entry is true exactly when the corresponding direct replacement is provided in `mappings`.

The table does not add reverse or transitive replacements.

Hence, it represents precisely the allowed direct replacements.

### Lemma 2: A candidate window is accepted if and only if every aligned character can be matched

For every position `j`, the algorithm accepts the aligned pair if:

```text
sub[j] == s[start + j]
```

or:

```text
canReplace[sub[j]][s[start + j]] == true
```

By Lemma 1, the second condition holds exactly when the required direct replacement is allowed.

Since replacement operations are independent at different positions, all accepted character pairs can be achieved simultaneously.

Therefore, a window is accepted exactly when `sub` can be transformed into that window.

### Lemma 3: Every possible candidate window is checked

The algorithm considers every starting index from:

```text
0
```

through:

```text
n - m
```

These are exactly all possible starting positions for a substring of length `m` in `s`.

No valid candidate window is skipped.

### Theorem: The algorithm returns the correct answer

If the algorithm returns `true`, it has found a window for which every aligned character is either equal or can be reached by an allowed direct replacement. Thus, a valid transformation exists.

If a valid transformation exists, its resulting substring has length `m` and begins at one of the enumerated starting positions. By Lemmas 1 and 2, that window will be accepted when checked.

Therefore, the algorithm returns `true` exactly when a valid transformation exists. If no window is accepted, it returns `false`.

Hence, the algorithm is correct.

---

# Complexity Comparison

Let:

- `n = s.length`
- `m = sub.length`
- `k = mappings.length`
- `C = 128`, the fixed ASCII table dimension

| Approach | Technique | Time Complexity | Auxiliary Space |
|---|---|---|---|
| Approach 1 | Brute Force + Mapping List | `O((n-m+1) * m * k)` | `O(1)` |
| Approach 2 | Hash Set of Pairs | Expected `O(k + (n-m+1) * m)` | `O(k)` |
| Approach 3 | Boolean Mapping Table | `O(C^2 + k + (n-m+1) * m)` | `O(C^2)` |

## Best Approach

**Approach 3 — Direct Character Mapping Table**

Reasons:

- Constant-time replacement lookup.
- No repeated scan of the mappings list.
- No hash function or pair-object overhead.
- Directional replacements are represented directly.
- The fixed input alphabet allows a small table.
- Matching is straightforward and easy to prove correct.

For the given constraints, the matching phase takes at most approximately:

```text
(n - m + 1) * m
```

character checks.

---

# Edge Cases

## 1. No Mappings

```text
s = "abcdef"
sub = "abc"
mappings = []

Output = true
```

An exact substring match requires no replacement.

## 2. Exact Match

```text
s = "hello"
sub = "hello"
mappings = []

Output = true
```

Zero replacements are allowed.

## 3. One Character Replacement

```text
s = "b"
sub = "a"
mappings = [["a", "b"]]

Output = true
```

The only character can be replaced.

## 4. Reverse Mapping Is Not Allowed

```text
s = "a"
sub = "b"
mappings = [["a", "b"]]

Output = false
```

The mapping permits `a -> b`, not `b -> a`.

## 5. Multiple Replacements in One Window

```text
s = "xzy"
sub = "abc"
mappings = [
    ["a", "x"],
    ["b", "z"]
]

Output = true
```

The third character remains unchanged.

## 6. Repeated Character Replacement

```text
s = "1111"
sub = "aaaa"
mappings = [["a", "1"]]

Output = true
```

The same mapping may be used at multiple positions.

## 7. Multiple Targets for One Original Character

```text
s = "a2c"
sub = "abc"
mappings = [
    ["b", "1"],
    ["b", "2"],
    ["b", "3"]
]

Output = true
```

The replacement `b -> 2` is available.

## 8. Chained Replacement Is Not Allowed

```text
s = "c"
sub = "a"
mappings = [
    ["a", "b"],
    ["b", "c"]
]

Output = false
```

The transformation `a -> b -> c` would replace the same character position twice.

## 9. Case Sensitivity

```text
s = "A"
sub = "a"
mappings = []

Output = false
```

Uppercase and lowercase characters are different.

## 10. Mapping Exists but Candidate Window Fails

```text
s = "abc"
sub = "xyz"
mappings = [["x", "a"]]

Output = false
```

A single valid character replacement is not sufficient if another position cannot be matched.

## 11. Entire Main String Is the Candidate

```text
s = "abc"
sub = "abc"
mappings = []

Output = true
```

The only candidate window is the entire string.

## 12. Minimum Length

```text
s = "a"
sub = "a"
mappings = []

Output = true
```

The algorithm handles a single-character input.

---

# Common Mistakes

### Mistake 1: Reversing the mapping direction

Incorrect:

```text
canReplace[sCharacter][subCharacter]
```

Correct:

```text
canReplace[subCharacter][sCharacter]
```

The mapping describes how a character in `sub` can become the corresponding character in `s`.

### Mistake 2: Treating mappings as bidirectional

A mapping:

```text
a -> b
```

does not imply:

```text
b -> a
```

Store and check only the specified direction.

### Mistake 3: Using transitive replacement

Given:

```text
a -> b
b -> c
```

Do not conclude that `a -> c` is valid.

Each character position can be replaced at most once.

### Mistake 4: Generating every transformed version of `sub`

There may be many possible replacements for many positions.

Generating every combination is unnecessary. Check candidate windows directly.

### Mistake 5: Forgetting exact character matches

A character does not need a mapping if it already matches.

```text
if sub[j] == candidate[j]:
    continue
```

### Mistake 6: Checking only one candidate window

The matching substring may begin anywhere in `s`.

Check every starting index from `0` to `n - m`.

### Mistake 7: Using a window with the wrong length

Replacement does not insert or delete characters.

Every candidate window must have exactly `sub.length` characters.

### Mistake 8: Treating uppercase and lowercase as equal

The problem uses case-sensitive characters.

Do not convert the strings to lowercase or uppercase.

### Mistake 9: Rejecting repeated use of a mapping

The mapping pair may be used for multiple positions. The restriction applies to replacing a particular position more than once, not to using a mapping pair globally only once.

### Mistake 10: Building transitive closure

A graph-based transitive closure would allow replacement chains that the problem does not permit.

Direct lookup is sufficient.

---

# Java Solutions

## Approach 1 — Brute Force with Mapping List

```java
class Solution {

    // Approach-1 (Brute Force + Mapping List)
    // T.C: O((n - m + 1) * m * k)
    // S.C: O(1)

    public boolean matchReplacement(
            String s, String sub, char[][] mappings) {

        int n = s.length();
        int m = sub.length();

        for (int start = 0; start <= n - m; start++) {
            boolean valid = true;

            for (int j = 0; j < m; j++) {
                char required = sub.charAt(j);
                char actual = s.charAt(start + j);

                if (required == actual) {
                    continue;
                }

                boolean found = false;

                for (char[] mapping : mappings) {
                    if (mapping[0] == required &&
                        mapping[1] == actual) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    valid = false;
                    break;
                }
            }

            if (valid) return true;
        }

        return false;
    }
}
```

## Approach 2 — Hash Set of Replacement Pairs

```java
import java.util.*;

class Solution {

    // Approach-2 (Hash Set of Replacement Pairs)
    // T.C: Expected O(k + (n - m + 1) * m)
    // S.C: O(k)

    public boolean matchReplacement(
            String s, String sub, char[][] mappings) {

        Set<Integer> allowed = new HashSet<>();

        for (char[] mapping : mappings) {
            int key = mapping[0] * 128 + mapping[1];
            allowed.add(key);
        }

        int n = s.length();
        int m = sub.length();

        for (int start = 0; start <= n - m; start++) {
            boolean valid = true;

            for (int j = 0; j < m; j++) {
                char required = sub.charAt(j);
                char actual = s.charAt(start + j);

                if (required == actual) {
                    continue;
                }

                int key = required * 128 + actual;

                if (!allowed.contains(key)) {
                    valid = false;
                    break;
                }
            }

            if (valid) return true;
        }

        return false;
    }
}
```

## Approach 3 — Direct Character Mapping Table

```java
class Solution {

    // Approach-3 (Direct Character Mapping Table)
    // T.C: O(128 * 128 + k + (n - m + 1) * m)
    // S.C: O(128 * 128) = O(1)

    public boolean matchReplacement(
            String s, String sub, char[][] mappings) {

        boolean[][] canReplace = new boolean[128][128];

        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int start = 0; start <= n - m; start++) {
            boolean valid = true;

            for (int j = 0; j < m; j++) {
                char required = sub.charAt(j);
                char actual = s.charAt(start + j);

                if (required != actual &&
                    !canReplace[required][actual]) {

                    valid = false;
                    break;
                }
            }

            if (valid) return true;
        }

        return false;
    }
}
```

---

# C++ Solutions

## Approach 1 — Brute Force with Mapping List

```cpp
class Solution {
public:

    // Approach-1 (Brute Force + Mapping List)
    // T.C: O((n - m + 1) * m * k)
    // S.C: O(1)

    bool matchReplacement(
        string s, string sub, vector<vector<char>>& mappings) {

        int n = s.size();
        int m = sub.size();

        for (int start = 0; start <= n - m; start++) {
            bool valid = true;

            for (int j = 0; j < m; j++) {
                char required = sub[j];
                char actual = s[start + j];

                if (required == actual) {
                    continue;
                }

                bool found = false;

                for (auto& mapping : mappings) {
                    if (mapping[0] == required &&
                        mapping[1] == actual) {

                        found = true;
                        break;
                    }
                }

                if (!found) {
                    valid = false;
                    break;
                }
            }

            if (valid) return true;
        }

        return false;
    }
};
```

## Approach 2 — Hash Set of Replacement Pairs

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-2 (Hash Set of Replacement Pairs)
    // T.C: Expected O(k + (n - m + 1) * m)
    // S.C: O(k)

    bool matchReplacement(
        string s, string sub, vector<vector<char>>& mappings) {

        unordered_set<int> allowed;

        for (auto& mapping : mappings) {
            int key = mapping[0] * 128 + mapping[1];
            allowed.insert(key);
        }

        int n = s.size();
        int m = sub.size();

        for (int start = 0; start <= n - m; start++) {
            bool valid = true;

            for (int j = 0; j < m; j++) {
                char required = sub[j];
                char actual = s[start + j];

                if (required == actual) {
                    continue;
                }

                int key = required * 128 + actual;

                if (!allowed.count(key)) {
                    valid = false;
                    break;
                }
            }

            if (valid) return true;
        }

        return false;
    }
};
```

## Approach 3 — Direct Character Mapping Table

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-3 (Direct Character Mapping Table)
    // T.C: O(128 * 128 + k + (n - m + 1) * m)
    // S.C: O(128 * 128) = O(1)

    bool matchReplacement(
        string s, string sub, vector<vector<char>>& mappings) {

        bool canReplace[128][128] = {};

        for (auto& mapping : mappings) {
            canReplace[
                (unsigned char)mapping[0]
            ][
                (unsigned char)mapping[1]
            ] = true;
        }

        int n = s.size();
        int m = sub.size();

        for (int start = 0; start <= n - m; start++) {
            bool valid = true;

            for (int j = 0; j < m; j++) {
                unsigned char required = sub[j];
                unsigned char actual = s[start + j];

                if (required != actual &&
                    !canReplace[required][actual]) {

                    valid = false;
                    break;
                }
            }

            if (valid) return true;
        }

        return false;
    }
};
```

---

# Python Solutions

## Approach 1 — Brute Force with Mapping List

```python
class Solution:

    # Approach-1 (Brute Force + Mapping List)
    # T.C: O((n - m + 1) * m * k)
    # S.C: O(1)

    def matchReplacement(
        self,
        s: str,
        sub: str,
        mappings: list[list[str]]
    ) -> bool:

        n = len(s)
        m = len(sub)

        for start in range(n - m + 1):
            valid = True

            for j in range(m):
                required = sub[j]
                actual = s[start + j]

                if required == actual:
                    continue

                found = False

                for mapping in mappings:
                    if (mapping[0] == required and
                            mapping[1] == actual):
                        found = True
                        break

                if not found:
                    valid = False
                    break

            if valid:
                return True

        return False
```

## Approach 2 — Hash Set of Replacement Pairs

```python
class Solution:

    # Approach-2 (Hash Set of Replacement Pairs)
    # T.C: Expected O(k + (n - m + 1) * m)
    # S.C: O(k)

    def matchReplacement(
        self,
        s: str,
        sub: str,
        mappings: list[list[str]]
    ) -> bool:

        allowed = {
            (old_char, new_char)
            for old_char, new_char in mappings
        }

        n = len(s)
        m = len(sub)

        for start in range(n - m + 1):
            valid = True

            for j in range(m):
                required = sub[j]
                actual = s[start + j]

                if (required != actual and
                        (required, actual) not in allowed):

                    valid = False
                    break

            if valid:
                return True

        return False
```

## Approach 3 — Direct Character Mapping Table

```python
class Solution:

    # Approach-3 (Direct Character Mapping Table)
    # T.C: O(128 * 128 + k + (n - m + 1) * m)
    # S.C: O(128 * 128) = O(1)

    def matchReplacement(
        self,
        s: str,
        sub: str,
        mappings: list[list[str]]
    ) -> bool:

        can_replace = [
            [False] * 128
            for _ in range(128)
        ]

        for old_char, new_char in mappings:
            can_replace[ord(old_char)][ord(new_char)] = True

        n = len(s)
        m = len(sub)

        for start in range(n - m + 1):
            valid = True

            for j in range(m):
                required = sub[j]
                actual = s[start + j]

                if (required != actual and
                        not can_replace[ord(required)][ord(actual)]):

                    valid = False
                    break

            if valid:
                return True

        return False
```

---

# Interview Explanation

A concise explanation of the recommended approach:

> We need to determine whether `sub` can be transformed into any substring of `s` using the given directional character replacements.
>
> First, I build a two-dimensional boolean mapping table. For every mapping `[old, new]`, I mark `canReplace[old][new]` as true. This gives constant-time lookup for every replacement pair.
>
> Next, I enumerate all possible starting positions of a substring in `s` whose length equals `sub.length`.
>
> For each candidate window, I compare the characters position by position. A position is valid if the characters are already equal or if the mapping table allows the character in `sub` to become the corresponding character in `s`.
>
> If every position is valid, I return true. If no candidate window works, I return false.
>
> I do not calculate transitive replacements because each position can be replaced at most once. The solution takes `O((n - m + 1) * m)` matching time and `O(1)` auxiliary space because the mapping table has a fixed size of 128 by 128.

---

# Key Takeaways

1. Enumerate all possible substring windows of the required length.
2. Compare aligned characters independently.
3. A character may remain unchanged or use one direct replacement.
4. Replacement direction matters.
5. Do not allow chained replacements at the same position.
6. The same mapping can be used at multiple positions.
7. A hash set makes replacement lookup expected `O(1)`.
8. A fixed boolean table gives direct constant-time lookup for the restricted ASCII alphabet.
9. Stop checking a window immediately when one character pair fails.
10. The recommended solution uses `O(n * m)` worst-case time and `O(1)` auxiliary space.

## Related Topics

- [Array](https://leetcode.com/tag/array/)
- [Hash Table](https://leetcode.com/tag/hash-table/)
- [String](https://leetcode.com/tag/string/)
- [String Matching](https://leetcode.com/tag/string-matching/)

## References

- [LeetCode 2301 — Match Substring After Replacement](https://leetcode.com/problems/match-substring-after-replacement/)
- [LeetCode Wiki — Explanation and Solutions](https://leetcode.doocs.org/en/lc/2301/)
- [Problem Discussion and Alternative Implementations](https://github.com/doocs/leetcode/tree/main/solution/2300-2399/2301.Match%20Substring%20After%20Replacement)

---

<div align="center">

**If this solution helped you, consider giving the repository a ⭐**

[GitHub](https://github.com/Shailendra0320) · [LeetCode](https://leetcode.com/u/Shailu03/) · [Portfolio](https://shailendra0320.github.io/shailendra-portfolio/)

</div>
