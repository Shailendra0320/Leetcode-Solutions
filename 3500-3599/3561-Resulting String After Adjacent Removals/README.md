# 3561. Resulting String After Adjacent Removals

[![LeetCode](https://img.shields.io/badge/LeetCode-3561-orange?logo=leetcode)](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)
[![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)
[![Topic](https://img.shields.io/badge/Topic-String%20%7C%20Stack-blue)](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Examples](#3-examples)
4. [Constraints](#4-constraints)
5. [Understanding the Operation](#5-understanding-the-operation)
6. [Important Observations](#6-important-observations)
7. [Core Idea](#7-core-idea)
8. [Circular Alphabet Rule](#8-circular-alphabet-rule)
9. [Approach 1: Brute Force Simulation](#9-approach-1-brute-force-simulation)
10. [Approach 2: Stack Using a Character Array](#10-approach-2-stack-using-a-character-array)
11. [Approach 3: In-Place String Builder Simulation](#11-approach-3-in-place-string-builder-simulation)
12. [Approach Comparison](#12-approach-comparison)
13. [Why the Stack Works](#13-why-the-stack-works)
14. [Algorithm](#14-algorithm)
15. [Pseudocode](#15-pseudocode)
16. [Flowcharts](#16-flowcharts)
17. [Dry Runs](#17-dry-runs)
18. [Correctness Proof](#18-correctness-proof)
19. [Complexity Analysis](#19-complexity-analysis)
20. [Java Solutions](#20-java-solutions)
21. [C++ Solutions](#21-c-solutions)
22. [Python Solutions](#22-python-solutions)
23. [Edge Cases](#23-edge-cases)
24. [Common Mistakes](#24-common-mistakes)
25. [Testing Strategy](#25-testing-strategy)
26. [Interview Explanation](#26-interview-explanation)
27. [Follow-Up Questions](#27-follow-up-questions)
28. [Key Takeaways](#28-key-takeaways)
29. [Final Recommendation](#29-final-recommendation)
30. [References](#30-references)

---

## 1. Problem Overview

| Property | Value |
|---|---|
| Problem Number | 3561 |
| Problem Name | Resulting String After Adjacent Removals |
| Platform | LeetCode |
| Difficulty | Medium |
| Primary Topic | String |
| Main Data Structure | Stack |
| Secondary Topics | Simulation, Greedy Processing, String Traversal |
| Expected Optimal Time | `O(n)` |
| Expected Auxiliary Space | `O(n)` |

The task is to repeatedly remove the **leftmost adjacent pair** whose characters are consecutive in the alphabet. The alphabet is circular, so `a` and `z` are also consecutive.

After every removal, the remaining characters join together. This can create a new removable pair that was not adjacent before. We must continue until no valid pair remains.

The final string must preserve the order of all characters that survive.

## 2. Problem Statement

You are given a string `s` consisting of lowercase English letters.

Repeatedly perform the following operation while the string has at least two characters:

1. Find the leftmost pair of adjacent characters that are consecutive in the alphabet, in either order.
2. Remove both characters.
3. Shift the remaining characters to the left to fill the gap.

The alphabet is circular. Therefore, `a` and `z` are considered consecutive.

Return the resulting string after no more operations can be performed.

**Important:** The pair can appear in either order:

- `a`, `b` is removable.
- `b`, `a` is removable.
- `y`, `z` is removable.
- `z`, `y` is removable.
- `a`, `z` is removable.
- `z`, `a` is removable.

The pair `a`, `c` is not removable because these letters are not consecutive.

## 3. Examples

### Example 1

```text
Input:  s = "abc"
Output: "c"
```

Explanation:

```text
Initial string: abc

The leftmost removable pair is "ab".

Remove "ab":
abc
--
  c

Remaining string: c
```

There is no adjacent pair in a one-character string.

Final answer:

```text
"c"
```

### Example 2

```text
Input:  s = "adcb"
Output: ""
```

Explanation:

```text
Initial string: adcb

Characters 'd' and 'c' are consecutive.
Remove "dc".

adcb
 --
a  b

Remaining string: ab
```

Now the remaining pair `a`, `b` is also consecutive.

```text
ab
--
```

After removing the pair, the string becomes empty.

Final answer:

```text
""
```

### Example 3

```text
Input:  s = "zadb"
Output: "db"
```

Explanation:

```text
Initial string: zadb

The alphabet is circular.
'z' and 'a' are consecutive.

Remove "za":

zadb
--

Remaining string: db
```

The characters `d` and `b` are not consecutive.

Final answer:

```text
"db"
```

### Additional examples

| Input | Output | Reason |
|---|---|---|
| `"a"` | `"a"` | Only one character |
| `"ab"` | `""` | Direct consecutive pair |
| `"ba"` | `""` | Reverse consecutive pair |
| `"za"` | `""` | Circular adjacency |
| `"az"` | `""` | Reverse circular adjacency |
| `"ac"` | `"ac"` | Difference is two |
| `"abc"` | `"c"` | Remove `ab` |
| `"adcb"` | `""` | Cascading removals |
| `"zadb"` | `"db"` | Remove circular pair `za` |
| `"mnop"` | `""` | Repeated consecutive pairs |
| `"ace"` | `"ace"` | No removable adjacent pair |

## 4. Constraints

```text
1 <= s.length <= 10^5
s consists only of lowercase English letters.
```

### What do the constraints tell us?

- The input can contain up to `100,000` characters.
- A quadratic solution can be too slow.
- We should avoid repeatedly rebuilding or shifting the string.
- A linear scan with a stack is appropriate.
- We only need to compare the current character with the last surviving character.

## 5. Understanding the Operation

The important detail is that a removal can make two previously separated characters adjacent.

Consider:

```text
s = "adcb"
```

Initially:

```text
a d c b
```

The pair `d`, `c` is removable.

After removing it:

```text
a b
```

The pair `a`, `b` becomes adjacent and is also removable.

This means that simply checking the original neighboring pairs once is not sufficient.

We need a mechanism that automatically checks the new adjacency created by every removal.

A stack provides exactly this behavior.

## 6. Important Observations

### Observation 1: Only adjacent characters can be removed

The operation never removes characters that are separated by another character.

### Observation 2: The leftmost valid pair must be removed

We must respect the order specified by the problem. The stack simulation processes characters from left to right and resolves a valid pair as soon as its right character is encountered.

### Observation 3: Removing a pair exposes the previous surviving character

Suppose the current processed sequence is:

```text
x y
```

If `x` and `y` form a removable pair, both disappear.

The character before `x`, if one exists, becomes the last surviving character. The next input character will be checked against that character.

### Observation 4: The alphabet is circular

The normal alphabet has 26 lowercase letters.

The ordinary consecutive pairs have a difference of one:

```text
a-b, b-c, c-d, ..., y-z
```

The circular pair is:

```text
a-z
```

Therefore, a difference of `25` must also be treated as consecutive.

### Observation 5: Every character is processed once

In a stack solution, each character is pushed at most once and popped at most once.

This gives linear time complexity.

### Observation 6: The remaining characters keep their original order

The stack only removes characters. It never changes the relative order of the characters that remain.

## 7. Core Idea

Use a stack to maintain the partially processed string.

For every character `c` in the input:

1. If the stack is empty, push `c`.
2. Otherwise, compare `c` with the top character of the stack.
3. If the two characters are consecutive in the circular alphabet, pop the stack.
4. Otherwise, push `c`.

After processing all input characters, the stack contains the resulting string.

### Consecutive-character condition

For lowercase English letters, convert each character to its numeric alphabet position:

```text
a = 0
b = 1
c = 2
...
z = 25
```

Let:

```text
difference = abs(position1 - position2)
```

The pair is removable if:

```text
difference == 1 OR difference == 25
```

Equivalent condition:

```text
abs(a - b) == 1 || abs(a - b) == 25
```

The `25` case handles the circular connection between `a` and `z`.

## 8. Circular Alphabet Rule

The alphabet is not treated as a straight line. It forms a cycle.

```text
a -> b -> c -> d -> ... -> x -> y -> z
^                                      |
|______________________________________|
```

The first and last letters are neighbors.

### Valid pairs

| Pair | Difference | Removable? |
|---|---:|---|
| `a`, `b` | 1 | Yes |
| `b`, `a` | 1 | Yes |
| `c`, `d` | 1 | Yes |
| `y`, `z` | 1 | Yes |
| `z`, `y` | 1 | Yes |
| `a`, `z` | 25 | Yes |
| `z`, `a` | 25 | Yes |

### Invalid pairs

| Pair | Difference | Removable? |
|---|---:|---|
| `a`, `c` | 2 | No |
| `a`, `d` | 3 | No |
| `b`, `e` | 3 | No |
| `m`, `o` | 2 | No |
| `x`, `a` | 23 | No |

### Helper condition

```java
private boolean isConsecutive(char a, char b) {
    int difference = Math.abs(a - b);
    return difference == 1 || difference == 25;
}
```

This helper works because the input contains only lowercase English letters.

## 9. Approach 1: Brute Force Simulation

### Intuition

The most direct way is to simulate the exact operation described in the problem.

Repeatedly:

1. Scan the current string from left to right.
2. Find the first adjacent pair that is consecutive.
3. Remove that pair.
4. Start scanning again because the removal may have created a new adjacent pair.
5. Stop when a complete scan finds no removable pair.

### Algorithm

```text
1. Store the input in a mutable string.
2. Set a flag indicating whether a removal occurred.
3. Scan from index 0 to length - 2.
4. If the current pair is consecutive:
      Remove both characters.
      Mark that a removal occurred.
      Restart scanning.
5. If no pair was removed in a complete scan:
      Return the current string.
```

### Pseudocode

```text
function resultingString(s):

    repeat:
        removed = false

        for i from 0 to length(s) - 2:

            if isConsecutive(s[i], s[i + 1]):

                remove characters at i and i + 1
                removed = true
                break

        if removed == false:
            return s
```

### Example

```text
Input: "adcb"
```

First scan:

```text
a d c b
  ---
```

Remove `dc`:

```text
ab
```

Restart the scan.

Second scan:

```text
a b
---
```

Remove `ab`:

```text
""
```

No more operations are possible.

### Complexity Analysis

Let `n` be the original string length.

- A scan can take `O(n)` time.
- Removing characters from a mutable string may also require shifting characters.
- In the worst case, many removals and rescans are needed.

**Time Complexity:** `O(n^2)` in the worst case.

**Space Complexity:** Depends on the mutable string implementation. If a separate mutable copy is used, it requires `O(n)` storage.

### Advantages

- Directly follows the problem statement.
- Easy to understand.
- Useful as a reference implementation for small test cases.

### Disadvantages

- Repeated scanning is inefficient.
- Character deletion may require shifting.
- Does not scale well to `n = 10^5`.

**Conclusion:** This approach is useful for understanding the operation, but the stack approach is preferable.

## 10. Approach 2: Stack Using a Character Array

### Intuition

A stack stores the characters that have survived so far.

Instead of physically deleting characters from the original string, we maintain a stack pointer.

For each new character:

- Compare it with the character at the top of the stack.
- If they are consecutive, decrease the stack pointer.
- Otherwise, place the current character at the next stack position.

A character array can implement the stack efficiently.

### Why does this work?

Suppose the current stack is:

```text
[a, d]
```

The next character is:

```text
c
```

Since `d` and `c` are consecutive, remove `d`:

```text
[a]
```

The next character will now be checked against `a`, not `d`.

This automatically handles cascading removals.

### Algorithm

```text
1. Create a character array of size n.
2. Set top = 0.
3. Traverse each character c in s:
      If top > 0 and stack[top - 1] and c are consecutive:
          Decrease top.
      Otherwise:
          stack[top] = c.
          Increase top.
4. Return the first top characters of the array.
```

### Pseudocode

```text
function resultingString(s):

    stack = character array of size n
    top = 0

    for each character c in s:

        if top > 0 AND isConsecutive(stack[top - 1], c):
            top = top - 1

        else:
            stack[top] = c
            top = top + 1

    return stack[0 ... top - 1]
```

### Complexity Analysis

Each input character is processed exactly once.

Each character is either pushed or causes one pop.

**Time Complexity:** `O(n)`

**Space Complexity:** `O(n)`

### Advantages

- Linear time.
- No repeated string shifting.
- Easy to implement.
- Handles circular adjacency.
- Efficient for the maximum input size.

### Disadvantages

- Requires an auxiliary character array.
- Uses additional `O(n)` memory.

**Conclusion:** This is an optimal and efficient implementation of stack-based simulation.

## 11. Approach 3: In-Place String Builder Simulation

### Intuition

A mutable string can also behave like a stack.

In Java, `StringBuilder` supports:

- `append()` to push a character.
- `setLength(length - 1)` to pop the last character.
- `charAt(length - 1)` to inspect the top character.

In C++, a `string` supports:

- `push_back()` to push.
- `pop_back()` to pop.
- `back()` to inspect the top.

In Python, a list of characters supports:

- `append()` to push.
- `pop()` to pop.
- `stack[-1]` to inspect the top.

### Algorithm

```text
1. Create an empty mutable result.
2. Traverse the input from left to right.
3. If result is not empty:
      Compare its last character with the current character.
4. If they are consecutive:
      Remove the last character from result.
5. Otherwise:
      Append the current character.
6. Return result.
```

### Pseudocode

```text
function resultingString(s):

    result = empty mutable sequence

    for each character c in s:

        if result is not empty
           AND isConsecutive(result.last, c):

            remove result.last

        else:

            append c to result

    return result as string
```

### Complexity Analysis

- Every input character is visited once.
- Appending is amortized `O(1)`.
- Removing the last character is `O(1)`.

**Time Complexity:** `O(n)`

**Space Complexity:** `O(n)`

### Advantages

- Concise implementation.
- No separate stack class is needed.
- Efficient append and remove-last operations.
- Easy to translate between Java, C++, and Python.

### Disadvantages

- Requires a mutable result buffer.
- The implementation must remove only the final character, not an arbitrary middle character.

**Conclusion:** This is the cleanest practical implementation for most languages.

## 12. Approach Comparison

| Feature | Brute Force | Character Array Stack | Mutable Result Stack |
|---|---|---|---|
| Main technique | Repeated simulation | Stack | Stack |
| Traversals | Multiple | One | One |
| Time | `O(n^2)` worst case | `O(n)` | `O(n)` |
| Space | `O(n)` copy possible | `O(n)` | `O(n)` |
| Cascading removals | Restart scan | Automatic | Automatic |
| Circular pair | Explicit check | Explicit check | Explicit check |
| Recommended | No | Yes | Yes |

### Which approach should be selected?

- Choose brute force only to understand the operation.
- Choose a character array if you want explicit stack control.
- Choose a mutable result string for concise and efficient code.

The mutable result implementation is the recommended practical solution.

## 13. Why the Stack Works

The stack contains exactly the characters that remain after processing the prefix of the input string.

When a new character arrives, only one possible new pair needs to be checked: the current character and the last character that survived.

If they are removable, both disappear. The previous stack character becomes the new last surviving character.

If they are not removable, the current character remains at the end.

This is precisely the local behavior needed to simulate the repeated removals.

### Key invariant

After processing the first `i` input characters:

> The stack represents the fully reduced result of that processed prefix.

The invariant is maintained after every new character:

- If the current character does not form a removable pair with the stack top, appending it gives the correct reduced prefix.
- If it does form a removable pair, removing the stack top gives the reduced prefix after the pair disappears.

At the end, the entire input has been processed, so the stack is the final resulting string.

## 14. Algorithm

### Step-by-step

1. Read the input string `s`.
2. Create an empty stack or mutable result.
3. Iterate through each character.
4. If the result is empty, append the current character.
5. Otherwise, calculate the absolute difference between the current character and the last character in the result.
6. If the difference is `1` or `25`, remove the last character.
7. Otherwise, append the current character.
8. Convert the result to a string and return it.

### Character comparison

```text
difference = abs(lastCharacter - currentCharacter)

if difference == 1 OR difference == 25:
    remove the pair
else:
    keep both characters
```

## 15. Pseudocode

```text
function isConsecutive(a, b):

    difference = absolute_value(a - b)

    return difference == 1 OR difference == 25


function resultingString(s):

    stack = empty stack

    for each character current in s:

        if stack is not empty
           AND isConsecutive(stack.top, current):

            stack.pop()

        else:

            stack.push(current)

    answer = convert stack to string

    return answer
```

## 16. Flowcharts

### Flowchart 1: Brute Force Simulation

```mermaid
flowchart TD
    A([Start]) --> B[Read input string]
    B --> C[Start scanning from left]
    C --> D{Found a consecutive adjacent pair?}
    D -- Yes --> E[Remove the leftmost pair]
    E --> C
    D -- No --> F[Return current string]
    F --> G([End])
```

### Flowchart 2: Stack-Based Simulation

```mermaid
flowchart TD
    A([Start]) --> B[Read input string]
    B --> C[Create empty stack]
    C --> D[Read next character]
    D --> E{Any character left?}
    E -- No --> K[Convert stack to string]
    K --> L[Return answer]
    L --> M([End])
    E -- Yes --> F{Is stack empty?}
    F -- Yes --> J[Push current character]
    F -- No --> G{Are stack top and current character consecutive?}
    G -- Yes --> H[Pop stack top]
    G -- No --> J
    H --> D
    J --> D
```

### Flowchart 3: Circular Adjacency Check

```mermaid
flowchart TD
    A([Compare two characters]) --> B[Calculate absolute difference]
    B --> C{Difference equals 1?}
    C -- Yes --> D[Pair is removable]
    C -- No --> E{Difference equals 25?}
    E -- Yes --> D
    E -- No --> F[Pair is not removable]
    D --> G([Return true])
    F --> H([Return false])
```

## 17. Dry Runs

### Dry Run 1: `s = "abc"`

Initial state:

```text
Input: abc
Stack: []
```

| Step | Current | Stack before | Comparison | Operation | Stack after |
|---:|---|---|---|---|---|
| 1 | `a` | `[]` | Empty | Push `a` | `[a]` |
| 2 | `b` | `[a]` | `a-b`, difference 1 | Pop `a` | `[]` |
| 3 | `c` | `[]` | Empty | Push `c` | `[c]` |

Final stack:

```text
[c]
```

Output:

```text
"c"
```

### Dry Run 2: `s = "adcb"`

Initial state:

```text
Input: adcb
Stack: []
```

| Step | Current | Stack before | Comparison | Operation | Stack after |
|---:|---|---|---|---|---|
| 1 | `a` | `[]` | Empty | Push | `[a]` |
| 2 | `d` | `[a]` | Difference 3 | Push | `[a,d]` |
| 3 | `c` | `[a,d]` | Difference 1 | Pop `d` | `[a]` |
| 4 | `b` | `[a]` | Difference 1 | Pop `a` | `[]` |

Output:

```text
""
```

Notice that removing `d` and `c` exposes `a` to the next character `b`. The stack handles this automatically.

### Dry Run 3: `s = "zadb"`

Initial state:

```text
Input: zadb
Stack: []
```

| Step | Current | Stack before | Comparison | Operation | Stack after |
|---:|---|---|---|---|---|
| 1 | `z` | `[]` | Empty | Push | `[z]` |
| 2 | `a` | `[z]` | Difference 25 | Pop `z` | `[]` |
| 3 | `d` | `[]` | Empty | Push | `[d]` |
| 4 | `b` | `[d]` | Difference 2 | Push | `[d,b]` |

Output:

```text
"db"
```

### Dry Run 4: `s = "az"`

| Step | Current | Stack before | Comparison | Operation | Stack after |
|---:|---|---|---|---|---|
| 1 | `a` | `[]` | Empty | Push | `[a]` |
| 2 | `z` | `[a]` | Difference 25 | Pop | `[]` |

Output:

```text
""
```

### Dry Run 5: `s = "ac"`

| Step | Current | Stack before | Comparison | Operation | Stack after |
|---:|---|---|---|---|---|
| 1 | `a` | `[]` | Empty | Push | `[a]` |
| 2 | `c` | `[a]` | Difference 2 | Push | `[a,c]` |

Output:

```text
"ac"
```

### Dry Run 6: `s = "mnop"`

| Step | Current | Stack before | Comparison | Operation | Stack after |
|---:|---|---|---|---|---|
| 1 | `m` | `[]` | Empty | Push | `[m]` |
| 2 | `n` | `[m]` | Difference 1 | Pop | `[]` |
| 3 | `o` | `[]` | Empty | Push | `[o]` |
| 4 | `p` | `[o]` | Difference 1 | Pop | `[]` |

Output:

```text
""
```

### Dry Run 7: `s = "abdc"`

| Step | Current | Stack before | Comparison | Operation | Stack after |
|---:|---|---|---|---|---|
| 1 | `a` | `[]` | Empty | Push | `[a]` |
| 2 | `b` | `[a]` | Difference 1 | Pop | `[]` |
| 3 | `d` | `[]` | Empty | Push | `[d]` |
| 4 | `c` | `[d]` | Difference 1 | Pop | `[]` |

Output:

```text
""
```

### Dry Run 8: No removable pairs

```text
Input: "aceg"
```

All neighboring differences are two.

```text
a -> push
c -> push
e -> push
g -> push
```

Output:

```text
"aceg"
```

## 18. Correctness Proof

We prove that the stack algorithm returns the string obtained after all required removals.

### Invariant

After processing the first `i` characters of the input, the stack contains the reduced result of that prefix.

A reduced result means that no valid adjacent pair remains within the processed prefix.

### Base Case

Before processing any characters, the prefix is empty and the stack is empty.

The stack correctly represents the reduced result of the empty prefix.

Therefore, the invariant holds initially.

### Inductive Hypothesis

Assume that after processing the first `i` characters, the stack contains the correct reduced result of that prefix.

### Inductive Step

Now process the next character `c`.

There are two cases.

**Case 1: The stack is empty or its top is not consecutive with `c`.**

No removable pair is created at the end of the current reduced prefix.

Therefore, `c` must remain in the result. Pushing it onto the stack gives the correct reduced result for the longer prefix.

**Case 2: The stack top is consecutive with `c`.**

The stack top and `c` form a removable adjacent pair.

The algorithm removes the stack top instead of adding `c`, which removes both characters from the resulting sequence.

The character before the removed stack top, if present, becomes the new last character. Any later input character will be compared with that new top, so newly created adjacencies are handled as processing continues.

Thus, the stack remains the correct reduced representation.

### Termination

The algorithm processes every character exactly once.

After the final character is processed, the stack contains the reduced result of the entire input string.

Therefore, the algorithm returns the required resulting string.

## 19. Complexity Analysis

Let `n` be the length of the input string.

### Time Complexity

The input is traversed once.

For every character:

- We inspect the stack top at most once.
- We perform at most one push or one pop.
- The comparison takes constant time.

Each character is pushed at most once and popped at most once.

Therefore:

```text
T.C: O(n)
```

### Space Complexity

In the worst case, no pair is removable.

For example:

```text
s = "acegikmo..."
```

Every character remains in the stack.

The stack can therefore contain all `n` characters.

```text
S.C: O(n)
```

### Complexity Summary

| Metric | Complexity |
|---|---|
| Time | `O(n)` |
| Auxiliary Space | `O(n)` |
| Input Traversals | One |
| Pushes | At most `n` |
| Pops | At most `n` |
| Character Comparisons | At most `n` |

## 20. Java Solutions

### Approach 1: Brute Force Simulation

```java
// Approach-1 (Brute Force Simulation)
// T.C: O(n^2) worst case
// S.C: O(n)

class Solution {
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        StringBuilder str = new StringBuilder(s);

        while (true) {
            boolean removed = false;

            for (int i = 0; i < str.length() - 1; i++) {
                if (isConsecutive(str.charAt(i), str.charAt(i + 1))) {
                    str.delete(i, i + 2);
                    removed = true;
                    break;
                }
            }

            if (!removed) {
                return str.toString();
            }
        }
    }
}
```

### Approach 2: Character Array Stack

```java
// Approach-2 (Character Array Stack)
// T.C: O(n)
// S.C: O(n)

class Solution {
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        int n = s.length();

        char[] stack = new char[n];
        int top = 0;

        for (int i = 0; i < n; i++) {
            char current = s.charAt(i);

            if (top > 0 &&
                isConsecutive(stack[top - 1], current)) {

                top--;
            } else {
                stack[top] = current;
                top++;
            }
        }

        return new String(stack, 0, top);
    }
}
```

### Approach 3: StringBuilder as a Stack

```java
// Approach-3 (StringBuilder Stack Simulation)
// T.C: O(n)
// S.C: O(n)

class Solution {
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        StringBuilder result = new StringBuilder();

        for (char current : s.toCharArray()) {

            if (result.length() > 0 &&
                isConsecutive(
                    result.charAt(result.length() - 1),
                    current
                )) {

                result.setLength(result.length() - 1);

            } else {
                result.append(current);
            }
        }

        return result.toString();
    }
}
```

## 21. C++ Solutions

### Approach 1: Brute Force Simulation

```cpp
// Approach-1 (Brute Force Simulation)
// T.C: O(n^2) worst case
// S.C: O(n)

class Solution {
private:
    bool isConsecutive(char a, char b) {
        int diff = abs(a - b);
        return diff == 1 || diff == 25;
    }

public:
    string resultingString(string s) {
        while (true) {
            bool removed = false;

            for (int i = 0; i + 1 < (int)s.size(); i++) {
                if (isConsecutive(s[i], s[i + 1])) {
                    s.erase(i, 2);
                    removed = true;
                    break;
                }
            }

            if (!removed) {
                return s;
            }
        }
    }
};
```

### Approach 2: Character Array / Vector Stack

```cpp
// Approach-2 (Vector Stack)
// T.C: O(n)
// S.C: O(n)

class Solution {
private:
    bool isConsecutive(char a, char b) {
        int diff = abs(a - b);
        return diff == 1 || diff == 25;
    }

public:
    string resultingString(string s) {
        string st;

        for (char current : s) {
            if (!st.empty() &&
                isConsecutive(st.back(), current)) {

                st.pop_back();

            } else {
                st.push_back(current);
            }
        }

        return st;
    }
};
```

### Approach 3: In-Place Output Buffer

```cpp
// Approach-3 (Mutable String as Stack)
// T.C: O(n)
// S.C: O(n)

class Solution {
private:
    bool isConsecutive(char a, char b) {
        int diff = abs(a - b);
        return diff == 1 || diff == 25;
    }

public:
    string resultingString(string s) {
        string result;
        result.reserve(s.size());

        for (char current : s) {
            if (!result.empty() &&
                isConsecutive(result.back(), current)) {

                result.pop_back();

            } else {
                result.push_back(current);
            }
        }

        return result;
    }
};
```

## 22. Python Solutions

### Approach 1: Brute Force Simulation

```python
# Approach-1 (Brute Force Simulation)
# T.C: O(n^2) worst case
# S.C: O(n)

class Solution:
    def isConsecutive(self, a: str, b: str) -> bool:
        diff = abs(ord(a) - ord(b))
        return diff == 1 or diff == 25

    def resultingString(self, s: str) -> str:
        chars = list(s)

        while True:
            removed = False

            for i in range(len(chars) - 1):
                if self.isConsecutive(chars[i], chars[i + 1]):
                    del chars[i:i + 2]
                    removed = True
                    break

            if not removed:
                return "".join(chars)
```

### Approach 2: Stack Using a List

```python
# Approach-2 (Stack Using List)
# T.C: O(n)
# S.C: O(n)

class Solution:
    def isConsecutive(self, a: str, b: str) -> bool:
        diff = abs(ord(a) - ord(b))
        return diff == 1 or diff == 25

    def resultingString(self, s: str) -> str:
        stack = []

        for current in s:
            if stack and self.isConsecutive(stack[-1], current):
                stack.pop()
            else:
                stack.append(current)

        return "".join(stack)
```

### Approach 3: Compact Stack Simulation

```python
# Approach-3 (Compact Stack Simulation)
# T.C: O(n)
# S.C: O(n)

class Solution:
    def resultingString(self, s: str) -> str:
        stack = []

        for current in s:
            if stack:
                diff = abs(ord(stack[-1]) - ord(current))

                if diff == 1 or diff == 25:
                    stack.pop()
                    continue

            stack.append(current)

        return "".join(stack)
```

## 23. Edge Cases

A reliable implementation must handle the following cases.

| Case | Input | Expected Output | What it tests |
|---|---|---|---|
| Single character | `"a"` | `"a"` | Minimum input |
| Direct pair | `"ab"` | `""` | Normal adjacency |
| Reverse pair | `"ba"` | `""` | Either order |
| Circular pair | `"az"` | `""` | Circular alphabet |
| Reverse circular pair | `"za"` | `""` | Circular alphabet |
| No removal | `"ace"` | `"ace"` | Non-consecutive letters |
| Multiple removals | `"adcb"` | `""` | Cascading behavior |
| Partial removal | `"zadb"` | `"db"` | Circular removal |
| All pairs | `"mnop"` | `""` | Repeated pair removal |
| Remaining suffix | `"abcde"` | `"c"` | Sequential processing |
| Unchanged string | `"bdfh"` | `"bdfh"` | No valid pair |
| Mixed result | `"abcf"` | `"cf"` | Removal plus survivors |

### Edge Case 1: Single character

```text
Input: "x"
Output: "x"
```

The stack receives the only character. No comparison is needed.

### Edge Case 2: Complete removal

```text
Input: "ab"
Output: ""
```

The first character is pushed. The second character removes it.

### Edge Case 3: Circular adjacency

```text
Input: "za"
Output: ""
```

The absolute character difference is `25`, so the pair must be removed.

### Edge Case 4: No valid pair

```text
Input: "ace"
Output: "ace"
```

Every neighboring difference is two. All characters remain.

### Edge Case 5: Cascading removal

```text
Input: "adcb"
Output: ""
```

The first removal exposes another valid pair. The stack naturally handles it.

## 24. Common Mistakes

### Mistake 1: Checking only a difference of one

Incorrect:

```java
Math.abs(a - b) == 1
```

This misses the circular pair `a` and `z`.

Correct:

```java
int diff = Math.abs(a - b);
return diff == 1 || diff == 25;
```

### Mistake 2: Treating the alphabet as non-circular

The problem explicitly says that `a` and `z` are consecutive.

Always handle both directions:

```text
a-z
z-a
```

### Mistake 3: Checking only original adjacent pairs

A removal can make two previously separated characters adjacent.

For example:

```text
adcb
```

Removing `dc` creates `ab`.

A single pass over the original neighboring pairs without maintaining state can miss this.

### Mistake 4: Using an ordinary queue

The new comparison must be made with the last surviving character. A stack naturally supports this last-in, first-out behavior.

### Mistake 5: Removing from the middle of a string repeatedly

Repeated deletion shifts characters and can lead to quadratic runtime.

Use a stack or mutable output buffer instead.

### Mistake 6: Forgetting the empty stack condition

Before reading the top element, check that the stack is not empty.

Incorrect:

```python
if abs(ord(stack[-1]) - ord(current)) in (1, 25):
    stack.pop()
```

Correct:

```python
if stack and abs(ord(stack[-1]) - ord(current)) in (1, 25):
    stack.pop()
```

### Mistake 7: Returning the original string

The answer is the reduced string after all operations, not the original input.

Return the contents of the stack.

### Mistake 8: Using an inefficient mutable operation

In Java, avoid deleting arbitrary middle characters in the optimal solution.

Use:

```java
result.setLength(result.length() - 1);
```

This removes the final character in constant time.

## 25. Testing Strategy

### Basic tests

```text
"a"       -> "a"
"ab"      -> ""
"ac"      -> "ac"
"abc"     -> "c"
```

### Circular alphabet tests

```text
"az"      -> ""
"za"      -> ""
"bz"      -> "bz"
"ay"      -> "ay"
```

### Cascading tests

```text
"adcb"    -> ""
"mnop"    -> ""
"abcde"   -> "c"
```

### Mixed tests

```text
"zadb"    -> "db"
"abcf"    -> "cf"
"aceg"    -> "aceg"
```

### Large input test

The constraints allow up to `100,000` characters.

The stack approach should process such an input in linear time.

## 26. Interview Explanation

### Short explanation

I use a stack to simulate the removal process efficiently. I traverse the string from left to right. For each character, I compare it with the top of the stack. If their absolute character difference is either `1` or `25`, they are consecutive in the circular alphabet, so I remove the stack top. Otherwise, I push the current character. At the end, the stack contains the resulting string.

### Why a stack?

Removing a pair can create a new adjacent pair with the character immediately before it. A stack exposes that previous surviving character as soon as the top is removed. Therefore, we do not need to restart scanning the string.

### Complexity answer

Each character is pushed at most once and popped at most once.

- Time: `O(n)`
- Space: `O(n)`

### What makes the problem tricky?

The circular alphabet condition and cascading removals are the two important details.

## 27. Follow-Up Questions

### Q1. Why do we need a stack?

Because after removing a pair, the previous surviving character may become adjacent to the next character. A stack makes that character immediately accessible.

### Q2. Why is the time complexity linear?

Each character is processed once. It can be pushed once and popped at most once.

### Q3. Why do we check for a difference of 25?

There are 26 lowercase English letters. The distance between `a` and `z` in character codes is 25, and the problem treats them as neighbors.

### Q4. Can we solve the problem without an explicit stack?

Yes. A mutable string, character array, or list can serve as a stack as long as we can inspect and remove its final element efficiently.

### Q5. Can the answer be empty?

Yes. For example:

```text
s = "ab"
answer = ""
```

### Q6. What happens if no pair can be removed?

The original string is returned unchanged.

### Q7. Does the order of remaining characters change?

No. The operation only removes characters. It never rearranges the survivors.

### Q8. What is the maximum stack size?

At most `n`, when no pair can be removed.

### Q9. Why is repeated deletion inefficient?

Deleting characters from the middle shifts the remaining suffix. Repeating this operation can take quadratic time.

### Q10. Is the stack solution suitable for the maximum constraint?

Yes. Its `O(n)` time complexity is suitable for `n <= 10^5`.

## 28. Key Takeaways

1. Recognize that removals can create new adjacent pairs.
2. Use a stack to maintain the reduced prefix.
3. Compare only the current character and the last surviving character.
4. Treat `a` and `z` as consecutive.
5. Use an absolute difference of `1` or `25`.
6. Avoid repeated deletion and rescanning.
7. Each character is pushed at most once and popped at most once.
8. The optimal time complexity is `O(n)`.
9. The auxiliary space complexity is `O(n)`.
10. A mutable output string can be used directly as a stack.

## 29. Final Recommendation

<details>
<summary>Recommended implementation strategy</summary>

Use **Approach 3: Mutable String / Stack Simulation**.

Why?

- One traversal of the input.
- Constant-time comparison with the last surviving character.
- Constant-time removal from the end.
- Correctly handles cascading removals.
- Correctly handles circular adjacency.
- Simple to implement in Java, C++, and Python.

Final complexity:

```text
T.C: O(n)
S.C: O(n)
```

</details>

### Final algorithm in one line

For each character, pop the last surviving character if the pair is alphabetically consecutive (difference `1` or `25`); otherwise, append the current character.

## 30. References

- [LeetCode — 3561. Resulting String After Adjacent Removals](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)
- [LeetCode Wiki — Problem Description and Stack Solution](https://leetcode.doocs.org/en/lc/3561/)

---

## Repository Information

**Suggested folder:**

```text
C:\Leetcode_Solutions
└── 3500-3599
    └── 3561-Resulting String After Adjacent Removals
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```

**Suggested commit message:**

```text
Add solutions for LeetCode 3561
```

---

<p align="center">
  <b>LeetCode 3561 — Resulting String After Adjacent Removals</b><br>
  Stack • String • Simulation • Circular Alphabet
</p>
