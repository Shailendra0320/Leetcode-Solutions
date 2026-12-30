# [2053. Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)
![Topics](https://img.shields.io/badge/Topics-Array%20%7C%20Hash%20Table%20%7C%20String-blue)
![Language](https://img.shields.io/badge/Languages-Java%20%7C%20C%2B%2B%20%7C%20Python-orange)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

- [Problem Statement](#problem-statement)
- [What Does Distinct Mean?](#what-does-distinct-mean)
- [Examples](#examples)
- [Constraints](#constraints)
- [Pattern Recognition](#pattern-recognition)
- [Important Observations](#important-observations)
- [Approach 1: Frequency Hash Map](#approach-1-frequency-hash-map--two-pass)
  - [Intuition](#intuition)
  - [Algorithm](#algorithm)
  - [Dry Run](#dry-run---approach-1)
  - [Correctness](#correctness---approach-1)
  - [Complexity](#complexity---approach-1)
- [Approach 2: Two Hash Sets](#approach-2-two-hash-sets--single-pass-classification)
  - [Intuition](#intuition-1)
  - [Algorithm](#algorithm-1)
  - [Dry Run](#dry-run---approach-2)
  - [Correctness](#correctness---approach-2)
  - [Complexity](#complexity---approach-2)
- [Approach Comparison](#approach-comparison)
- [Complete Java Code](#complete-java-code)
- [Complete C++ Code](#complete-c-code)
- [Complete Python Code](#complete-python-code)
- [Edge Cases](#edge-cases)
- [Common Mistakes](#common-mistakes)
- [Interview Explanation](#interview-explanation)
- [Key Takeaways](#key-takeaways)

---

## Problem Statement

You are given an array of strings `arr` and an integer `k`.

A string is called **distinct** if it appears exactly once in the entire array.

Return the **k-th distinct string** in the order in which distinct strings appear in the original array.

If the array contains fewer than `k` distinct strings, return an empty string:

```text
""
```

### Important Detail

The order of the original array must be preserved. We are not looking for the lexicographically smallest string, nor are we sorting the strings. We need the `k-th` string whose total frequency is exactly one, counted from left to right.

**Problem link:** [LeetCode 2053 — Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/)

---

## What Does Distinct Mean?

In this problem, **distinct does not mean merely different from the previous element**.

A string is distinct only when its total frequency in the complete array is exactly `1`.

For example:

```text
arr = ["apple", "banana", "apple", "orange"]
```

Frequencies:

| String | Frequency | Distinct? |
|---|---:|---|
| `"apple"` | 2 | No |
| `"banana"` | 1 | Yes |
| `"orange"` | 1 | Yes |

The distinct strings, preserving their original order, are:

```text
["banana", "orange"]
```

Therefore:
- `k = 1` → `"banana"`
- `k = 2` → `"orange"`
- `k = 3` → `""`

---

## Examples

### Example 1

```text
Input: arr = ["d", "b", "c", "b", "c", "a"]
       k = 2

Output: "a"
```

**Explanation:**

| Index | String | Total frequency | Is distinct? | Distinct position |
|---:|---|---:|---|---:|
| 0 | `"d"` | 1 | Yes | 1 |
| 1 | `"b"` | 2 | No | — |
| 2 | `"c"` | 2 | No | — |
| 3 | `"b"` | 2 | No | — |
| 4 | `"c"` | 2 | No | — |
| 5 | `"a"` | 1 | Yes | 2 |

The first distinct string is `"d"` and the second is `"a"`.

Since `k = 2`, return `"a"`.

### Example 2

```text
Input: arr = ["aaa", "aa", "a"]
       k = 1

Output: "aaa"
```

**Explanation:**

All three strings appear exactly once. The first distinct string is `"aaa"`.

### Example 3

```text
Input: arr = ["a", "b", "a"]
       k = 3

Output: ""
```

**Explanation:**

- `"a"` appears twice, so it is not distinct.
- `"b"` appears once, so it is the only distinct string.
- There is no third distinct string.

Therefore, return an empty string.

---

## Constraints

```text
1 <= k <= arr.length <= 1000
1 <= arr[i].length <= 5
arr[i] consists of lowercase English letters.
```

### What Do the Constraints Tell Us?

1. The array can contain at most `1000` strings.
2. A hash map or hash set is easily efficient enough.
3. Each string is short, but we should still account for string hashing and comparison costs in a more detailed complexity discussion.
4. The required order is the input order, so the final selection must scan `arr` from left to right.

---

## Pattern Recognition

This problem combines three simple concepts:

| Concept | Why it is useful |
|---|---|
| Frequency counting | Determines whether a string occurs exactly once |
| Hash map / hash set | Provides efficient average-time membership and frequency operations |
| Array traversal | Preserves the original order while selecting the k-th valid string |

### How to Identify the Pattern

Whenever a problem asks for an element that occurs exactly once, first think about **frequency counting**.

Whenever the problem also asks for the result in original array order, do not rely on the iteration order of an ordinary hash map. Instead:

1. Count or classify all elements.
2. Traverse the original array again.
3. Select only elements whose total frequency is one.

This two-stage reasoning is the key to the cleanest solution.

---

## Important Observations

### Observation 1: A Distinct String Has Frequency Exactly One

For any string `s`:

```text
frequency[s] == 1  → distinct
frequency[s] > 1   → not distinct
```

A string with frequency zero cannot occur in the input array.

### Observation 2: We Must Know the Final Frequency

We cannot always decide that a string is distinct when we first encounter it.

For example:

```text
arr = ["x", "y", "x"]
```

When we first see `"x"`, it looks unique. But the later occurrence makes its final frequency equal to two.

Therefore, either:
- count all frequencies before selecting, or
- maintain a classification structure that can revise a string's status when a duplicate appears.

### Observation 3: Preserve the Original Order

The answer must be selected by scanning `arr` from left to right.

Do not sort the array.

### Observation 4: Return Immediately When the Counter Reaches Zero

Every time we encounter a distinct string, decrease `k`.

When `k == 0`, the current string is exactly the required answer.

If the traversal finishes first, return `""`.

---

# Approach 1: Frequency Hash Map + Two Pass

<details>
<summary><strong>Core idea</strong></summary>

Count every string first. Then traverse the original array and count only strings whose final frequency is exactly one. Return the string that makes the distinct counter reach zero.

</details>

## Intuition

The main challenge is determining whether each string occurs exactly once in the **entire** array.

A frequency hash map solves this directly:

```text
String → Number of occurrences
```

For example:

```text
arr = ["d", "b", "c", "b", "c", "a"]
```

The frequency map becomes:

```text
"d" → 1
"b" → 2
"c" → 2
"a" → 1
```

Now we know exactly which strings are distinct.

However, a hash map is not the structure we should use to determine the answer order. We must scan the original array again:

```text
"d", "b", "c", "b", "c", "a"
```

Only `"d"` and `"a"` have frequency one.

For `k = 2`:
- `"d"` is the first distinct string. Decrease `k` to `1`.
- `"a"` is the second distinct string. Decrease `k` to `0`.
- Return `"a"`.

## Algorithm

**Step 1: Create a frequency map**

Create a hash map where:
- Key = string.
- Value = number of occurrences.

**Step 2: Count every string**

Traverse the complete array:

```text
frequency[s] = frequency[s] + 1
```

If the string is not already present, its initial frequency is zero.

**Step 3: Traverse the original array again**

For every string `s`:
- Check whether `frequency[s] == 1`.
- If false, skip it.
- If true, it is one of the distinct strings.

**Step 4: Find the k-th distinct string**

Decrease `k` whenever a distinct string is found.

```text
k = k - 1
```

When `k == 0`, return the current string.

**Step 5: Handle insufficient distinct strings**

If the loop finishes without finding the required string, return:

```text
""
```

## Dry Run - Approach 1

Input:

```text
arr = ["d", "b", "c", "b", "c", "a"]
k = 2
```

### Pass 1: Build the Frequency Map

| Iteration | Current string | Updated frequency |
|---:|---|---|
| 1 | `"d"` | `d = 1` |
| 2 | `"b"` | `b = 1` |
| 3 | `"c"` | `c = 1` |
| 4 | `"b"` | `b = 2` |
| 5 | `"c"` | `c = 2` |
| 6 | `"a"` | `a = 1` |

Final frequency map:

```text
{
    "d": 1,
    "b": 2,
    "c": 2,
    "a": 1
}
```

### Pass 2: Find the k-th Distinct String

Initial:

```text
k = 2
```

| Current string | Frequency | Action | Remaining k |
|---|---:|---|---:|
| `"d"` | 1 | Distinct; select as candidate | 1 |
| `"b"` | 2 | Skip | 1 |
| `"c"` | 2 | Skip | 1 |
| `"b"` | 2 | Skip | 1 |
| `"c"` | 2 | Skip | 1 |
| `"a"` | 1 | Distinct; required position reached | 0 |

Return:

```text
"a"
```

## Correctness - Approach 1

We can prove the algorithm is correct in two parts.

**Part 1: The frequency map identifies every distinct string correctly.**

The first traversal processes every element of `arr` and increments its corresponding frequency. Therefore, after the traversal, the stored frequency of every string equals its total number of occurrences in the input.

A string is distinct exactly when its total frequency equals one. Thus, the condition `frequency[s] == 1` identifies precisely the distinct strings.

**Part 2: The second traversal selects the k-th distinct string in the required order.**

The second traversal visits elements in their original array order. It decreases `k` only when it encounters a string with frequency one.

Consequently, the first decrement corresponds to the first distinct string, the second decrement corresponds to the second distinct string, and so on.

When `k` becomes zero, the current string is exactly the k-th distinct string. If `k` never becomes zero, fewer than `k` distinct strings exist, so returning `""` is correct.

Therefore, the algorithm always returns the required answer.

## Complexity - Approach 1

Let:
- `n` = number of strings in `arr`.
- `L` = maximum length of a string.

| Operation | Complexity |
|---|---|
| Build frequency map | `O(n)` average hash operations |
| Second traversal | `O(n)` average hash operations |
| Total | `O(n)` average hash operations |
| Auxiliary space | `O(n)` |

**Time Complexity:**

```text
O(n) average time
```

There are two traversals of the array. Hash map insertion and lookup take expected constant time per operation, treating string hashing/comparison cost as bounded by the small maximum string length.

More explicitly, including string processing:

```text
O(n * L) expected time
```

**Space Complexity:**

```text
O(n)
```

In the worst case, all strings are different, so the frequency map stores `n` entries.

---

# Approach 2: Two Hash Sets + Single-Pass Classification

<details>
<summary><strong>Core idea</strong></summary>

Instead of storing the exact frequency of every string, maintain two sets:

- `once`: strings seen exactly once so far.
- `duplicate`: strings seen at least twice.

When a string appears for the second time, remove it from `once` and add it to `duplicate`. Then scan the original array to find the k-th string that remains in `once`.

</details>

## Intuition

Approach 1 stores the complete frequency of every string.

But for this problem, do we really need the exact frequency?

No. We only need to know whether a string:
1. Has appeared once.
2. Has appeared more than once.

We can represent these states using two hash sets.

### Set 1: `once`

Contains strings that have appeared exactly once so far.

### Set 2: `duplicate`

Contains strings that have appeared at least twice.

When processing a string `s`:

- If `s` is already in `duplicate`, do nothing.
- Otherwise, if `s` is in `once`, it has appeared for the second time:
  - Remove it from `once`.
  - Insert it into `duplicate`.
- Otherwise, this is its first occurrence:
  - Insert it into `once`.

At the end:
- `once` contains exactly the strings whose total frequency is one.
- `duplicate` contains strings that appeared at least twice.

We then scan the original array and use membership in `once` to find the k-th distinct string.

## Algorithm

**Step 1: Initialize two sets**

```text
once = {}
duplicate = {}
```

**Step 2: Process every string**

For each string `s`:

```text
If s is in duplicate:
    Continue

Else if s is in once:
    Remove s from once
    Add s to duplicate

Else:
    Add s to once
```

**Step 3: Scan the original array**

Traverse `arr` from left to right.

If the current string belongs to `once`, it is distinct.

**Step 4: Decrease k**

For every qualifying string:

```text
k = k - 1
```

If `k == 0`, return the current string.

**Step 5: Return the default result**

If no such string is found, return `""`.

## Dry Run - Approach 2

Input:

```text
arr = ["d", "b", "c", "b", "c", "a"]
k = 2
```

Initially:

```text
once = {}
duplicate = {}
```

### Pass 1: Classify Strings

| Current string | Operation | once | duplicate |
|---|---|---|---|
| `"d"` | First occurrence | `{d}` | `{}` |
| `"b"` | First occurrence | `{d, b}` | `{}` |
| `"c"` | First occurrence | `{d, b, c}` | `{}` |
| `"b"` | Second occurrence | `{d, c}` | `{b}` |
| `"c"` | Second occurrence | `{d}` | `{b, c}` |
| `"a"` | First occurrence | `{d, a}` | `{b, c}` |

Final sets:

```text
once = {"d", "a"}
duplicate = {"b", "c"}
```

### Pass 2: Find the k-th Distinct String

Original array:

```text
["d", "b", "c", "b", "c", "a"]
```

Initial `k = 2`.

| Current string | Is in once? | Action | Remaining k |
|---|---|---|---:|
| `"d"` | Yes | First distinct string | 1 |
| `"b"` | No | Skip | 1 |
| `"c"` | No | Skip | 1 |
| `"b"` | No | Skip | 1 |
| `"c"` | No | Skip | 1 |
| `"a"` | Yes | Second distinct string | 0 |

Return:

```text
"a"
```

## Correctness - Approach 2

**Part 1: The two sets correctly classify strings.**

Initially, both sets are empty.

When a string appears for the first time, it is inserted into `once`.

When it appears for the second time, it is removed from `once` and inserted into `duplicate`.

Any later occurrence is ignored because the string is already in `duplicate`.

Therefore:
- `once` contains exactly the strings that have appeared once.
- `duplicate` contains exactly the strings that have appeared at least twice.

**Part 2: The final scan returns the correct string.**

The final scan traverses the original array from left to right. It counts only strings present in `once`, which are precisely the strings occurring exactly once.

Thus, decrementing `k` for each such string returns the k-th distinct string in original order. If no such string is found, returning `""` is correct.

Therefore, this approach is also correct.

## Complexity - Approach 2

Let `n` be the number of strings.

**Time Complexity:**

```text
O(n) average time
```

The classification pass performs a constant number of expected hash-set operations for each string. The final pass performs one membership check per array element.

Including string hashing and comparison:

```text
O(n * L) expected time
```

**Space Complexity:**

```text
O(n)
```

In the worst case, all strings are distinct and stored in `once`. If all strings are repeated, they are stored in `duplicate`.

---

# Approach Comparison

| Feature | Approach 1: Frequency Map | Approach 2: Two Sets |
|---|---|---|
| Main data structure | Hash map | Two hash sets |
| First pass | Count frequencies | Classify occurrences |
| Second pass | Find frequency `1` | Check membership in `once` |
| Exact frequencies stored? | Yes | No |
| Average time | `O(n)` hash operations | `O(n)` hash operations |
| Auxiliary space | `O(n)` | `O(n)` |
| Ease of understanding | Very easy | Slightly more involved |
| Best use | General frequency problems | Problems needing only unique/duplicate classification |

## Which Approach Is Better?

**Recommended: Approach 1 — Frequency Hash Map.**

Why?

1. It is straightforward and easy to explain.
2. It directly represents the definition of a distinct string: frequency exactly one.
3. It is easy to implement in Java, C++, and Python.
4. It is a reusable pattern for many frequency-counting problems.

Approach 2 is also optimal in asymptotic complexity. It is useful when the exact count is unnecessary and only the unique-versus-duplicate classification matters.

---

# Complete Java Code

File: `Solution.java`

```java
import java.util.*;

class Solution {

    // Approach-1 (Frequency Hash Map + Two Pass)
    // T.C : O(n) average hash operations
    // S.C : O(n)

    public String kthDistinct(String[] arr, int k) {

        // Step 1: Store the frequency of every string
        HashMap<String, Integer> frequency = new HashMap<>();

        for (String str : arr) {

            frequency.put(
                str,
                frequency.getOrDefault(str, 0) + 1
            );
        }

        // Step 2: Traverse in original order
        for (String str : arr) {

            // A distinct string appears exactly once
            if (frequency.get(str) == 1) {

                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        // Fewer than k distinct strings
        return "";
    }
}


// Approach-2 (Two Hash Sets + Single-Pass Classification)
// T.C : O(n) average hash operations
// S.C : O(n)

class Solution2 {

    public String kthDistinct(String[] arr, int k) {

        HashSet<String> once = new HashSet<>();
        HashSet<String> duplicate = new HashSet<>();

        // Step 1: Classify every string
        for (String str : arr) {

            // Already known to be repeated
            if (duplicate.contains(str)) {
                continue;
            }

            // Second occurrence
            if (once.contains(str)) {

                once.remove(str);
                duplicate.add(str);

            } else {

                // First occurrence
                once.add(str);
            }
        }

        // Step 2: Preserve original array order
        for (String str : arr) {

            if (once.contains(str)) {

                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
}
```

---

# Complete C++ Code

File: `Solution.cpp`

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Frequency Hash Map + Two Pass)
    // T.C : O(n) average hash operations
    // S.C : O(n)

    string kthDistinct(vector<string>& arr, int k) {

        // Step 1: Store the frequency of every string
        unordered_map<string, int> frequency;

        for (string& str : arr) {
            frequency[str]++;
        }

        // Step 2: Traverse in original order
        for (string& str : arr) {

            // A distinct string appears exactly once
            if (frequency[str] == 1) {

                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        // Fewer than k distinct strings
        return "";
    }
};


// Approach-2 (Two Hash Sets + Single-Pass Classification)
// T.C : O(n) average hash operations
// S.C : O(n)

class Solution2 {

public:

    string kthDistinct(vector<string>& arr, int k) {

        unordered_set<string> once;
        unordered_set<string> duplicate;

        // Step 1: Classify every string
        for (string& str : arr) {

            // Already known to be repeated
            if (duplicate.find(str) != duplicate.end()) {
                continue;
            }

            // Second occurrence
            if (once.find(str) != once.end()) {

                once.erase(str);
                duplicate.insert(str);

            } else {

                // First occurrence
                once.insert(str);
            }
        }

        // Step 2: Preserve original array order
        for (string& str : arr) {

            if (once.find(str) != once.end()) {

                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
};
```

---

# Complete Python Code

File: `Solution.py`

```python
class Solution:

    # Approach-1 (Frequency Hash Map + Two Pass)
    # T.C : O(n) average hash operations
    # S.C : O(n)

    def kthDistinct(self, arr: list[str], k: int) -> str:

        # Step 1: Store the frequency of every string
        frequency = {}

        for string in arr:
            frequency[string] = frequency.get(string, 0) + 1

        # Step 2: Traverse in original order
        for string in arr:

            # A distinct string appears exactly once
            if frequency[string] == 1:

                k -= 1

                if k == 0:
                    return string

        # Fewer than k distinct strings
        return ""


# Approach-2 (Two Hash Sets + Single-Pass Classification)
# T.C : O(n) average hash operations
# S.C : O(n)

class Solution2:

    def kthDistinct(self, arr: list[str], k: int) -> str:

        once = set()
        duplicate = set()

        # Step 1: Classify every string
        for string in arr:

            # Already known to be repeated
            if string in duplicate:
                continue

            # Second occurrence
            if string in once:

                once.remove(string)
                duplicate.add(string)

            else:

                # First occurrence
                once.add(string)

        # Step 2: Preserve original array order
        for string in arr:

            if string in once:

                k -= 1

                if k == 0:
                    return string

        return ""
```

---

# Edge Cases

A robust solution should handle the following cases.

### 1. Every String Is Distinct

```text
arr = ["aaa", "aa", "a"]
k = 1

Output = "aaa"
```

Every string has frequency one.

### 2. No String Is Distinct

```text
arr = ["a", "a", "b", "b"]
k = 1

Output = ""
```

Every string appears twice.

### 3. Fewer Than k Distinct Strings

```text
arr = ["a", "b", "a"]
k = 2

Output = ""
```

Only `"b"` is distinct.

### 4. The Last Element Is the Answer

```text
arr = ["x", "y", "x", "z"]
k = 2

Output = "z"
```

The distinct strings are `"y"` and `"z"`.

### 5. k Is One

```text
arr = ["cat", "dog", "cat", "bird"]
k = 1

Output = "dog"
```

Return the first distinct string.

### 6. A String Appears More Than Twice

```text
arr = ["a", "b", "a", "a", "c"]
k = 1

Output = "b"
```

A string is not distinct if it appears two or more times, regardless of the exact count.

### 7. Similar but Different Strings

```text
arr = ["a", "aa", "aaa"]
k = 2

Output = "aa"
```

Strings are compared as complete strings. `"a"`, `"aa"`, and `"aaa"` are different values.

---

# Common Mistakes

### Mistake 1: Treating Every New String as Distinct

Incorrect:

```text
If string has not appeared immediately before:
    count it as distinct
```

A later occurrence can make that string non-distinct. We must consider its total frequency.

### Mistake 2: Returning the k-th Different Value

Different values are not necessarily distinct strings in this problem.

For example:

```text
["a", "b", "a"]
```

There are two different values, but only one distinct string: `"b"`.

### Mistake 3: Sorting the Array

Sorting changes the original order.

The question explicitly requires the order in which strings appear in the input array.

### Mistake 4: Iterating Over the Hash Map to Select the Answer

A normal hash map does not guarantee the required input order.

Use the hash map only to determine frequencies. Always scan the original array for selection.

### Mistake 5: Forgetting to Decrease k

Decrease `k` only when a string is confirmed to be distinct.

### Mistake 6: Forgetting the Empty String Case

If fewer than `k` distinct strings exist, the answer must be:

```text
""
```

---

# Interview Explanation

If asked to explain this problem in an interview, you can say:

> First, I need to identify which strings occur exactly once in the complete array. I can do this efficiently using a hash map that stores the frequency of every string.
>
> After building the frequency map, I traverse the original array from left to right. Whenever I find a string whose frequency is exactly one, I decrease `k`.
>
> When `k` becomes zero, I return the current string because it is the k-th distinct string in the original order.
>
> If I finish traversing the array without reaching zero, I return an empty string.
>
> This solution takes O(n) average time and O(n) extra space, where n is the number of strings.

---

# Key Takeaways

1. **Frequency counting** is the natural technique when a problem asks for elements occurring exactly once.
2. A string is distinct only if its total frequency equals `1`.
3. A hash map efficiently stores string frequencies.
4. A second traversal preserves the original order.
5. A counter `k` helps locate the required distinct element without creating another array.
6. Two hash sets can replace a frequency map when only unique-versus-duplicate classification is required.
7. If the k-th distinct string does not exist, return `""`.

## Final Complexity Summary

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Frequency Hash Map + Two Pass | `O(n)` average hash operations | `O(n)` |
| Two Hash Sets + Classification | `O(n)` average hash operations | `O(n)` |

**Final recommendation:** Frequency Hash Map + Two Pass is the cleanest and most interview-friendly solution for LeetCode 2053.

---

**Related concepts to practice:**
- Hash Map / Frequency Counting
- Hash Set
- Array Traversal
- String Processing
- First Unique Element
- Counting Occurrences
