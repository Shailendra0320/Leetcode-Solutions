# [3842. Toggle Light Bulbs](https://leetcode.com/problems/toggle-light-bulbs/)

![LeetCode](https://img.shields.io/badge/LeetCode-3842-orange?style=for-the-badge&logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Topic](https://img.shields.io/badge/Topic-Array%20%7C%20Hash%20Table-blue?style=for-the-badge)
![Technique](https://img.shields.io/badge/Technique-XOR%20%7C%20Simulation-purple?style=for-the-badge)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?style=flat&logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?style=flat&logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?style=flat&logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?style=flat&logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Overview](#1-problem-overview)
2. [Problem Statement](#2-problem-statement)
3. [Examples](#3-examples)
4. [Constraints](#4-constraints)
5. [Understanding the Toggle Operation](#5-understanding-the-toggle-operation)
6. [Key Observations](#6-key-observations)
7. [Mathematical Foundation](#7-mathematical-foundation)
8. [Approach 1: Direct Simulation with a Boolean Array](#8-approach-1-direct-simulation-with-a-boolean-array)
9. [Approach 2: Hash Set Toggle](#9-approach-2-hash-set-toggle)
10. [Approach 3: Sorting and Frequency Parity](#10-approach-3-sorting-and-frequency-parity)
11. [Approach Comparison](#11-approach-comparison)
12. [Dry Run: Example 1](#12-dry-run-example-1)
13. [Dry Run: Example 2](#13-dry-run-example-2)
14. [Additional Dry Runs](#14-additional-dry-runs)
15. [Correctness Proof](#15-correctness-proof)
16. [Complexity Analysis](#16-complexity-analysis)
17. [Java Solutions](#17-java-solutions)
18. [C++ Solutions](#18-c-solutions)
19. [Python Solutions](#19-python-solutions)
20. [Edge Cases](#20-edge-cases)
21. [Common Mistakes](#21-common-mistakes)
22. [Testing Checklist](#22-testing-checklist)
23. [Interview Explanation](#23-interview-explanation)
24. [Key Takeaways](#24-key-takeaways)
25. [Related Concepts](#25-related-concepts)

---

# 1. Problem Overview

| Property | Value |
|---|---|
| Problem Number | 3842 |
| Problem Name | Toggle Light Bulbs |
| Difficulty | Easy |
| Primary Topics | Array, Hash Table, Sorting, Simulation |
| Core Technique | Toggle State / Parity |
| Input | Integer array `bulbs` |
| Output | Sorted list of bulb numbers that remain on |
| Bulb Range | 1 through 100 |

The problem describes a collection of 100 light bulbs. Every bulb is initially switched off. Each value in the input array identifies one bulb that must be toggled.

A toggle reverses the current state:

- OFF becomes ON.
- ON becomes OFF.

After all operations have been performed, return the numbers of all bulbs that are ON, in ascending order.

The important part is that a bulb can appear multiple times. Every occurrence changes its state again. Therefore, a bulb that appears an even number of times finishes OFF, while a bulb that appears an odd number of times finishes ON.

---

# 2. Problem Statement

You are given an integer array `bulbs`, where each element is between `1` and `100`.

There are 100 light bulbs numbered from `1` to `100`. Initially, all of them are switched off.

For every element `bulbs[i]`:

1. If the corresponding bulb is currently OFF, switch it ON.
2. If the corresponding bulb is currently ON, switch it OFF.

Return the list of bulb numbers that are ON after processing every element. The returned list must be sorted in ascending order.

If no bulb remains ON, return an empty list.

## What the problem is asking

We are not asked to count how many times each bulb appears. We need to determine the final state after applying all toggles.

For example, if bulb `7` appears:

- Once, it ends ON.
- Twice, it ends OFF.
- Three times, it ends ON.
- Four times, it ends OFF.

Only the parity of the occurrence count matters.

---

# 3. Examples

## Example 1

**Input:**

```text
bulbs = [10, 30, 20, 10]
```

**Output:**

```text
[20, 30]
```

**Explanation:**

| Operation | Bulb | State before | State after |
|---:|---:|---|---|
| 1 | 10 | OFF | ON |
| 2 | 30 | OFF | ON |
| 3 | 20 | OFF | ON |
| 4 | 10 | ON | OFF |

Bulb `10` is toggled twice, so it returns to OFF. Bulbs `20` and `30` are toggled once and remain ON.

The answer is `[20, 30]`.

## Example 2

**Input:**

```text
bulbs = [100, 100]
```

**Output:**

```text
[]
```

**Explanation:**

| Operation | Bulb | State before | State after |
|---:|---:|---|---|
| 1 | 100 | OFF | ON |
| 2 | 100 | ON | OFF |

Bulb `100` is toggled twice. Every bulb is OFF at the end, so the result is an empty list.

## Example 3

**Input:**

```text
bulbs = [1, 2, 3]
```

**Output:**

```text
[1, 2, 3]
```

Each bulb is toggled exactly once. All three bulbs remain ON.

## Example 4

**Input:**

```text
bulbs = [5, 5, 5]
```

**Output:**

```text
[5]
```

Bulb `5` is toggled three times. An odd number of toggles leaves it ON.

---

# 4. Constraints

```text
1 <= bulbs.length <= 100
1 <= bulbs[i] <= 100
```

## Constraint interpretation

- The input array contains at least one operation.
- There are exactly 100 possible bulb identifiers.
- Every bulb identifier is valid.
- The input is small, so a fixed-size state array is easily efficient enough.
- A hash set is also a natural solution because it can store only bulbs that are currently ON.

The bulb identifier range is fixed. This is why an array of length `101` can represent all bulb states directly, leaving index `0` unused.

---

# 5. Understanding the Toggle Operation

A toggle is a state reversal.

We can represent the two possible states using binary values:

| State | Binary value |
|---|---:|
| OFF | 0 |
| ON | 1 |

Toggling is equivalent to flipping the bit.

```text
0 -> 1
1 -> 0
```

This is exactly what the XOR operation with `1` does:

```text
0 XOR 1 = 1
1 XOR 1 = 0
```

Therefore, the state of a bulb can be updated using:

```java
state[bulb] ^= 1;
```

The same operation works in C++ and Python.

## Toggle transition table

| Current state | Toggle value | New state |
|---:|---:|---:|
| 0 | 1 | 1 |
| 1 | 1 | 0 |

## Why repeated toggles cancel

Consider a bulb that is toggled twice:

```text
Initial: OFF
Toggle 1: ON
Toggle 2: OFF
```

In binary:

```text
0 XOR 1 XOR 1 = 0
```

The two XOR operations cancel because:

```text
x XOR 1 XOR 1 = x
```

Thus, every pair of occurrences has no net effect.

---

# 6. Key Observations

## Observation 1: Every bulb starts OFF

The initial state of every bulb is `0`.

There is no need to initialize any bulb as ON.

## Observation 2: Every occurrence flips the state

An occurrence does not simply mark a bulb as visited. It changes the state every time.

This distinction is essential:

- A normal visited array records whether a value has appeared.
- A toggle array records the parity of how many times it has appeared.

## Observation 3: Even frequency means OFF

If a bulb appears an even number of times, its toggles cancel in pairs.

```text
0 toggles -> OFF
2 toggles -> OFF
4 toggles -> OFF
6 toggles -> OFF
```

## Observation 4: Odd frequency means ON

If a bulb appears an odd number of times, one unmatched toggle remains.

```text
1 toggle  -> ON
3 toggles -> ON
5 toggles -> ON
7 toggles -> ON
```

## Observation 5: The result must be sorted

A hash set does not guarantee ascending order.

We must either:

1. Scan a fixed state array from `1` to `100`, or
2. Sort the values remaining in the hash set.

## Observation 6: The answer contains unique bulb numbers

A bulb can appear many times in the input, but it can appear at most once in the answer.

The final output represents bulb states, not input occurrences.

---

# 7. Mathematical Foundation

Let:

- `bulbs` be the input array.
- `freq(x)` be the number of times bulb `x` occurs.
- `state(x)` be the final state of bulb `x`.

Every bulb starts OFF, represented by `0`.

Each occurrence toggles the state by XOR with `1`.

Therefore:

\[
state(x) = 0 \oplus 1 \oplus 1 \oplus \cdots
\]

with one `1` for every occurrence of `x`.

Using the XOR identity:

\[
0 \oplus \underbrace{1 \oplus 1 \oplus \cdots \oplus 1}_{freq(x)\text{ times}}
= freq(x) \bmod 2
\]

Hence:

\[
\boxed{state(x) = freq(x) \bmod 2}
\]

A bulb is ON precisely when:

\[
\boxed{freq(x) \bmod 2 = 1}
\]

The required answer is:

\[
\boxed{Answer = \{x \mid 1 \le x \le 100,\ freq(x)\text{ is odd}\}}
\]

The answer must be listed in ascending order.

## XOR properties used

| Property | Identity |
|---|---|
| Self-cancellation | `a ^ a = 0` |
| XOR with zero | `a ^ 0 = a` |
| Commutativity | `a ^ b = b ^ a` |
| Associativity | `(a ^ b) ^ c = a ^ (b ^ c)` |

Because XOR is associative and commutative, the order of toggles does not affect the final state. Only the number of occurrences of each bulb matters.

---

# 8. Approach 1: Direct Simulation with a Boolean Array

## Idea

There are only 100 bulbs. We can create a Boolean array of size `101`.

The index represents a bulb number:

```text
state[1]   -> bulb 1
state[2]   -> bulb 2
...
state[100] -> bulb 100
```

Initially, every element is `false`, meaning every bulb is OFF.

For each value in `bulbs`, flip its corresponding state:

```java
state[bulb] = !state[bulb];
```

After all toggles, scan from `1` through `100` and add every bulb that is ON.

## Algorithm

1. Create a Boolean array `state` of size `101`.
2. All entries are initially `false`.
3. Traverse the input array.
4. For each bulb number, invert `state[bulb]`.
5. Create an empty result list.
6. Iterate from bulb `1` through bulb `100`.
7. If `state[i]` is true, append `i` to the result.
8. Return the result.

## Pseudocode

```text
function toggleLightBulbs(bulbs):

    state = boolean array of size 101
    result = empty list

    for bulb in bulbs:
        state[bulb] = NOT state[bulb]

    for bulb from 1 to 100:
        if state[bulb] is true:
            result.add(bulb)

    return result
```

## State representation

```text
Index:  0  1  2  3  4  5 ... 100
State:  0  0  0  0  0  0 ...  0
```

Index `0` is unused.

## Why this approach works well

- The bulb range is fixed and small.
- Array access takes constant time.
- The final scan naturally produces sorted output.
- No sorting is required.
- The implementation closely matches the problem statement.

## Complexity

Let `n` be the number of toggle operations and `M = 100` be the number of bulbs.

- Processing all operations: `O(n)`.
- Scanning all possible bulbs: `O(M)`.
- Total time: `O(n + M)`.
- Auxiliary space: `O(M)`.

Since `M` is fixed at 100:

\[
O(n + 100) = O(n)
\]

The state array uses constant space with respect to the input size.

---

# 9. Approach 2: Hash Set Toggle

## Idea

Instead of storing the state of all 100 bulbs, maintain a set containing only the bulbs that are currently ON.

The set itself represents the current state:

- If a bulb is present, it is ON.
- If a bulb is absent, it is OFF.

For each bulb:

- If it is already in the set, remove it.
- Otherwise, insert it.

At the end, sort the set values and return them.

## Algorithm

1. Create an empty hash set `on`.
2. Traverse every bulb in the input.
3. If the bulb exists in `on`, remove it.
4. Otherwise, insert it into `on`.
5. Convert the set to a list.
6. Sort the list in ascending order.
7. Return the sorted list.

## Pseudocode

```text
function toggleLightBulbs(bulbs):

    on = empty hash set

    for bulb in bulbs:

        if bulb exists in on:
            remove bulb from on
        else:
            insert bulb into on

    result = list containing all values in on
    sort result in ascending order

    return result
```

## Set transition

Suppose the input is:

```text
[10, 30, 20, 10]
```

The set changes as follows:

```text
Start:       {}

Toggle 10:   {10}

Toggle 30:   {10, 30}

Toggle 20:   {10, 20, 30}

Toggle 10:   {20, 30}
```

Sorted result:

```text
[20, 30]
```

## Why sorting is necessary

A hash set is designed for efficient membership operations. It does not promise ascending iteration order.

For example, a set containing:

```text
{30, 10, 20}
```

must be returned as:

```text
[10, 20, 30]
```

Therefore, sort the remaining elements before returning.

## Complexity

Let:

- `n` be the number of input operations.
- `k` be the number of bulbs that remain ON.

Expected hash set insertion, lookup, and removal take `O(1)` each.

- Toggle all values: expected `O(n)`.
- Sort the remaining values: `O(k log k)`.
- Auxiliary set space: `O(k)`.

Total expected time:

\[
\boxed{O(n + k\log k)}
\]

Auxiliary space:

\[
\boxed{O(k)}
\]

Since `k` cannot exceed 100 in this problem, the sorting cost is very small.

## When to use this approach

Use the set approach when:

- The possible bulb identifiers are not from a small fixed range.
- You want to store only currently active values.
- Membership and removal operations are central to the problem.
- You can sort the final result before returning it.

---

# 10. Approach 3: Sorting and Frequency Parity

## Idea

A bulb ends ON if and only if it occurs an odd number of times.

We can sort the input array so equal bulb numbers become adjacent. Then count each group.

For every group:

- Odd group size: include the bulb.
- Even group size: skip the bulb.

Because the array is sorted, the result is automatically sorted.

This approach is useful for understanding the frequency-parity interpretation, although it is not the most efficient option for this problem.

## Algorithm

1. Sort the input array.
2. Initialize an empty result list.
3. Traverse the sorted array in groups of equal values.
4. Count the size of each group.
5. If the group size is odd, append its bulb number.
6. Continue until all groups are processed.
7. Return the result.

## Pseudocode

```text
function toggleLightBulbs(bulbs):

    sort bulbs
    result = empty list
    i = 0

    while i < length(bulbs):

        j = i

        while j < length(bulbs) and bulbs[j] == bulbs[i]:
            j = j + 1

        frequency = j - i

        if frequency is odd:
            result.add(bulbs[i])

        i = j

    return result
```

## Example

Input:

```text
[4, 2, 4, 3, 2, 4]
```

After sorting:

```text
[2, 2, 3, 4, 4, 4]
```

Groups:

| Bulb | Frequency | Parity | Final state |
|---:|---:|---|---|
| 2 | 2 | Even | OFF |
| 3 | 1 | Odd | ON |
| 4 | 3 | Odd | ON |

Output:

```text
[3, 4]
```

## Complexity

- Sorting: `O(n log n)`.
- Group traversal: `O(n)`.
- Total time: `O(n log n)`.
- Auxiliary space depends on the sorting implementation and language.

This approach is less attractive than direct simulation or a hash set for the given constraints, but it demonstrates the mathematical role of occurrence parity.

---

# 11. Approach Comparison

| Feature | Boolean Array | Hash Set | Sorting + Frequency |
|---|---|---|---|
| Main idea | Flip indexed state | Insert/remove active bulb | Count equal values |
| Time | `O(n + 100)` | `O(n + k log k)` expected | `O(n log n)` |
| Auxiliary space | `O(100)` | `O(k)` | Sorting-dependent |
| Output sorted | Naturally | Sort required | Naturally |
| Tracks all 100 bulbs | Yes | No | No |
| Best use case | Fixed small range | Sparse or flexible values | Frequency grouping |
| Recommendation | Excellent | Excellent | Educational alternative |

## Recommended approach

The Boolean array is the most direct and predictable solution because the bulb identifiers are guaranteed to be between `1` and `100`.

The hash set is also concise and demonstrates a useful toggle pattern.

---

# 12. Dry Run: Example 1

Input:

```text
bulbs = [10, 30, 20, 10]
```

Initially:

```text
ON bulbs = {}
```

### Operation 1: Toggle bulb 10

Bulb `10` is absent, so it becomes ON.

```text
ON bulbs = {10}
```

### Operation 2: Toggle bulb 30

Bulb `30` is absent, so it becomes ON.

```text
ON bulbs = {10, 30}
```

### Operation 3: Toggle bulb 20

Bulb `20` is absent, so it becomes ON.

```text
ON bulbs = {10, 20, 30}
```

### Operation 4: Toggle bulb 10

Bulb `10` is already ON, so it becomes OFF.

```text
ON bulbs = {20, 30}
```

Final sorted output:

```text
[20, 30]
```

---

# 13. Dry Run: Example 2

Input:

```text
bulbs = [100, 100]
```

Initially:

```text
ON bulbs = {}
```

### First toggle

Bulb `100` is OFF, so turn it ON.

```text
ON bulbs = {100}
```

### Second toggle

Bulb `100` is ON, so turn it OFF.

```text
ON bulbs = {}
```

Final output:

```text
[]
```

---

# 14. Additional Dry Runs

## Case 1: Every bulb appears once

Input:

```text
[1, 2, 3, 4]
```

Every frequency is odd.

Output:

```text
[1, 2, 3, 4]
```

## Case 2: Every bulb appears twice

Input:

```text
[1, 2, 1, 2]
```

Both frequencies are even.

Output:

```text
[]
```

## Case 3: Mixed odd and even frequencies

Input:

```text
[7, 7, 8, 9, 9, 9]
```

| Bulb | Frequency | Final state |
|---:|---:|---|
| 7 | 2 | OFF |
| 8 | 1 | ON |
| 9 | 3 | ON |

Output:

```text
[8, 9]
```

## Case 4: Input is not sorted

Input:

```text
[50, 2, 30, 2, 50, 10]
```

Final states:

- `2` occurs twice: OFF.
- `10` occurs once: ON.
- `30` occurs once: ON.
- `50` occurs twice: OFF.

Output:

```text
[10, 30]
```

## Case 5: One bulb appears an odd number of times

Input:

```text
[42, 42, 42, 42, 42]
```

Bulb `42` is toggled five times.

Output:

```text
[42]
```

---

# 15. Correctness Proof

We prove that the Boolean-array and hash-set approaches return exactly the bulbs that are ON, in ascending order.

## Lemma 1: The Boolean array stores the correct state after every operation

Initially, every bulb is OFF and every state entry is `false`.

When a bulb `x` appears, the algorithm flips `state[x]`.

- If the bulb was OFF, its state becomes ON.
- If the bulb was ON, its state becomes OFF.

This is exactly the operation required by the problem.

Therefore, after every processed input element, the array stores the actual state of every bulb.

## Lemma 2: The hash set contains exactly the bulbs that are ON

Initially, the set is empty, matching the fact that all bulbs are OFF.

For every input bulb:

- If it is absent, it is OFF, so inserting it correctly turns it ON.
- If it is present, it is ON, so removing it correctly turns it OFF.

Thus, after every operation, the set contains exactly the bulbs currently ON.

## Theorem: The returned list is correct

By Lemma 1, the Boolean array correctly represents all final bulb states. Scanning indices from `1` to `100` adds every ON bulb exactly once and in ascending order.

Alternatively, by Lemma 2, the hash set contains exactly the final ON bulbs. Sorting its elements produces the required ascending list.

Therefore, both approaches return exactly the bulb numbers that remain ON, sorted in ascending order.

---

# 16. Complexity Analysis

Let:

- `n` = number of elements in `bulbs`.
- `M` = maximum possible bulb number (`100`).
- `k` = number of bulbs that remain ON.

## Boolean array simulation

| Operation | Complexity |
|---|---|
| Initialize state | `O(M)` |
| Process input | `O(n)` |
| Collect answer | `O(M)` |
| Total | `O(n + M)` |
| Auxiliary space | `O(M)` |

Since `M = 100` is constant:

\[
O(n + M) = O(n)
\]

## Hash set

| Operation | Complexity |
|---|---|
| Process all toggles | Expected `O(n)` |
| Sort remaining bulbs | `O(k log k)` |
| Total | Expected `O(n + k log k)` |
| Auxiliary space | `O(k)` |

## Sorting and frequency counting

| Operation | Complexity |
|---|---|
| Sort input | `O(n log n)` |
| Count groups | `O(n)` |
| Total | `O(n log n)` |
| Auxiliary space | Sorting-dependent |

---

# 17. Java Solutions

The required LeetCode method signature is:

```java
public List<Integer> toggleLightBulbs(List<Integer> bulbs)
```

The following implementations are provided as separate classes. Submit only one class named `Solution` on LeetCode.

## Java Approach 1: Boolean Array Simulation

```java
import java.util.*;

class Solution {

    // Approach-1: Direct Simulation with Boolean Array
    // T.C: O(n + 100) = O(n)
    // S.C: O(100) = O(1)

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] on = new boolean[101];

        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}
```

## Java Approach 2: Hash Set Toggle

```java
import java.util.*;

class Solution2 {

    // Approach-2: Hash Set Toggle
    // T.C: Expected O(n + k log k)
    // S.C: O(k)

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Set<Integer> on = new HashSet<>();

        for (int bulb : bulbs) {

            if (on.contains(bulb)) {
                on.remove(bulb);
            } else {
                on.add(bulb);
            }
        }

        List<Integer> ans = new ArrayList<>(on);

        Collections.sort(ans);

        return ans;
    }
}
```

## Java Approach 3: Sorting and Frequency Parity

```java
import java.util.*;

class Solution3 {

    // Approach-3: Sorting + Frequency Counting
    // T.C: O(n log n)
    // S.C: O(n) for the copied list, excluding output

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> arr = new ArrayList<>(bulbs);

        Collections.sort(arr);

        List<Integer> ans = new ArrayList<>();

        int n = arr.size();
        int i = 0;

        while (i < n) {

            int j = i;

            while (j < n && arr.get(j).equals(arr.get(i))) {
                j++;
            }

            int frequency = j - i;

            if (frequency % 2 == 1) {
                ans.add(arr.get(i));
            }

            i = j;
        }

        return ans;
    }
}
```

---

# 18. C++ Solutions

The required LeetCode method signature is:

```cpp
vector<int> toggleLightBulbs(vector<int>& bulbs)
```

## C++ Approach 1: Boolean Array Simulation

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1: Direct Simulation with Boolean Array
    // T.C: O(n + 100) = O(n)
    // S.C: O(100) = O(1)

    vector<int> toggleLightBulbs(vector<int>& bulbs) {

        vector<bool> on(101, false);

        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        vector<int> ans;

        for (int i = 1; i <= 100; i++) {

            if (on[i]) {
                ans.push_back(i);
            }
        }

        return ans;
    }
};
```

## C++ Approach 2: Hash Set Toggle

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution2 {

public:

    // Approach-2: Hash Set Toggle
    // T.C: Expected O(n + k log k)
    // S.C: O(k)

    vector<int> toggleLightBulbs(vector<int>& bulbs) {

        unordered_set<int> on;

        for (int bulb : bulbs) {

            if (on.count(bulb)) {
                on.erase(bulb);
            } else {
                on.insert(bulb);
            }
        }

        vector<int> ans(on.begin(), on.end());

        sort(ans.begin(), ans.end());

        return ans;
    }
};
```

## C++ Approach 3: Sorting and Frequency Parity

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution3 {

public:

    // Approach-3: Sorting + Frequency Counting
    // T.C: O(n log n)
    // S.C: O(1) auxiliary for in-place sorting, excluding output
    // Sorting implementation may use additional stack space.

    vector<int> toggleLightBulbs(vector<int>& bulbs) {

        vector<int> arr = bulbs;

        sort(arr.begin(), arr.end());

        vector<int> ans;

        int n = arr.size();
        int i = 0;

        while (i < n) {

            int j = i;

            while (j < n && arr[j] == arr[i]) {
                j++;
            }

            int frequency = j - i;

            if (frequency % 2 == 1) {
                ans.push_back(arr[i]);
            }

            i = j;
        }

        return ans;
    }
};
```

---

# 19. Python Solutions

The required LeetCode method signature is:

```python
def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:
```

## Python Approach 1: Boolean Array Simulation

```python
from typing import List


class Solution:

    # Approach-1: Direct Simulation with Boolean Array
    # T.C: O(n + 100) = O(n)
    # S.C: O(100) = O(1)

    def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:

        on = [False] * 101

        for bulb in bulbs:
            on[bulb] = not on[bulb]

        ans = []

        for i in range(1, 101):

            if on[i]:
                ans.append(i)

        return ans
```

## Python Approach 2: Hash Set Toggle

```python
from typing import List


class Solution2:

    # Approach-2: Hash Set Toggle
    # T.C: Expected O(n + k log k)
    # S.C: O(k)

    def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:

        on = set()

        for bulb in bulbs:

            if bulb in on:
                on.remove(bulb)
            else:
                on.add(bulb)

        return sorted(on)
```

## Python Approach 3: Sorting and Frequency Parity

```python
from typing import List


class Solution3:

    # Approach-3: Sorting + Frequency Counting
    # T.C: O(n log n)
    # S.C: O(n) for the sorted copy, excluding output

    def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:

        arr = sorted(bulbs)

        ans = []
        n = len(arr)
        i = 0

        while i < n:

            j = i

            while j < n and arr[j] == arr[i]:
                j += 1

            frequency = j - i

            if frequency % 2 == 1:
                ans.append(arr[i])

            i = j

        return ans
```

---

# 20. Edge Cases

| Input | Expected output | Reason |
|---|---|---|
| `[1]` | `[1]` | One toggle |
| `[100]` | `[100]` | Maximum bulb identifier |
| `[1, 1]` | `[]` | Two toggles cancel |
| `[100, 100]` | `[]` | Maximum bulb toggled twice |
| `[5, 5, 5]` | `[5]` | Odd number of toggles |
| `[5, 5, 5, 5]` | `[]` | Even number of toggles |
| `[1, 2, 3]` | `[1, 2, 3]` | Every bulb remains ON |
| `[3, 1, 2]` | `[1, 2, 3]` | Output must be sorted |
| `[1, 2, 1, 2]` | `[]` | Every frequency is even |
| `[7, 8, 7, 9]` | `[8, 9]` | Mixed even and odd frequencies |

## Important edge-case lessons

1. Do not return duplicate bulb numbers.
2. Do not assume input is sorted.
3. Do not confuse occurrence with final state.
4. Remember that two toggles cancel.
5. Ensure the final output is in ascending order.
6. An empty final set must produce an empty list.

---

# 21. Common Mistakes

## Mistake 1: Adding every input value to the answer

Incorrect idea:

```text
For every bulb:
    answer.add(bulb)
```

This does not toggle the state. It only records that a bulb appeared.

Correct behavior requires removing a bulb when it appears for the second time.

## Mistake 2: Counting only distinct bulbs

A bulb that appears twice must finish OFF, not ON.

The number of distinct input values is not the answer.

## Mistake 3: Returning a hash set without sorting

A set does not guarantee the required ascending order.

Incorrect:

```python
return list(on)
```

Correct:

```python
return sorted(on)
```

## Mistake 4: Using the wrong array size

Since valid bulb identifiers range from `1` to `100`, an array of length `101` is needed when using bulb numbers directly as indices.

## Mistake 5: Forgetting that all bulbs start OFF

Every state must initially be false or zero.

## Mistake 6: Using a normal visited flag

A normal visited flag never changes back to false. A toggle state must flip on every occurrence.

---

# 22. Testing Checklist

Use these test cases to verify an implementation.

```text
Test 1:
Input:  [10, 30, 20, 10]
Output: [20, 30]

Test 2:
Input:  [100, 100]
Output: []

Test 3:
Input:  [1]
Output: [1]

Test 4:
Input:  [1, 1]
Output: []

Test 5:
Input:  [5, 5, 5]
Output: [5]

Test 6:
Input:  [5, 5, 5, 5]
Output: []

Test 7:
Input:  [3, 1, 2]
Output: [1, 2, 3]

Test 8:
Input:  [7, 8, 7, 9]
Output: [8, 9]

Test 9:
Input:  [1, 2, 1, 2, 3]
Output: [3]

Test 10:
Input:  [100]
Output: [100]
```

## What the tests cover

- Provided examples.
- Minimum and maximum bulb values.
- Odd and even occurrence counts.
- Empty result.
- Multiple active bulbs.
- Unsorted input.
- Correct output ordering.

---

# 23. Interview Explanation

A concise interview explanation:

> All 100 bulbs initially start OFF. Every occurrence in the input toggles the corresponding bulb, so a bulb remains ON exactly when it appears an odd number of times.
>
> Since the bulb identifiers are restricted to the range 1 through 100, I can use a Boolean array of size 101. I flip the state for every input value and then scan the array from 1 to 100 to collect the bulbs that remain ON. This scan also guarantees ascending order.
>
> The algorithm takes O(n + 100) time and O(100) auxiliary space, which simplifies to O(n) time and O(1) space because the bulb range is fixed.

## Follow-up: Can we solve it with a hash set?

Yes. Maintain a set of bulbs currently ON. If a bulb is already present, remove it; otherwise, insert it. Finally, sort the set and return it.

## Follow-up: Why does XOR work?

XOR with `1` flips a bit. Since every input occurrence must flip the bulb state, XOR directly models the toggle operation.

## Follow-up: Does the order of input values matter?

No. Every toggle of a particular bulb is independent of other bulbs. The final state depends only on the parity of that bulb's occurrence count.

---

# 24. Key Takeaways

- A toggle operation reverses a binary state.
- XOR with `1` is a direct way to implement a toggle.
- Two toggles of the same bulb cancel each other.
- Odd frequency means ON.
- Even frequency means OFF.
- A Boolean array is ideal when the value range is small and fixed.
- A hash set can represent the collection of currently active values.
- Hash set output must be sorted when ascending order is required.
- Always distinguish between a value appearing and a value remaining active.

## Final recommendation

For this problem, use **Boolean Array Simulation**.

It is simple, deterministic, linear in the input size, and automatically returns the answer in sorted order.

---

# 25. Related Concepts

| Concept | Connection |
|---|---|
| XOR | Flips the state of a bit |
| Parity | Determines whether occurrence count is odd or even |
| Boolean Array | Stores the state of a fixed range of values |
| Hash Set | Stores only currently active values |
| Simulation | Processes operations in their given order |
| Sorting | Produces ascending output |
| Frequency Counting | Determines final state from occurrence parity |

## Pattern to remember

Whenever a problem says:

- Toggle a value.
- Flip a state.
- Switch ON to OFF and OFF to ON.
- Repeated operations cancel in pairs.

Think about:

```text
XOR
Parity
Boolean State
Hash Set Toggle
```

These patterns are useful in many array, bit-manipulation, and simulation problems.

---

## Repository Structure

For this problem, use the existing `3800-3899` range folder:

```text
Leetcode_Solutions/
└── 3800-3899/
    └── 3842-Toggle Light Bulbs/
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```

