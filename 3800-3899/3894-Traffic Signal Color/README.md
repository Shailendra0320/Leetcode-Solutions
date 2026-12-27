# [3894. Traffic Signal Color](https://leetcode.com/problems/traffic-signal-color/)

![LeetCode](https://img.shields.io/badge/LeetCode-3894-orange?style=for-the-badge&logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Topics](https://img.shields.io/badge/Topics-Math%20%7C%20String%20%7C%20Simulation-blue?style=for-the-badge)
![Complexity](https://img.shields.io/badge/Time-O(1)-success?style=for-the-badge)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?style=flat&logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?style=flat&logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?style=flat&logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?style=flat&logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Signal Rules](#3-signal-rules)
4. [Examples](#4-examples)
5. [Constraints](#5-constraints)
6. [Understanding the Conditions](#6-understanding-the-conditions)
7. [Key Observations](#7-key-observations)
8. [Approach 1: Conditional Simulation](#8-approach-1-conditional-simulation)
9. [Approach 2: Switch Statement](#9-approach-2-switch-statement)
10. [Approach 3: Lookup Table](#10-approach-3-lookup-table)
11. [Approach Comparison](#11-approach-comparison)
12. [Boundary Analysis](#12-boundary-analysis)
13. [Dry Runs](#13-dry-runs)
14. [Correctness Proof](#14-correctness-proof)
15. [Complexity Analysis](#15-complexity-analysis)
16. [Java Solutions](#16-java-solutions)
17. [C++ Solutions](#17-c-solutions)
18. [Python Solutions](#18-python-solutions)
19. [Edge Cases](#19-edge-cases)
20. [Common Mistakes](#20-common-mistakes)
21. [Testing Checklist](#21-testing-checklist)
22. [Interview Explanation](#22-interview-explanation)
23. [Key Takeaways](#23-key-takeaways)

---

# 1. Problem Overview

| Property | Value |
|---|---|
| Problem Number | 3894 |
| Problem Name | Traffic Signal Color |
| Difficulty | Easy |
| Topics | Math, String, Simulation |
| Input | Integer `timer` |
| Output | Signal color as a string |
| Main Technique | Conditional Statements |
| Optimal Time | `O(1)` |
| Auxiliary Space | `O(1)` |

We are given an integer representing the remaining time on a traffic signal. We must determine the signal's current color using a small set of rules.

The signal has three valid states:

- `Green` when the timer is exactly `0`.
- `Orange` when the timer is exactly `30`.
- `Red` when the timer is greater than `30` and at most `90`.

If none of these conditions is satisfied, return `Invalid`.

This is a direct conditional-logic problem. No loop or advanced data structure is required.

---

# 2. Problem Statement

You are given an integer `timer` representing the remaining time, in seconds, on a traffic signal.

The signal follows these rules:

1. If `timer == 0`, the signal is `"Green"`.
2. If `timer == 30`, the signal is `"Orange"`.
3. If `30 < timer <= 90`, the signal is `"Red"`.

Return the current state of the signal. If none of the above conditions is met, return `"Invalid"`.

## Important interpretation

The conditions are exact:

- `timer == 0` is a single value.
- `timer == 30` is a single value.
- Red has an exclusive lower bound and an inclusive upper bound.
- Every other value is invalid.

Examples of boundary interpretation:

- `timer = 30` is Orange, not Red.
- `timer = 31` is Red.
- `timer = 90` is Red.
- `timer = 91` is Invalid.
- `timer = 5` is Invalid.

---

# 3. Signal Rules

| Timer condition | Signal state |
|---|---|
| `timer == 0` | `"Green"` |
| `timer == 30` | `"Orange"` |
| `30 < timer <= 90` | `"Red"` |
| Any other value | `"Invalid"` |

## Number-line interpretation

```text
0       1 ........ 29       30       31 ........ 90       91 ........ 1000
|         INVALID            |          RED                INVALID
GREEN                       ORANGE
```

The mathematical sets are:

\[
Green = \{0\}
\]

\[
Orange = \{30\}
\]

\[
Red = (30,90]
\]

For integer inputs, the Red interval is equivalent to:

\[
31 \le timer \le 90
\]

The direct condition `timer > 30 && timer <= 90` most closely matches the statement.

---

# 4. Examples

## Example 1

**Input:**

```text
timer = 60
```

**Output:**

```text
"Red"
```

**Explanation:**

Since:

\[
30 < 60 \le 90
\]

the timer satisfies the Red condition. Therefore, return `"Red"`.

## Example 2

**Input:**

```text
timer = 5
```

**Output:**

```text
"Invalid"
```

**Explanation:**

The value `5` is not equal to `0`, is not equal to `30`, and is not in the interval `(30, 90]`.

Therefore, return `"Invalid"`.

## Additional illustrative examples

| Input timer | Output | Explanation |
|---:|---|---|
| `0` | `"Green"` | Exact Green value |
| `1` | `"Invalid"` | No rule matches |
| `29` | `"Invalid"` | Below the Orange value |
| `30` | `"Orange"` | Exact Orange value |
| `31` | `"Red"` | First integer in Red interval |
| `60` | `"Red"` | Inside Red interval |
| `90` | `"Red"` | Inclusive upper boundary |
| `91` | `"Invalid"` | Above Red interval |
| `1000` | `"Invalid"` | Outside all valid conditions |

---

# 5. Constraints

```text
0 <= timer <= 1000
```

## Constraint analysis

- The timer is always a non-negative integer.
- The maximum timer value is `1000`.
- All required comparisons take constant time.
- Negative values do not occur under the constraints.
- The implementation must return `Invalid` for values not covered by the three valid rules.

---

# 6. Understanding the Conditions

The key task is translating the natural-language rules into exact Boolean expressions.

## Condition 1: Green

The signal is Green only when the timer equals zero.

```java
timer == 0
```

Do not replace equality with `timer <= 0`; the rule specifies an exact value.

## Condition 2: Orange

The signal is Orange only when the timer equals thirty.

```java
timer == 30
```

This value must not be included in the Red interval.

## Condition 3: Red

The signal is Red when the timer is strictly greater than thirty and less than or equal to ninety.

```java
timer > 30 && timer <= 90
```

Both comparisons are necessary:

- `timer > 30` excludes `30`.
- `timer <= 90` includes `90` and excludes larger values.

## Condition 4: Invalid

If none of the earlier conditions matches, return:

```java
"Invalid"
```

This default case handles all remaining allowed inputs.

---

# 7. Key Observations

## Observation 1: Only three valid cases exist

There is no need to simulate the passage of time. The input already gives the remaining time. We only classify that value.

## Observation 2: The conditions do not overlap

The valid cases are mutually exclusive:

- Zero cannot equal thirty.
- The Red condition requires a value strictly greater than thirty.
- Therefore, thirty cannot be both Orange and Red.

## Observation 3: Boundary values are important

Incorrect:

```java
timer >= 30 && timer <= 90
```

This incorrectly classifies `30` as Red.

Correct:

```java
timer > 30 && timer <= 90
```

## Observation 4: No extra data structure is required

There is no collection to maintain and no repeated operation to process. A few comparisons are sufficient.

## Observation 5: The solution is constant time

The number of conditions is fixed and does not depend on the numerical value of `timer`.

---

# 8. Approach 1: Conditional Simulation

## Idea

Use an `if-else` sequence to check each rule:

1. If `timer` is zero, return `"Green"`.
2. If `timer` is thirty, return `"Orange"`.
3. If `timer` is in `(30, 90]`, return `"Red"`.
4. Otherwise, return `"Invalid"`.

This is the most direct implementation of the problem statement.

## Algorithm

```text
function trafficSignal(timer):

    if timer == 0:
        return "Green"

    if timer == 30:
        return "Orange"

    if timer > 30 AND timer <= 90:
        return "Red"

    return "Invalid"
```

## Why this approach works

Every valid signal state has a corresponding condition. Since the conditions are mutually exclusive, at most one valid condition can match.

If none matches, the default result is `"Invalid"`.

## Complexity

- Time: `O(1)` — at most three comparisons.
- Auxiliary space: `O(1)` — no additional data structure is used.

## Recommendation

This is the recommended approach because it is simple, readable, and directly reflects the specification.

---

# 9. Approach 2: Switch Statement

## Idea

A switch statement can handle the two exact timer values:

- `0` maps to Green.
- `30` maps to Orange.

The remaining Red interval is a range, so it is checked separately.

A conventional switch on an integer cannot directly represent an interval such as `(30, 90]`. Therefore, combine `switch` with a range condition.

## Pseudocode

```text
function trafficSignal(timer):

    switch timer:

        case 0:
            return "Green"

        case 30:
            return "Orange"

    if timer > 30 AND timer <= 90:
        return "Red"

    return "Invalid"
```

## Complexity

- Time: `O(1)`.
- Auxiliary space: `O(1)`.

## When to use it

This style can be useful when a problem has several exact-value cases and a small number of additional range checks. For this problem, ordinary conditional statements are more straightforward.

---

# 10. Approach 3: Lookup Table

## Idea

Store the exact-value mappings in a dictionary or map:

```text
0  -> Green
30 -> Orange
```

First, check whether the timer is present in the mapping.

If it is not, check whether it belongs to the Red interval. Otherwise, return Invalid.

## Pseudocode

```text
function trafficSignal(timer):

    exactStates = {
        0: "Green",
        30: "Orange"
    }

    if timer exists in exactStates:
        return exactStates[timer]

    if timer > 30 AND timer <= 90:
        return "Red"

    return "Invalid"
```

## Complexity

The lookup table contains a fixed number of entries.

- Expected time: `O(1)`.
- Auxiliary space: `O(1)`.

## When to use it

A lookup table is useful when a problem contains many exact-value mappings. It separates mapping data from decision logic. For only two exact values and one interval, it is not necessary.

---

# 11. Approach Comparison

| Feature | Conditional Checks | Switch + Range | Lookup Table |
|---|---|---|---|
| Main technique | If-else | Switch and if | Map lookup |
| Time | `O(1)` | `O(1)` | Expected `O(1)` |
| Auxiliary space | `O(1)` | `O(1)` | `O(1)` |
| Easy to read | Yes | Yes | Yes |
| Handles ranges directly | Yes | Separate check | Separate check |
| Extra data structure | No | No | Small fixed map |
| Recommendation | Best | Alternative | Alternative |

## Best approach

**Approach 1: Conditional Simulation**

It uses the fewest concepts and is the clearest translation of the given rules.

---

# 12. Boundary Analysis

Boundary testing is important because the Red rule uses an exclusive lower limit and an inclusive upper limit.

| Timer | Green check | Orange check | Red check | Final answer |
|---:|---|---|---|---|
| `0` | True | Not needed | Not needed | Green |
| `1` | False | False | False | Invalid |
| `29` | False | False | False | Invalid |
| `30` | False | True | Not needed | Orange |
| `31` | False | False | True | Red |
| `89` | False | False | True | Red |
| `90` | False | False | True | Red |
| `91` | False | False | False | Invalid |
| `1000` | False | False | False | Invalid |

## Important boundary values

- `0`: exact Green value.
- `1`: first invalid value after Green.
- `29`: immediately before Orange.
- `30`: exact Orange value.
- `31`: first Red value.
- `90`: last Red value.
- `91`: first invalid value after Red.

---

# 13. Dry Runs

## Dry Run 1: Red signal

Input:

```text
timer = 60
```

### Step 1: Check Green

```text
timer == 0
60 == 0
false
```

Continue.

### Step 2: Check Orange

```text
timer == 30
60 == 30
false
```

Continue.

### Step 3: Check Red

```text
timer > 30 && timer <= 90

60 > 30 && 60 <= 90

true && true

true
```

Return:

```text
"Red"
```

## Dry Run 2: Invalid signal

Input:

```text
timer = 5
```

| Condition | Evaluation | Result |
|---|---|---|
| `timer == 0` | `5 == 0` | False |
| `timer == 30` | `5 == 30` | False |
| `timer > 30 && timer <= 90` | `5 > 30 && 5 <= 90` | False |
| Default | No rule matched | `"Invalid"` |

Output:

```text
"Invalid"
```

## Dry Run 3: Orange signal

Input:

```text
timer = 30
```

- Green condition: false.
- Orange condition: true.
- Return immediately.

Output:

```text
"Orange"
```

The Red condition is not evaluated because the exact Orange case has already matched.

## Dry Run 4: Upper Red boundary

Input:

```text
timer = 90
```

- Green condition: false.
- Orange condition: false.
- `90 > 30`: true.
- `90 <= 90`: true.

Output:

```text
"Red"
```

## Dry Run 5: Just outside Red boundary

Input:

```text
timer = 91
```

- Green condition: false.
- Orange condition: false.
- `91 > 30`: true.
- `91 <= 90`: false.

Output:

```text
"Invalid"
```

---

# 14. Correctness Proof

We prove that the conditional solution always returns the required signal state.

## Case 1: `timer == 0`

The first condition is true, so the algorithm returns `"Green"`. This matches the problem rule.

## Case 2: `timer == 30`

The first condition is false and the second condition is true. The algorithm returns `"Orange"`. This matches the problem rule.

## Case 3: `30 < timer <= 90`

The first two exact-value conditions are false. The Red condition is true, so the algorithm returns `"Red"`. This matches the problem rule.

## Case 4: None of the valid conditions is satisfied

The algorithm reaches the final return statement and returns `"Invalid"`. This is exactly what the problem requires for all other values.

These cases cover every possible input. Therefore, the algorithm always returns the correct signal state.

---

# 15. Complexity Analysis

Let `timer` be the input integer.

## Time complexity

The algorithm performs at most three comparisons:

1. `timer == 0`
2. `timer == 30`
3. `timer > 30 && timer <= 90`

The number of comparisons is fixed and independent of the input.

\[
\boxed{O(1)}
\]

## Space complexity

The algorithm uses only the input integer, comparison results, and a fixed return string. No additional data structure is created.

\[
\boxed{O(1)}
\]

## Final complexity

| Complexity | Value |
|---|---|
| Time | `O(1)` |
| Auxiliary Space | `O(1)` |

---

# 16. Java Solutions

The required LeetCode method signature is:

```java
public String trafficSignal(int timer)
```

## Java Approach 1: Conditional Checks

```java
class Solution {

    // Approach-1: Conditional Simulation
    // T.C: O(1)
    // S.C: O(1)

    public String trafficSignal(int timer) {

        if (timer == 0) {
            return "Green";
        }

        if (timer == 30) {
            return "Orange";
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
}
```

## Java Approach 2: Switch Statement

```java
class Solution2 {

    // Approach-2: Switch + Range Check
    // T.C: O(1)
    // S.C: O(1)

    public String trafficSignal(int timer) {

        switch (timer) {

            case 0:
                return "Green";

            case 30:
                return "Orange";
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
}
```

## Java Approach 3: HashMap Lookup

```java
import java.util.*;

class Solution3 {

    // Approach-3: Lookup Table
    // T.C: Expected O(1)
    // S.C: O(1), fixed number of map entries

    public String trafficSignal(int timer) {

        Map<Integer, String> states = new HashMap<>();

        states.put(0, "Green");
        states.put(30, "Orange");

        if (states.containsKey(timer)) {
            return states.get(timer);
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
}
```

---

# 17. C++ Solutions

The required LeetCode method signature is:

```cpp
string trafficSignal(int timer)
```

## C++ Approach 1: Conditional Checks

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1: Conditional Simulation
    // T.C: O(1)
    // S.C: O(1)

    string trafficSignal(int timer) {

        if (timer == 0) {
            return "Green";
        }

        if (timer == 30) {
            return "Orange";
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
};
```

## C++ Approach 2: Switch Statement

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution2 {

public:

    // Approach-2: Switch + Range Check
    // T.C: O(1)
    // S.C: O(1)

    string trafficSignal(int timer) {

        switch (timer) {

            case 0:
                return "Green";

            case 30:
                return "Orange";
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
};
```

## C++ Approach 3: Lookup Table

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution3 {

public:

    // Approach-3: Lookup Table
    // T.C: Expected O(1)
    // S.C: O(1), fixed number of map entries

    string trafficSignal(int timer) {

        unordered_map<int, string> states = {
            {0, "Green"},
            {30, "Orange"}
        };

        if (states.count(timer)) {
            return states[timer];
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
};
```

---

# 18. Python Solutions

The required LeetCode method signature is:

```python
def trafficSignal(self, timer: int) -> str:
```

## Python Approach 1: Conditional Checks

```python
class Solution:

    # Approach-1: Conditional Simulation
    # T.C: O(1)
    # S.C: O(1)

    def trafficSignal(self, timer: int) -> str:

        if timer == 0:
            return "Green"

        if timer == 30:
            return "Orange"

        if 30 < timer <= 90:
            return "Red"

        return "Invalid"
```

## Python Approach 2: Match-Case

```python
class Solution2:

    # Approach-2: Match-Case + Range Check
    # T.C: O(1)
    # S.C: O(1)

    def trafficSignal(self, timer: int) -> str:

        match timer:

            case 0:
                return "Green"

            case 30:
                return "Orange"

        if 30 < timer <= 90:
            return "Red"

        return "Invalid"
```

## Python Approach 3: Dictionary Lookup

```python
class Solution3:

    # Approach-3: Dictionary Lookup
    # T.C: Expected O(1)
    # S.C: O(1), fixed number of dictionary entries

    def trafficSignal(self, timer: int) -> str:

        states = {
            0: "Green",
            30: "Orange"
        }

        if timer in states:
            return states[timer]

        if 30 < timer <= 90:
            return "Red"

        return "Invalid"
```

---

# 19. Edge Cases

| Case | Input | Expected output |
|---|---:|---|
| Minimum valid Green value | `0` | `"Green"` |
| Just above Green | `1` | `"Invalid"` |
| Just below Orange | `29` | `"Invalid"` |
| Exact Orange value | `30` | `"Orange"` |
| First Red value | `31` | `"Red"` |
| Middle of Red interval | `60` | `"Red"` |
| Last Red value | `90` | `"Red"` |
| Just above Red | `91` | `"Invalid"` |
| Maximum constraint | `1000` | `"Invalid"` |

These cases verify the exact values, both interval boundaries, and the default behavior.

---

# 20. Common Mistakes

## Mistake 1: Including 30 in the Red range

Incorrect:

```java
if (timer >= 30 && timer <= 90) {
    return "Red";
}
```

This incorrectly returns Red for `timer = 30`.

Correct:

```java
if (timer > 30 && timer <= 90) {
    return "Red";
}
```

## Mistake 2: Excluding 90

Incorrect:

```java
if (timer > 30 && timer < 90) {
    return "Red";
}
```

This incorrectly rejects `timer = 90`.

Correct:

```java
if (timer > 30 && timer <= 90) {
    return "Red";
}
```

## Mistake 3: Returning a default color

Do not assume every value outside Green and Orange is Red. Values greater than 90 and values from 1 through 29 must return `"Invalid"`.

## Mistake 4: Using OR instead of AND

Incorrect:

```java
if (timer > 30 || timer <= 90) {
    return "Red";
}
```

The OR operator makes the condition too broad.

Correct:

```java
if (timer > 30 && timer <= 90) {
    return "Red";
}
```

Both conditions must be true.

## Mistake 5: Returning a different string

The required outputs are case-sensitive:

```text
"Green"
"Orange"
"Red"
"Invalid"
```

Do not return lowercase or abbreviated values.

---

# 21. Testing Checklist

```text
Test 1:
Input:  timer = 0
Output: "Green"

Test 2:
Input:  timer = 30
Output: "Orange"

Test 3:
Input:  timer = 60
Output: "Red"

Test 4:
Input:  timer = 5
Output: "Invalid"

Test 5:
Input:  timer = 31
Output: "Red"

Test 6:
Input:  timer = 90
Output: "Red"

Test 7:
Input:  timer = 91
Output: "Invalid"

Test 8:
Input:  timer = 1000
Output: "Invalid"

Test 9:
Input:  timer = 29
Output: "Invalid"

Test 10:
Input:  timer = 1
Output: "Invalid"
```

---

# 22. Interview Explanation

A concise explanation suitable for an interview:

> The problem requires classifying the remaining timer into one of four possible states. I first check whether the timer is exactly zero and return Green, then whether it is exactly thirty and return Orange. Next, I check whether it lies strictly above thirty and at most ninety, in which case I return Red. If none of these conditions matches, I return Invalid.
>
> Since the algorithm performs a fixed number of comparisons and does not use any additional data structures, its time complexity is O(1) and auxiliary space complexity is O(1).

## Follow-up: Why use AND for the Red condition?

Both boundaries must hold simultaneously. The timer must be greater than 30 and less than or equal to 90.

## Follow-up: Can we use a switch statement?

Yes, for the exact values zero and thirty. The Red interval still needs a separate range check.

## Follow-up: Can we use a map?

Yes. A map can represent the exact-value cases, while the interval can be checked separately.

## Follow-up: What is the most important boundary case?

`timer = 30`, because it must return Orange and must not be included in the Red interval.

---

# 23. Key Takeaways

1. Convert each problem rule into a precise Boolean condition.
2. Pay attention to inclusive and exclusive boundaries.
3. Use `==` for exact-value conditions.
4. Use `&&` when both range boundaries must hold.
5. Use a default return for all unspecified values.
6. Avoid unnecessary data structures for a fixed number of conditions.
7. A fixed number of comparisons gives constant time complexity.

## Final Recommendation

Use **Approach 1: Conditional Simulation**.

It is the cleanest, shortest, and most readable solution.

\[
\boxed{\text{Time: } O(1) \qquad \text{Space: } O(1)}
\]

---

## Repository Structure

Place this problem inside your existing `3800-3899` range folder.

```text
Leetcode_Solutions/
└── 3800-3899/
    └── 3894-Traffic Signal Color/
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```
