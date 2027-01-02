# [1796. Second Largest Digit in a String](https://leetcode.com/problems/second-largest-digit-in-a-string/)

![LeetCode](https://img.shields.io/badge/LeetCode-1796-orange?style=for-the-badge&logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Pattern](https://img.shields.io/badge/Pattern-String%20%7C%20Traversal-blue?style=for-the-badge)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?style=flat&logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?style=flat&logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?style=flat&logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?style=flat&logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## 📌 Problem Overview

| Field | Details |
|---|---|
| Problem Number | 1796 |
| Problem Name | Second Largest Digit in a String |
| Platform | LeetCode |
| Difficulty | Easy |
| Primary Topics | String, Hash Set, Sorting |
| Main Pattern | Single-Pass Traversal and Distinct Maximum Tracking |
| Time Complexity (Optimal) | `O(n)` |
| Auxiliary Space (Optimal) | `O(1)` |

---

## 📖 Problem Statement

Given an alphanumeric string `s`, return the **second largest numerical digit** that appears in `s`, or `-1` if it does not exist.

A numerical digit is a character from `'0'` to `'9'`.

The second largest digit must be **distinct** from the largest digit. Repeated occurrences of the same digit count only once.

### Examples

**Example 1**

```text
Input: s = "dfa12321afd"
Output: 2
Explanation:
The distinct digits are 1, 2, and 3.
The largest digit is 3.
The second largest distinct digit is 2.
```

**Example 2**

```text
Input: s = "abc1111"
Output: -1
Explanation:
The only distinct digit is 1.
There is no second largest distinct digit.
```

**Example 3**

```text
Input: s = "ck077"
Output: 0
Explanation:
The distinct digits are 0 and 7.
The largest digit is 7.
The second largest distinct digit is 0.
```

### Constraints

```text
1 <= s.length <= 500
s consists of English lowercase letters and digits.
```

---

## 🎯 Understanding the Problem

The task is not to find the second digit encountered in the string. It asks for the **second largest distinct digit**.

For example:

```text
s = "987766"

Distinct digits = {9, 8, 7, 6}

Largest digit = 9
Second largest digit = 8
```

Repeated digits do not create additional candidates:

```text
s = "999888"

Distinct digits = {9, 8}

Answer = 8
```

If the string contains fewer than two distinct digits, return `-1`.

### Important Observations

1. Only characters between `'0'` and `'9'` are relevant.
2. Letters must be ignored.
3. Duplicate digits must not be treated as separate values.
4. We only need the two largest distinct digits.
5. Since digits are limited to the range `0` through `9`, the answer can be found efficiently with constant auxiliary space.

---

## 🧠 Pattern Recognition

This problem is a combination of:

- **String Traversal:** Visit every character exactly once.
- **Character Classification:** Check whether a character is a numerical digit.
- **Distinct Element Handling:** Avoid counting duplicate digits more than once.
- **Top-Two Tracking:** Maintain the largest and second largest distinct values.

### When should you recognize this pattern?

Use this pattern when a problem asks you to find:

- The largest and second largest distinct element.
- The smallest and second smallest distinct element.
- The top `k` values while traversing an array or string.
- A maximum or minimum without sorting the entire input.

The key idea is to maintain the best candidates while processing the input instead of sorting all elements.

---

## 🔍 Approach 1: Single-Pass Traversal (Track Largest and Second Largest)

### Intuition

We can solve the problem by maintaining two variables:

- `largest`: The largest distinct digit found so far.
- `secondLargest`: The second largest distinct digit found so far.

Initially, both variables are set to `-1`, because no digit has been processed.

For every character in the string:

1. Ignore it if it is not a digit.
2. Convert the digit character into its integer value.
3. If it is equal to `largest` or `secondLargest`, skip it because it is already represented.
4. If it is greater than `largest`, move the old largest value into `secondLargest` and update `largest`.
5. Otherwise, if it is greater than `secondLargest`, update `secondLargest`.

At the end, `secondLargest` contains the required answer, or `-1` if no second distinct digit exists.

### Algorithm

```text
1. Initialize largest = -1.
2. Initialize secondLargest = -1.

3. Traverse every character ch in the string:
      a. If ch is not a digit:
            Continue.

      b. Convert ch into an integer digit.

      c. If digit == largest or digit == secondLargest:
            Continue.

      d. If digit > largest:
            secondLargest = largest
            largest = digit

      e. Else if digit > secondLargest:
            secondLargest = digit

4. Return secondLargest.
```

### Flowchart

```text
             ┌─────────────────────┐
             │       Start         │
             └──────────┬──────────┘
                        │
                        ▼
          ┌──────────────────────────┐
          │ largest = -1             │
          │ secondLargest = -1       │
          └────────────┬─────────────┘
                       │
                       ▼
             ┌─────────────────┐
             │ Read next char  │
             └────────┬────────┘
                      │
                      ▼
              ┌───────────────┐
              │ Is it a digit?│
              └──────┬────────┘
                 No  │  Yes
              ┌──────┘   └─────────┐
              │                    ▼
              │          ┌─────────────────┐
              │          │ Convert to int  │
              │          └────────┬────────┘
              │                   │
              │                   ▼
              │        ┌──────────────────────┐
              │        │ Already tracked?     │
              │        └─────────┬────────────┘
              │              Yes│ No
              │          ┌───────┘ └──────────┐
              │          │                   ▼
              │          │         ┌─────────────────┐
              │          │         │ digit > largest?│
              │          │         └───────┬─────────┘
              │          │             Yes│ No
              │          │          ┌─────┘ └────────┐
              │          │          ▼                ▼
              │          │   ┌──────────────┐  ┌───────────────────┐
              │          │   │ second =     │  │ digit > second?   │
              │          │   │ largest      │  └─────────┬─────────┘
              │          │   │ largest=digit│        Yes│ No
              │          │   └──────┬───────┘     ┌─────┘ └──────┐
              │          │          │             ▼              │
              │          │          │       ┌──────────────┐     │
              │          │          │       │ second=digit │     │
              │          │          │       └──────┬───────┘     │
              └──────────┴──────────┴──────────────┴─────────────┘
                                      │
                                      ▼
                            ┌─────────────────┐
                            │ More characters?│
                            └───────┬─────────┘
                               Yes  │  No
                              ┌─────┘  └──────────┐
                              │                   ▼
                              │        ┌───────────────────┐
                              │        │ Return second     │
                              │        │ largest            │
                              │        └───────────────────┘
                              │
                              └── Read next character
```

### Dry Run

Consider:

```text
s = "dfa12321afd"
```

Initially:

```text
largest = -1
secondLargest = -1
```

| Character | Digit? | Action | largest | secondLargest |
|---|---|---|---:|---:|
| `d` | No | Ignore | -1 | -1 |
| `f` | No | Ignore | -1 | -1 |
| `a` | No | Ignore | -1 | -1 |
| `1` | Yes | Set largest | 1 | -1 |
| `2` | Yes | New largest | 2 | 1 |
| `3` | Yes | New largest | 3 | 2 |
| `2` | Yes | Already tracked | 3 | 2 |
| `1` | Yes | Already tracked | 3 | 2 |
| `a` | No | Ignore | 3 | 2 |
| `f` | No | Ignore | 3 | 2 |
| `d` | No | Ignore | 3 | 2 |

Final result:

```text
largest = 3
secondLargest = 2

Answer = 2
```

### Why Does This Approach Work?

We maintain the two largest distinct digits encountered so far.

For each new digit, exactly three useful situations can occur:

1. **New largest digit:** The previous largest becomes the second largest.
2. **Between the largest and second largest:** It replaces the second largest.
3. **Not large enough or already present:** Neither tracked value changes.

Therefore, after processing every character, the two variables represent the two largest distinct digits in the complete string.

### Complexity Analysis

Let `n` be the length of the string.

- **Time Complexity: `O(n)`** — Every character is visited exactly once, and each operation takes constant time.
- **Auxiliary Space Complexity: `O(1)`** — Only two integer variables are maintained.

---

## 🔍 Approach 2: Boolean Frequency Array (Digit Presence Tracking)

### Intuition

Another way to solve the problem is to record which digits appear in the string.

Since there are only ten possible decimal digits (`0` to `9`), we can create a Boolean array of size 10.

```text
seen[0], seen[1], ..., seen[9]
```

Initially, every position is `false`.

While traversing the string:

1. Ignore alphabetic characters.
2. Convert each numerical character into an integer.
3. Mark `seen[digit] = true`.

After processing the string, traverse the Boolean array from digit `9` down to digit `0`.

- The first present digit is the largest.
- The second present digit is the second largest.
- If fewer than two digits are present, return `-1`.

### Algorithm

```text
1. Create a Boolean array seen[10], initialized to false.

2. Traverse every character in the string:
      a. If the character is a digit:
            digit = character - '0'
            seen[digit] = true

3. Initialize count = 0.

4. Traverse digit from 9 down to 0:
      a. If seen[digit] is true:
            count = count + 1

      b. If count == 2:
            Return digit.

5. Return -1.
```

### Flowchart

```text
          ┌─────────────────────────┐
          │          Start          │
          └────────────┬────────────┘
                       │
                       ▼
          ┌─────────────────────────┐
          │ Initialize seen[10]     │
          │ with false values       │
          └────────────┬────────────┘
                       │
                       ▼
             ┌─────────────────┐
             │ Traverse string │
             └────────┬────────┘
                      │
                      ▼
              ┌───────────────┐
              │ Is char digit?│
              └───────┬───────┘
                 Yes  │  No
              ┌───────┘  └────────┐
              ▼                   │
       ┌────────────────┐         │
       │ Mark seen[digit]│        │
       │ = true          │        │
       └────────┬───────┘         │
                └────────┬────────┘
                         │
                         ▼
              ┌──────────────────┐
              │ More characters? │
              └────────┬─────────┘
                   Yes │ No
                  ┌────┘ └────────────┐
                  │                   ▼
                  │         ┌──────────────────┐
                  │         │ count = 0        │
                  │         │ digit = 9        │
                  │         └────────┬─────────┘
                  │                  │
                  │                  ▼
                  │          ┌───────────────┐
                  │          │ seen[digit]?  │
                  │          └───────┬───────┘
                  │              Yes│ No
                  │          ┌───────┘ └───────┐
                  │          ▼                 │
                  │     ┌─────────────┐        │
                  │     │ count++     │        │
                  │     └──────┬──────┘        │
                  │            │               │
                  │            ▼               │
                  │     ┌──────────────┐       │
                  │     │ count == 2?  │       │
                  │     └──────┬───────┘       │
                  │        Yes │ No            │
                  │       ┌────┘ └─────────────┤
                  │       ▼                    ▼
                  │  ┌───────────┐      ┌─────────────┐
                  │  │ Return    │      │ digit--     │
                  │  │ digit     │      └──────┬──────┘
                  │  └───────────┘             │
                  │                            ▼
                  │                    Continue scan
                  │
                  └── Read next character

              If scan finishes:
                   Return -1
```

### Dry Run

Consider:

```text
s = "ck077"
```

Initially:

```text
seen = [false, false, false, false, false,
        false, false, false, false, false]
```

After traversing the string:

- `c` and `k` are ignored.
- `0` marks `seen[0] = true`.
- `7` marks `seen[7] = true`.
- The repeated `7` does not change the result.

Present digits:

```text
Digit:  0 1 2 3 4 5 6 7 8 9
Seen:   T F F F F F F T F F
```

Now scan from `9` down to `0`:

| Digit | Present? | Count |
|---:|---|---:|
| 9 | No | 0 |
| 8 | No | 0 |
| 7 | Yes | 1 |
| 6 | No | 1 |
| 5 | No | 1 |
| 4 | No | 1 |
| 3 | No | 1 |
| 2 | No | 1 |
| 1 | No | 1 |
| 0 | Yes | 2 |

The second present digit is `0`.

```text
Answer = 0
```

### Why Does This Approach Work?

The Boolean array records the presence of each possible digit, so duplicates are automatically eliminated.

Scanning from `9` to `0` visits distinct present digits in descending numerical order. Consequently, the second present digit encountered is exactly the second largest distinct digit.

### Complexity Analysis

Let `n` be the length of the string.

- **Time Complexity: `O(n + 10) = O(n)`** — One traversal processes the string, and a second traversal checks the ten possible digits.
- **Auxiliary Space Complexity: `O(10) = O(1)`** — The Boolean array always contains exactly ten entries.

---

## ⚖️ Approach Comparison

| Feature | Approach 1: Two Variables | Approach 2: Boolean Array |
|---|---|---|
| Main idea | Track top two digits | Track digit presence |
| String traversals | One | One |
| Additional scan | None | Ten digits |
| Time Complexity | `O(n)` | `O(n)` |
| Auxiliary Space | `O(1)` | `O(1)` |
| Duplicate handling | Explicit comparison | Automatic |
| Best use | General top-two tracking | Small fixed digit domain |

### Which Approach Is Better?

Both approaches are optimal in asymptotic time and space.

- **Approach 1** is concise and directly maintains the two required values.
- **Approach 2** is easy to understand and is particularly useful when the input domain is small and fixed.

For this problem, Approach 1 is a strong default because it needs only one pass and two variables.

---

## 💻 Complete Code Solutions

Both approaches are included in each language file. Each implementation has its own explanation, logic, and complexity analysis in the comments.

### 1. Java — `Solution.java`

```java
/*
 * LeetCode 1796. Second Largest Digit in a String
 * Pattern: String Traversal + Distinct Elements
 */

// ============================================================
// Approach-1: Single Pass (Track Largest and Second Largest)
// ============================================================

/*
 * Recognition:
 * We need the two largest DISTINCT digits, while ignoring letters.
 * Maintaining two candidates avoids sorting the complete input.
 *
 * Logic:
 * 1. Initialize largest and secondLargest to -1.
 * 2. Traverse each character and skip non-digits.
 * 3. Convert a digit character to its integer value.
 * 4. Skip it if it equals either tracked value.
 * 5. If digit > largest, move largest into secondLargest,
 *    then update largest.
 * 6. Otherwise, if digit > secondLargest, update secondLargest.
 * 7. Return secondLargest.
 *
 * Why it works:
 * The variables always contain the two largest distinct digits
 * seen so far. A new maximum pushes the old maximum into second place.
 *
 * T.C : O(n)
 * S.C : O(1)
 */

class Solution {

    public int secondHighest(String s) {

        int largest = -1;
        int secondLargest = -1;

        for (char ch : s.toCharArray()) {

            if (!Character.isDigit(ch)) {
                continue;
            }

            int digit = ch - '0';

            // Avoid counting a digit more than once.
            if (digit == largest || digit == secondLargest) {
                continue;
            }

            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            }
            else if (digit > secondLargest) {
                secondLargest = digit;
            }
        }

        return secondLargest;
    }
}


// ============================================================
// Approach-2: Boolean Array (Digit Presence Tracking)
// ============================================================

/*
 * Recognition:
 * The possible values are from a small, fixed domain: digits 0 to 9.
 * A Boolean array can record which distinct digits are present.
 *
 * Logic:
 * 1. Create seen[10], initially false.
 * 2. Traverse the string and mark seen[digit] = true for each digit.
 * 3. Scan digit values from 9 down to 0.
 * 4. Count each present digit.
 * 5. Return the digit when the count reaches two.
 * 6. If fewer than two distinct digits are present, return -1.
 *
 * Why it works:
 * Each digit has one Boolean position, so duplicates are removed.
 * Scanning from 9 downward visits present digits in descending order.
 * The second present digit is therefore the required answer.
 *
 * T.C : O(n + 10) = O(n)
 * S.C : O(10) = O(1)
 */

class Solution2 {

    public int secondHighest(String s) {

        boolean[] seen = new boolean[10];

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                int digit = ch - '0';
                seen[digit] = true;
            }
        }

        int count = 0;

        for (int digit = 9; digit >= 0; digit--) {

            if (seen[digit]) {
                count++;

                if (count == 2) {
                    return digit;
                }
            }
        }

        return -1;
    }
}
```

### 2. C++ — `Solution.cpp`

```cpp
/*
 * LeetCode 1796. Second Largest Digit in a String
 * Pattern: String Traversal + Distinct Elements
 */

#include <bits/stdc++.h>
using namespace std;


// ============================================================
// Approach-1: Single Pass (Track Largest and Second Largest)
// ============================================================

/*
 * Recognition:
 * We need the two largest DISTINCT digits and must ignore letters.
 * Two running variables are enough; sorting is not required.
 *
 * Logic:
 * 1. Initialize largest and secondLargest to -1.
 * 2. Traverse every character and skip non-digits.
 * 3. Convert the digit character using ch - '0'.
 * 4. Skip it if it is already one of the tracked values.
 * 5. If it is greater than largest, shift largest into secondLargest.
 * 6. Otherwise, if it is greater than secondLargest, update secondLargest.
 * 7. Return secondLargest.
 *
 * Why it works:
 * After every character, the variables represent the two largest
 * distinct digits processed so far.
 *
 * T.C : O(n)
 * S.C : O(1)
 */

class Solution {
public:

    int secondHighest(string s) {

        int largest = -1;
        int secondLargest = -1;

        for (char ch : s) {

            if (ch < '0' || ch > '9') {
                continue;
            }

            int digit = ch - '0';

            if (digit == largest || digit == secondLargest) {
                continue;
            }

            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            }
            else if (digit > secondLargest) {
                secondLargest = digit;
            }
        }

        return secondLargest;
    }
};


// ============================================================
// Approach-2: Boolean Array (Digit Presence Tracking)
// ============================================================

/*
 * Recognition:
 * The input values of interest belong to the fixed range 0 to 9.
 * A Boolean array can represent the presence of each distinct digit.
 *
 * Logic:
 * 1. Initialize a Boolean array of size 10 to false.
 * 2. Traverse the string and mark each digit as present.
 * 3. Scan digits from 9 down to 0.
 * 4. Count present digits and return the second one.
 * 5. Return -1 if fewer than two distinct digits exist.
 *
 * Why it works:
 * Each digit maps to exactly one array position, so duplicates
 * cannot increase the count. Descending order gives the ranking.
 *
 * T.C : O(n + 10) = O(n)
 * S.C : O(10) = O(1)
 */

class Solution2 {
public:

    int secondHighest(string s) {

        bool seen[10] = {false};

        for (char ch : s) {

            if (ch >= '0' && ch <= '9') {
                int digit = ch - '0';
                seen[digit] = true;
            }
        }

        int count = 0;

        for (int digit = 9; digit >= 0; digit--) {

            if (seen[digit]) {
                count++;

                if (count == 2) {
                    return digit;
                }
            }
        }

        return -1;
    }
};
```

### 3. Python — `Solution.py`

```python
"""
LeetCode 1796. Second Largest Digit in a String
Pattern: String Traversal + Distinct Elements
"""


# ============================================================
# Approach-1: Single Pass (Track Largest and Second Largest)
# ============================================================

"""
Recognition:
We need the two largest DISTINCT digits and must ignore letters.
Two variables let us track these values without sorting.

Logic:
1. Initialize largest and second_largest to -1.
2. Traverse each character and skip non-digits.
3. Convert each digit character to an integer.
4. Skip it if it equals either tracked value.
5. If digit > largest, shift largest into second_largest
   and update largest.
6. Otherwise, if digit > second_largest, update second_largest.
7. Return second_largest.

Why it works:
The two variables always represent the two largest distinct
digits encountered so far.

T.C : O(n)
S.C : O(1)
"""


class Solution:

    def secondHighest(self, s: str) -> int:

        largest = -1
        second_largest = -1

        for ch in s:

            if not ch.isdigit():
                continue

            digit = int(ch)

            if digit == largest or digit == second_largest:
                continue

            if digit > largest:
                second_largest = largest
                largest = digit

            elif digit > second_largest:
                second_largest = digit

        return second_largest


# ============================================================
# Approach-2: Boolean Array (Digit Presence Tracking)
# ============================================================

"""
Recognition:
Only ten possible digits exist, from 0 through 9.
A Boolean array can record which distinct digits occur.

Logic:
1. Create a Boolean array of size 10.
2. Traverse the string and mark every encountered digit.
3. Scan the array from digit 9 down to digit 0.
4. Count present digits.
5. Return the digit when the count reaches two.
6. Return -1 if there are fewer than two distinct digits.

Why it works:
The Boolean array records presence rather than frequency,
so repeated occurrences are counted only once.
Descending traversal identifies the second largest digit.

T.C : O(n + 10) = O(n)
S.C : O(10) = O(1)
"""


class Solution2:

    def secondHighest(self, s: str) -> int:

        seen = [False] * 10

        for ch in s:

            if ch.isdigit():
                digit = int(ch)
                seen[digit] = True

        count = 0

        for digit in range(9, -1, -1):

            if seen[digit]:
                count += 1

                if count == 2:
                    return digit

        return -1
```

### Code Complexity Summary

| Language | Approach 1 Time | Approach 1 Space | Approach 2 Time | Approach 2 Space |
|---|---:|---:|---:|---:|
| Java | `O(n)` | `O(1)` | `O(n)` | `O(1)` |
| C++ | `O(n)` | `O(1)` | `O(n)` | `O(1)` |
| Python | `O(n)` | `O(1)` | `O(n)` | `O(1)` |

> **LeetCode submission note:** The two approaches are kept together for repository reference. Submit only one `Solution` implementation at a time on LeetCode. The `Solution2` class is the alternative implementation.

---

## 🧪 Important Edge Cases

| Input | Distinct Digits | Expected Output | Reason |
|---|---|---:|---|
| `"abc"` | None | `-1` | No numerical digit |
| `"7"` | 7 | `-1` | Only one distinct digit |
| `"7777"` | 7 | `-1` | Repeated digit counts once |
| `"12"` | 1, 2 | `1` | Smallest valid second largest |
| `"98"` | 8, 9 | `8` | Two distinct digits |
| `"909"` | 0, 9 | `0` | Zero can be the answer |
| `"a1b2c3"` | 1, 2, 3 | `2` | Letters are ignored |
| `"9876543210"` | 0–9 | `8` | All digits are present |
| `"999888777"` | 7, 8, 9 | `8` | Duplicates do not affect ranking |
| `"000123"` | 0, 1, 2, 3 | `2` | Leading/repeated zeros are handled |

---

## ⚠️ Common Mistakes to Avoid

### 1. Treating duplicate digits as separate values

Incorrect thinking:

```text
s = "9998"

Second largest = 9
```

Correct result:

```text
Distinct digits = {9, 8}
Answer = 8
```

### 2. Forgetting to ignore alphabetic characters

The input is alphanumeric. Do not attempt to convert every character into an integer.

Always check whether the character is a digit first.

### 3. Returning the largest digit

The problem asks for the second largest distinct digit, not the largest one.

### 4. Mishandling the initial values

Initialize both tracking variables to `-1`. This makes it possible to return `-1` when fewer than two distinct digits exist.

### 5. Incorrectly updating the second largest value

When a new largest digit is found, the previous largest must become the second largest.

For example:

```text
largest = 6
secondLargest = 4
new digit = 9

Updated:
largest = 9
secondLargest = 6
```

### 6. Confusing character and integer comparisons

A character such as `'8'` is not the same type as integer `8`. Convert the character to its numerical value before comparing it with integer variables.

---

## 🎤 Interview Explanation

**Question: How would you find the second largest distinct digit in an alphanumeric string?**

I would traverse the string once and maintain two variables: `largest` and `secondLargest`, both initialized to `-1`.

For each character, I first check whether it is a numerical digit. If it is not, I ignore it. Otherwise, I convert it into an integer.

If the digit is already equal to either tracked value, I skip it to avoid duplicates. If it is greater than the current largest digit, I move the old largest into the second-largest variable and update the largest. Otherwise, if it is greater than the current second largest, I update only the second-largest value.

After processing the complete string, I return the second-largest value. If there are fewer than two distinct digits, it remains `-1`.

This solution takes `O(n)` time and `O(1)` auxiliary space.

---

## 📚 Key Takeaways

1. Traverse a string to process only the characters relevant to the problem.
2. Always distinguish between largest and second largest **distinct** values.
3. Maintain top candidates during traversal to avoid unnecessary sorting.
4. A fixed-size Boolean array is useful when the value domain is small.
5. Initialize answer-tracking variables carefully to handle missing candidates.
6. Understand the difference between character values and numerical digit values.

---

## 🚀 Related Concepts to Practice

- Finding the largest and smallest element in an array.
- Finding the second largest distinct element.
- Finding the top `k` elements.
- Counting distinct characters in a string.
- Frequency arrays and hash sets.
- Single-pass array and string traversal.

---

## 🏁 Final Summary

The problem demonstrates how a simple traversal can solve a ranking task without sorting.

- **Approach 1:** Maintain the largest and second largest distinct digits using two variables.
- **Approach 2:** Record digit presence in a Boolean array and scan from `9` down to `0`.

Both approaches achieve `O(n)` time and `O(1)` auxiliary space.

**Recommended approach:** Single-Pass Traversal (Track Largest and Second Largest).

---

**Happy Coding! Keep Practicing and Keep Growing.** 🚀

[GitHub](https://github.com/Shailendra0320) • [LeetCode](https://leetcode.com/u/Shailu03/) • [Portfolio](https://shailendra0320.github.io/shailendra-portfolio/)
