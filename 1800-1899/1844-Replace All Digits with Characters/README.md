# [1844. Replace All Digits with Characters](https://leetcode.com/problems/replace-all-digits-with-characters/)

![LeetCode](https://img.shields.io/badge/LeetCode-1844-orange?logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)
![Topic](https://img.shields.io/badge/Topic-String-blue)
![Languages](https://img.shields.io/badge/Languages-Java%20%7C%20C%2B%2B%20%7C%20Python-yellow)
![Time Complexity](https://img.shields.io/badge/Time-O(n)-success)
![Space Complexity](https://img.shields.io/badge/Space-O(n)-blue)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

1. [Problem Overview](#problem-overview)
2. [Problem Statement](#problem-statement)
3. [Examples](#examples)
4. [Constraints](#constraints)
5. [Understanding the Transformation](#understanding-the-transformation)
6. [Key Observations](#key-observations)
7. [Character Arithmetic](#character-arithmetic)
8. [Approach 1: Direct Character Array Modification](#approach-1-direct-character-array-modification)
9. [Approach 1: Step-by-Step Dry Run](#approach-1-step-by-step-dry-run)
10. [Approach 1: Java Implementation](#approach-1-java-implementation)
11. [Approach 1: C++ Implementation](#approach-1-c-implementation)
12. [Approach 1: Python Implementation](#approach-1-python-implementation)
13. [Approach 1: Complexity Analysis](#approach-1-complexity-analysis)
14. [Approach 2: Build the Result](#approach-2-build-the-result)
15. [Approach 2: Step-by-Step Dry Run](#approach-2-step-by-step-dry-run)
16. [Approach 2: Java Implementation](#approach-2-java-implementation)
17. [Approach 2: C++ Implementation](#approach-2-c-implementation)
18. [Approach 2: Python Implementation](#approach-2-python-implementation)
19. [Approach 2: Complexity Analysis](#approach-2-complexity-analysis)
20. [Approach 3: Functional Mapping](#approach-3-functional-mapping)
21. [Approach Comparison](#approach-comparison)
22. [Visual Walkthrough](#visual-walkthrough)
23. [Correctness Proof](#correctness-proof)
24. [Edge Cases](#edge-cases)
25. [Test Cases](#test-cases)
26. [Common Mistakes](#common-mistakes)
27. [Why the Greedy Choice Works](#why-the-greedy-choice-works)
28. [Interview Explanation](#interview-explanation)
29. [Follow-Up Questions](#follow-up-questions)
30. [Related Concepts](#related-concepts)
31. [Final Complexity Summary](#final-complexity-summary)
32. [Recommended Solution](#recommended-solution)
33. [Key Takeaways](#key-takeaways)

---

## Problem Overview

| Property | Value |
|---|---|
| Problem Number | 1844 |
| Problem Name | Replace All Digits with Characters |
| Platform | LeetCode |
| Difficulty | Easy |
| Primary Topic | String |
| Related Topics | Simulation, Character Arithmetic, ASCII |
| Input | A string containing lowercase letters and digits |
| Output | The transformed string |
| Optimal Time Complexity | O(n) |
| Auxiliary Space | O(n) for array/list-based implementations |
| Main Technique | Single traversal |

**Problem link:** [1844. Replace All Digits with Characters](https://leetcode.com/problems/replace-all-digits-with-characters/)

---

## Problem Statement

You are given a string `s` consisting of lowercase English letters and digits.

For every digit in the string, replace it with the character that comes after the previous character by the number represented by that digit.

For a digit at index `i`, the replacement is calculated as:

\[
\text{replacement} = s[i-1] + (s[i] - '0')
\]

Here:

- `s[i - 1]` is the character immediately before the digit.
- `s[i] - '0'` converts the digit character into its numeric value.
- Adding the numeric value to the previous character shifts it forward in the alphabet.

The first character is always a letter, and every digit is guaranteed to have a preceding character.

Return the modified string.

### In Simple Words

Whenever we encounter a digit:

1. Look at the character immediately before it.
2. Find the numeric value of the digit.
3. Move forward in the alphabet by that many positions.
4. Replace the digit with the resulting character.

Letters that are already present in the string remain unchanged.

The length of the string also remains unchanged.

---

## Examples

### Example 1

**Input:**

```text
s = "a1c1e1"
```

**Output:**

```text
"abcdef"
```

**Explanation:**

The digit `1` shifts the preceding character forward by one position.

| Original pair | Calculation | Replacement |
|---|---|---|
| `a1` | `a + 1` | `b` |
| `c1` | `c + 1` | `d` |
| `e1` | `e + 1` | `f` |

The original letters remain at their positions, and each digit is replaced.

```text
Original:  a 1 c 1 e 1
Result:    a b c d e f
```

Therefore, the answer is:

```text
"abcdef"
```

### Example 2

**Input:**

```text
s = "a1b2c3d4e"
```

**Output:**

```text
"abbdcfdhe"
```

**Explanation:**

| Digit index | Previous letter | Digit | Calculation | New character |
|---:|:---:|---:|---|:---:|
| 1 | `a` | 1 | `a + 1` | `b` |
| 3 | `b` | 2 | `b + 2` | `d` |
| 5 | `c` | 3 | `c + 3` | `f` |
| 7 | `d` | 4 | `d + 4` | `h` |

The final string is:

```text
"abbdcfdhe"
```

---

## Constraints

- `1 <= s.length <= 100`
- `s` consists only of lowercase English letters and digits.
- It is guaranteed that `s[0]` is a letter.
- It is guaranteed that every digit has a letter immediately before it.

### What the Constraints Tell Us

1. The string is small, but a linear solution is still the natural choice.
2. The first character never needs replacement.
3. Every digit has a valid preceding character.
4. The input follows the letter-digit pattern required by the transformation.
5. We do not need a hash map, sorting, recursion, or dynamic programming.
6. Every character can be processed in constant time.

---

## Understanding the Transformation

The input has a predictable structure.

A valid string starts with a lowercase letter. Each following digit is paired with the letter immediately before it.

For example:

```text
a 1 b 2 c 3 d 4 e
```

The positions are:

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
|---|---|---|---|---|---|---|---|---|---|
| Character | a | 1 | b | 2 | c | 3 | d | 4 | e |
| Type | Letter | Digit | Letter | Digit | Letter | Digit | Letter | Digit | Letter |

The digits appear at odd indices:

```text
1, 3, 5, 7, ...
```

The original letters appear at even indices:

```text
0, 2, 4, 6, 8, ...
```

This pattern allows us to skip every other index in the direct-modification approach.

### Important Detail

The digit modifies the character immediately before it, not the character immediately after it.

For example:

```text
Input pair:  b2
Previous:    b
Shift:       2
Result:      d
```

The digit `2` is not copied into the result.

---

## Key Observations

1. The first character is always a lowercase English letter.
2. Every digit has a valid preceding letter.
3. The digit's numeric value determines the alphabet shift.
4. Only digit positions need to be changed.
5. Existing letters must remain unchanged.
6. The string length remains the same.
7. The transformation can be performed from left to right.
8. A digit at index `i` uses the character at index `i - 1`.
9. Character arithmetic avoids searching through the alphabet.
10. Each digit is processed exactly once.
11. No additional data structure is required for the direct-modification approach beyond the mutable representation.
12. A single traversal is sufficient to solve the problem optimally.

---

## Character Arithmetic

Characters are represented internally using numeric character codes.

For lowercase English letters, consecutive letters have consecutive character codes.

Therefore, adding a small integer to a lowercase letter moves forward in the alphabet.

### Examples

```text
'a' + 1 = 'b'
'b' + 1 = 'c'
'b' + 2 = 'd'
'c' + 3 = 'f'
'd' + 4 = 'h'
```

### Converting a Digit Character to an Integer

A digit in a string is a character, not an integer.

For example:

```text
'3'
```

To obtain the integer `3`, subtract the character `'0'`:

```java
int shift = digit - '0';
```

The same operation works in C++:

```cpp
int shift = digit - '0';
```

In Python, use:

```python
shift = int(digit)
```

### Character Shift Formula

For a digit at index `i`:

\[
\boxed{\text{newChar} = \text{previousChar} + \text{digitValue}}
\]

In Java and C++:

```java
char newChar = (char) (previousChar + shift);
```

In Python:

```python
new_char = chr(ord(previous_char) + shift)
```

### Why No Alphabet Array Is Needed

We could create an array containing all lowercase letters and search for the previous character.

However, this would add unnecessary work.

Because the character codes of lowercase English letters are consecutive, arithmetic directly gives the required character.

---

# Approach 1: Direct Character Array Modification

## Intuition

The first approach modifies the string's digit positions directly.

In Java and Python, strings are immutable. Therefore, we first convert the string into a mutable character array or list.

In C++, a local `string` object can be modified by index.

We start from index `1` because index `0` always contains a letter.

Then we move two positions at a time:

```text
i = 1, 3, 5, 7, ...
```

At each position:

1. Read the digit.
2. Convert it into an integer.
3. Read the previous character.
4. Shift the previous character by the digit value.
5. Replace the digit with the shifted character.

After processing all digit positions, return the modified string.

## Why Start at Index 1?

The first character is guaranteed to be a letter.

There is no digit at index `0`, so processing it is unnecessary.

The first possible digit is at index `1`.

## Why Increment by 2?

The input follows an alternating letter-digit pattern.

Therefore, digit positions are:

```text
1, 3, 5, 7, ...
```

Moving by two visits only the positions that contain digits.

This avoids unnecessary checks at letter positions.

## Algorithm

1. Convert the input string into a mutable character array.
2. Initialize the loop index to `1`.
3. Continue while the index is smaller than the string length.
4. Calculate the digit value using `chars[i] - '0'`.
5. Add the digit value to `chars[i - 1]`.
6. Store the resulting character at `chars[i]`.
7. Increase the index by `2`.
8. Convert the modified array back into a string.
9. Return the result.

## Pseudocode

```text
FUNCTION replaceDigits(s):

    chars = convert s into mutable character array

    FOR i = 1 TO length(chars) - 1 STEP 2:

        shift = numeric value of chars[i]

        previous = chars[i - 1]

        chars[i] = previous + shift

    RETURN string formed from chars
```

## Step-by-Step Dry Run

Consider:

```text
s = "a1b2c3d4e"
```

Initial character array:

```text
Index:       0 1 2 3 4 5 6 7 8
Character:   a 1 b 2 c 3 d 4 e
```

### Iteration 1

```text
i = 1
chars[i] = '1'
chars[i - 1] = 'a'
```

Convert digit:

```text
shift = '1' - '0'
shift = 1
```

Calculate replacement:

```text
'a' + 1 = 'b'
```

Update:

```text
Before: a 1 b 2 c 3 d 4 e
After:  a b b 2 c 3 d 4 e
```

### Iteration 2

```text
i = 3
chars[i] = '2'
chars[i - 1] = 'b'
```

Convert digit:

```text
shift = '2' - '0'
shift = 2
```

Calculate replacement:

```text
'b' + 2 = 'd'
```

Update:

```text
Before: a b b 2 c 3 d 4 e
After:  a b b d c 3 d 4 e
```

### Iteration 3

```text
i = 5
chars[i] = '3'
chars[i - 1] = 'c'
```

Convert digit:

```text
shift = '3' - '0'
shift = 3
```

Calculate replacement:

```text
'c' + 3 = 'f'
```

Update:

```text
Before: a b b d c 3 d 4 e
After:  a b b d c f d 4 e
```

### Iteration 4

```text
i = 7
chars[i] = '4'
chars[i - 1] = 'd'
```

Convert digit:

```text
shift = '4' - '0'
shift = 4
```

Calculate replacement:

```text
'd' + 4 = 'h'
```

Update:

```text
Before: a b b d c f d 4 e
After:  a b b d c f d h e
```

### Final Result

```text
"abbdcfdhe"
```

## Dry Run Table

| Iteration | Index | Previous Character | Digit | Shifted Character | Current String |
|---:|---:|:---:|---:|:---:|---|
| Initial | - | - | - | - | `a1b2c3d4e` |
| 1 | 1 | a | 1 | b | `ab b2c3d4e` |
| 2 | 3 | b | 2 | d | `abbdc3d4e` |
| 3 | 5 | c | 3 | f | `abbdcfd4e` |
| 4 | 7 | d | 4 | h | `abbdcfdhe` |

The spaces in the table's intermediate visual representation are only separators; the actual string has no spaces.

---

## Approach 1: Java Implementation

```java
class Solution {

    // Approach-1 (Direct Character Array Modification)
    // T.C: O(n)
    // S.C: O(n)

    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            int shift = chars[i] - '0';

            chars[i] = (char) (chars[i - 1] + shift);
        }

        return new String(chars);
    }
}
```

### Java Code Explanation

**1. Convert the string into a character array**

```java
char[] chars = s.toCharArray();
```

Java strings cannot be modified directly.

The `toCharArray()` method creates a mutable character array.

**2. Visit digit positions**

```java
for (int i = 1; i < chars.length; i += 2)
```

The loop begins at index `1` and advances by two.

**3. Convert the digit into an integer**

```java
int shift = chars[i] - '0';
```

Subtracting `'0'` converts the digit character into its numeric value.

**4. Replace the digit**

```java
chars[i] = (char) (chars[i - 1] + shift);
```

The previous character is shifted forward by the digit value.

The result is cast back to `char`.

**5. Return the transformed string**

```java
return new String(chars);
```

The modified character array is converted back into a Java string.

---

## Approach 1: C++ Implementation

```cpp
class Solution {
public:

    // Approach-1 (Direct String Modification)
    // T.C: O(n)
    // S.C: O(1) auxiliary space beyond the mutable string

    string replaceDigits(string s) {

        for (int i = 1; i < (int)s.size(); i += 2) {
            int shift = s[i] - '0';

            s[i] = s[i - 1] + shift;
        }

        return s;
    }
};
```

### C++ Code Explanation

**1. Receive the string**

```cpp
string replaceDigits(string s)
```

The string is passed by value, so the function works with its own string object.

**2. Visit digit positions**

```cpp
for (int i = 1; i < (int)s.size(); i += 2)
```

The loop visits only odd indices.

**3. Convert the digit**

```cpp
int shift = s[i] - '0';
```

This converts a digit character into its numeric value.

**4. Update the current position**

```cpp
s[i] = s[i - 1] + shift;
```

The character at the current index is replaced with the shifted previous character.

**5. Return the modified string**

```cpp
return s;
```

The modified local string is returned.

---

## Approach 1: Python Implementation

```python
class Solution:

    # Approach-1 (Direct Character List Modification)
    # T.C: O(n)
    # S.C: O(n)

    def replaceDigits(self, s: str) -> str:
        chars = list(s)

        for i in range(1, len(chars), 2):
            shift = int(chars[i])

            chars[i] = chr(ord(chars[i - 1]) + shift)

        return ''.join(chars)
```

### Python Code Explanation

**1. Convert the string into a list**

```python
chars = list(s)
```

Python strings are immutable, but lists are mutable.

**2. Visit digit positions**

```python
for i in range(1, len(chars), 2):
```

The loop visits indices `1, 3, 5, ...`.

**3. Convert the digit**

```python
shift = int(chars[i])
```

The `int()` function converts the digit character into an integer.

**4. Shift the previous character**

```python
chars[i] = chr(ord(chars[i - 1]) + shift)
```

- `ord()` converts a character into its numeric code.
- The digit value is added to that code.
- `chr()` converts the resulting code back into a character.

**5. Join the list**

```python
return ''.join(chars)
```

The modified list is converted back into a string.

---

## Approach 1: Complexity Analysis

Let `n` be the length of the input string.

### Time Complexity: O(n)

The loop visits approximately half of the string's positions.

The number of iterations is at most:

\[
\left\lfloor \frac{n}{2} \right\rfloor
\]

Each iteration performs a constant number of operations:

- Read a digit.
- Convert it to an integer.
- Read the previous character.
- Perform character addition.
- Store the result.

Therefore:

\[
T(n) = O(n)
\]

The conversion of the input into a mutable representation and the creation of the returned string are also linear operations where applicable.

### Space Complexity

| Language | Space Explanation | Auxiliary Space |
|---|---|---:|
| Java | Character array and returned string | O(n) |
| C++ | Updates the local mutable string | O(1) beyond the string storage |
| Python | Character list and returned string | O(n) |

The algorithm itself does not need a separate map, set, stack, or other data structure.

---

# Approach 2: Build the Result

## Intuition

Instead of modifying the original string, we can construct a new result from left to right.

We maintain a result builder.

For each character:

- If it is a letter, append it directly.
- If it is a digit, get the last character already added to the result.
- Shift that character by the numeric value of the digit.
- Append the shifted character.

This approach processes every character in order.

The result is built one character at a time.

## Why Does the Last Result Character Work?

Whenever a digit is encountered, the character immediately before it has already been processed.

That previous character is the last character stored in the result.

For example:

```text
Input:  a1b2
```

After processing `a`:

```text
Result: a
```

When digit `1` is processed, the last result character is `a`.

We shift it:

```text
a + 1 = b
```

The result becomes:

```text
ab
```

The next original letter `b` is appended, and the following digit uses that newly appended `b`.

## Algorithm

1. Create an empty result builder.
2. Traverse every character of the input string.
3. If the current character is a letter, append it.
4. If the current character is a digit:
   - Convert it into an integer.
   - Read the last character from the result.
   - Shift that character by the digit value.
   - Append the shifted character.
5. Return the completed result.

## Pseudocode

```text
FUNCTION replaceDigits(s):

    result = empty string builder

    FOR each character ch in s:

        IF ch is a digit:

            shift = numeric value of ch

            previous = last character in result

            replacement = previous + shift

            append replacement to result

        ELSE:

            append ch to result

    RETURN result
```

## Step-by-Step Dry Run

Input:

```text
s = "a1c1e1"
```

Initial result:

```text
result = ""
```

### Iteration 1

Current character:

```text
ch = 'a'
```

It is a letter.

Append it:

```text
result = "a"
```

### Iteration 2

Current character:

```text
ch = '1'
```

It is a digit.

Previous result character:

```text
previous = 'a'
```

Digit value:

```text
shift = 1
```

Replacement:

```text
'a' + 1 = 'b'
```

Append:

```text
result = "ab"
```

### Iteration 3

Current character:

```text
ch = 'c'
```

It is a letter.

Append:

```text
result = "abc"
```

### Iteration 4

Current character:

```text
ch = '1'
```

It is a digit.

Previous result character:

```text
previous = 'c'
```

Shift:

```text
'c' + 1 = 'd'
```

Append:

```text
result = "abcd"
```

### Iteration 5

Current character:

```text
ch = 'e'
```

It is a letter.

Append:

```text
result = "abcde"
```

### Iteration 6

Current character:

```text
ch = '1'
```

It is a digit.

Previous result character:

```text
previous = 'e'
```

Shift:

```text
'e' + 1 = 'f'
```

Append:

```text
result = "abcdef"
```

### Final Result

```text
"abcdef"
```

## Dry Run Table

| Iteration | Current Character | Type | Operation | Result |
|---:|:---:|---|---|---|
| 1 | `a` | Letter | Append `a` | `a` |
| 2 | `1` | Digit | Shift `a` by 1 | `ab` |
| 3 | `c` | Letter | Append `c` | `abc` |
| 4 | `1` | Digit | Shift `c` by 1 | `abcd` |
| 5 | `e` | Letter | Append `e` | `abcde` |
| 6 | `1` | Digit | Shift `e` by 1 | `abcdef` |

---

## Approach 2: Java Implementation

```java
class Solution2 {

    // Approach-2 (StringBuilder)
    // T.C: O(n)
    // S.C: O(n)

    public String replaceDigits(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                int shift = ch - '0';

                char previous = result.charAt(result.length() - 1);

                result.append((char) (previous + shift));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
```

### Java Code Explanation

**1. Create a StringBuilder**

```java
StringBuilder result = new StringBuilder();
```

`StringBuilder` provides a mutable sequence of characters.

Appending characters is efficient.

**2. Traverse the input**

```java
for (int i = 0; i < s.length(); i++)
```

Unlike Approach 1, this approach visits every index.

**3. Read the current character**

```java
char ch = s.charAt(i);
```

**4. Check whether it is a digit**

```java
if (Character.isDigit(ch))
```

If it is a digit, we need to perform the shift.

**5. Get the numeric shift**

```java
int shift = ch - '0';
```

**6. Read the previous result character**

```java
char previous = result.charAt(result.length() - 1);
```

The problem guarantees that a digit has a preceding letter, so the result is not empty here.

**7. Append the shifted character**

```java
result.append((char) (previous + shift));
```

**8. Append letters directly**

```java
else {
    result.append(ch);
}
```

**9. Return the final string**

```java
return result.toString();
```

---

## Approach 2: C++ Implementation

```cpp
class Solution2 {
public:

    // Approach-2 (Build a Result String)
    // T.C: O(n)
    // S.C: O(n)

    string replaceDigits(string s) {
        string result;

        for (char ch : s) {

            if (isdigit(ch)) {
                int shift = ch - '0';

                char previous = result.back();

                result.push_back(previous + shift);
            }
            else {
                result.push_back(ch);
            }
        }

        return result;
    }
};
```

### C++ Code Explanation

**1. Create the result string**

```cpp
string result;
```

Initially, the result is empty.

**2. Traverse the input**

```cpp
for (char ch : s)
```

A range-based loop processes each character.

**3. Check whether the character is a digit**

```cpp
if (isdigit(ch))
```

**4. Convert the digit into an integer**

```cpp
int shift = ch - '0';
```

**5. Read the last result character**

```cpp
char previous = result.back();
```

The previous letter has already been appended.

**6. Append the shifted character**

```cpp
result.push_back(previous + shift);
```

**7. Append a letter directly**

```cpp
else {
    result.push_back(ch);
}
```

**8. Return the result**

```cpp
return result;
```

---

## Approach 2: Python Implementation

```python
class Solution2:

    # Approach-2 (Build Result Using List)
    # T.C: O(n)
    # S.C: O(n)

    def replaceDigits(self, s: str) -> str:
        result = []

        for ch in s:

            if ch.isdigit():
                shift = int(ch)

                previous = result[-1]

                result.append(chr(ord(previous) + shift))
            else:
                result.append(ch)

        return ''.join(result)
```

### Python Code Explanation

**1. Create an empty list**

```python
result = []
```

A list is used because appending to a list is efficient.

**2. Traverse every character**

```python
for ch in s:
```

**3. Check whether the character is a digit**

```python
if ch.isdigit():
```

**4. Convert the digit**

```python
shift = int(ch)
```

**5. Read the previous result character**

```python
previous = result[-1]
```

The index `-1` accesses the last element.

**6. Shift and append**

```python
result.append(chr(ord(previous) + shift))
```

**7. Append letters directly**

```python
else:
    result.append(ch)
```

**8. Join the list**

```python
return ''.join(result)
```

---

## Approach 2: Complexity Analysis

Let `n` be the length of the input string.

### Time Complexity: O(n)

Every character is visited exactly once.

For each character, we perform a constant number of operations.

Appending to a `StringBuilder`, C++ string, or Python list is amortized O(1).

Therefore:

\[
T(n) = O(n)
\]

### Space Complexity: O(n)

The result stores all characters of the transformed string.

Therefore:

\[
S(n) = O(n)
\]

---

# Approach 3: Functional Mapping

## Intuition

The input format allows us to think of the transformation as a mapping from each index to its final character.

For every index:

- If it contains a letter, keep it.
- If it contains a digit, calculate the shifted character using the previous index.

We can express this as a transformation of each position.

This approach is conceptually similar to direct modification, but it emphasizes the relationship between an index and its output value.

## Formula

For each index `i`:

\[
result[i] =
\begin{cases}
s[i], & \text{if } s[i] \text{ is a letter} \\
s[i-1] + (s[i]-'0'), & \text{if } s[i] \text{ is a digit}
\end{cases}
\]

## Pseudocode

```text
FUNCTION replaceDigits(s):

    result = empty character sequence

    FOR i from 0 to length(s) - 1:

        IF s[i] is a digit:

            shift = numeric value of s[i]

            append s[i - 1] + shift

        ELSE:

            append s[i]

    RETURN result
```

## Python Implementation

```python
class Solution3:

    # Approach-3 (Index-Based Functional Mapping)
    # T.C: O(n)
    # S.C: O(n)

    def replaceDigits(self, s: str) -> str:
        result = []

        for i in range(len(s)):
            if s[i].isdigit():
                shift = int(s[i])
                result.append(chr(ord(s[i - 1]) + shift))
            else:
                result.append(s[i])

        return ''.join(result)
```

## Complexity Analysis

- **Time Complexity: O(n)** — Each index is processed once.
- **Space Complexity: O(n)** — The result sequence stores the transformed string.

This approach is useful for understanding the transformation as a per-index operation. It does not improve the asymptotic complexity over the first two approaches.

---

# Approach Comparison

| Feature | Approach 1: Direct Modification | Approach 2: Build Result | Approach 3: Functional Mapping |
|---|---|---|---|
| Main technique | Modify digit positions | Construct output | Map each index |
| Traversal | Odd indices only | All indices | All indices |
| Time Complexity | O(n) | O(n) | O(n) |
| Extra Space | Language-dependent | O(n) | O(n) |
| Uses character arithmetic | Yes | Yes | Yes |
| Changes a mutable representation | Yes | No | No |
| Best use | Concise implementation | Clear construction logic | Understanding index mapping |

## Which Approach Should We Choose?

### Choose Approach 1 when:

- You want a short and direct solution.
- You want to process only digit positions.
- You are comfortable using a mutable character array or string.

### Choose Approach 2 when:

- You want to construct a separate result.
- You prefer explicit character-by-character processing.
- You want to avoid modifying the input representation.

### Choose Approach 3 when:

- You want to express the transformation as an index-based mapping.
- You are practicing string traversal and conditional transformations.

**Recommended:** Approach 1 is the simplest and most direct solution for this problem.

---

## Visual Walkthrough

Consider:

```text
s = "a1b2c3"
```

### Original String

```text
Index:      0 1 2 3 4 5
Character:  a 1 b 2 c 3
```

### Identify Digit Positions

```text
a [1] b [2] c [3]
```

### Apply the Shift

```text
a + 1 = b
b + 2 = d
c + 3 = f
```

### Replace the Digits

```text
Original: a 1 b 2 c 3
Updated:  a b b d c f
```

### Final String

```text
"abbdcf"
```

---

## Correctness Proof

We prove that Approach 1 returns the required transformed string.

### Loop Invariant

Before processing an odd index `i`:

- Every digit position before `i` has already been replaced with its required shifted character.
- Every original letter before `i` remains unchanged.
- All positions at or after `i` still contain their original characters.

### Initialization

The first digit position is index `1`.

Before the first iteration, no digit has been processed.

The first character at index `0` is a letter and must remain unchanged.

Therefore, the invariant holds before the first iteration.

### Maintenance

Assume the invariant holds before processing an odd index `i`.

The current character `chars[i]` is a digit.

The algorithm calculates:

```text
shift = chars[i] - '0'
```

It then replaces the digit with:

```text
chars[i - 1] + shift
```

By the problem's constraints, `chars[i - 1]` is the original preceding letter.

The algorithm therefore writes exactly the required replacement character.

No earlier position is modified.

The invariant continues to hold for the next odd index.

### Termination

The loop processes every odd index that contains a digit.

When the loop terminates:

- Every digit has been replaced.
- Every original letter remains unchanged.
- No character has been inserted or removed.

Thus, the returned string is exactly the required transformed string.

---

## Edge Cases

### 1. Single Character

**Input:**

```text
s = "a"
```

There are no digits to replace.

**Output:**

```text
"a"
```

### 2. Zero Shift

**Input:**

```text
s = "a0"
```

The digit is zero.

```text
a + 0 = a
```

**Output:**

```text
"aa"
```

### 3. Shift by One

**Input:**

```text
s = "a1"
```

```text
a + 1 = b
```

**Output:**

```text
"ab"
```

### 4. Shift by Nine

**Input:**

```text
s = "a9"
```

```text
a + 9 = j
```

**Output:**

```text
"aj"
```

### 5. Multiple Consecutive Pairs

**Input:**

```text
s = "a1b2c3"
```

**Output:**

```text
"abbdcf"
```

### 6. No Digits

**Input:**

```text
s = "a"
```

**Output:**

```text
"a"
```

### 7. Multiple Zero Digits

**Input:**

```text
s = "a0b0c0"
```

**Output:**

```text
"aabbcc"
```

### 8. Larger Valid Shifts

**Input:**

```text
s = "a9b9c9"
```

**Output:**

```text
"ajbkcl"
```

Each digit shifts only its immediately preceding letter.

---

## Test Cases

| Test | Input | Expected Output | Purpose |
|---:|---|---|---|
| 1 | `"a1c1e1"` | `"abcdef"` | Basic transformation |
| 2 | `"a1b2c3d4e"` | `"abbdcfdhe"` | Multiple different shifts |
| 3 | `"a"` | `"a"` | Minimum length |
| 4 | `"a0"` | `"aa"` | Zero shift |
| 5 | `"a1"` | `"ab"` | Minimum positive shift |
| 6 | `"a9"` | `"aj"` | Maximum digit shift |
| 7 | `"a0b0c0"` | `"aabbcc"` | Repeated zero shifts |
| 8 | `"a9b9c9"` | `"ajbkcl"` | Repeated maximum shifts |
| 9 | `"z0"` | `"zz"` | Zero shift after `z` |
| 10 | `"x1y2z3"` | `"xyyazc"` | Mixed shifts |

### Test Case Notes

- A zero shift produces the same letter in the replacement position.
- The largest digit is `9`.
- The problem guarantees valid preceding letters.
- The string length remains unchanged for every test case.

---

## Common Mistakes

### Mistake 1: Using the Digit Character Directly

Incorrect:

```java
chars[i] = (char) (chars[i - 1] + chars[i]);
```

The digit is a character code, not its numeric value.

Correct:

```java
int shift = chars[i] - '0';
chars[i] = (char) (chars[i - 1] + shift);
```

### Mistake 2: Shifting the Wrong Character

Incorrect:

```java
chars[i] = (char) (chars[i] + shift);
```

The current position contains the digit.

We must shift the previous character.

Correct:

```java
chars[i] = (char) (chars[i - 1] + shift);
```

### Mistake 3: Starting at Index Zero

Incorrect:

```java
for (int i = 0; i < chars.length; i += 2)
```

Index zero contains a letter and should not be transformed.

Correct:

```java
for (int i = 1; i < chars.length; i += 2)
```

### Mistake 4: Incrementing by One in the Direct Approach

A loop that increments by one can still be correct if it checks each character's type, but it performs unnecessary checks on letters.

For the given alternating structure, we can move by two:

```java
i += 2
```

### Mistake 5: Forgetting to Convert Back to a String

In Java:

```java
return new String(chars);
```

In Python:

```python
return ''.join(chars)
```

### Mistake 6: Using the Wrong Previous Character in Result Construction

When building the result, use the last character already appended.

Java:

```java
char previous = result.charAt(result.length() - 1);
```

C++:

```cpp
char previous = result.back();
```

Python:

```python
previous = result[-1]
```

### Mistake 7: Treating the Digit as a Character Shift

The digit must be interpreted numerically.

For example:

```text
'4' - '0' = 4
```

It is not the character code of `'4'` that should be added to the previous letter.

---

## Why the Greedy Choice Works

At each digit position, the problem specifies exactly which previous character must be shifted and by how much.

There is no choice to optimize and no dependency on future positions.

The correct replacement can be determined immediately when the digit is encountered.

Therefore, processing each digit as soon as it is reached is sufficient.

This is a straightforward simulation problem rather than a complex optimization problem.

---

## Interview Explanation

A concise interview explanation:

> The input starts with a letter and alternates between letters and digits. Every digit tells us how far to shift the character immediately before it. I convert the string into a mutable character array and iterate over odd indices only. At each index, I convert the digit to an integer by subtracting `'0'`, add that value to the previous character, and replace the digit. Finally, I return the modified string. The algorithm takes O(n) time because we process each digit once. In Java and Python, the mutable representation takes O(n) space; in C++, the local string can be updated directly.

### Short Version

1. Convert the string into a mutable representation.
2. Visit odd indices.
3. Convert each digit into an integer.
4. Shift the previous character.
5. Return the modified string.

### Complexity to State in an Interview

```text
Time Complexity:  O(n)
Space Complexity: O(n) in Java and Python
                   O(1) auxiliary beyond the mutable string in C++
```

---

## Follow-Up Questions

### 1. Why do we subtract `'0'` from a digit?

Because a digit stored in a string is a character. Subtracting the character code of `'0'` converts it to its numeric value.

### 2. Why does adding an integer to a character work?

Lowercase English letters have consecutive character codes. Adding a small integer moves forward by that many character positions.

### 3. Why do we start from index 1?

The first character is guaranteed to be a letter. The first digit is at index `1`.

### 4. Why can we increment the index by two?

The input alternates between letters and digits, starting with a letter. Therefore, all digit positions are odd.

### 5. Can we solve the problem without a character array?

Yes. We can build the result using `StringBuilder` in Java, a new string in C++, or a list in Python.

### 6. Which approach is more space-efficient?

The direct-modification approach avoids a separate result builder. In Java and Python, however, a mutable array/list is still required. C++ can update its local string directly.

### 7. Does the string length change?

No. Every digit is replaced by exactly one character.

### 8. Do we need a hash map?

No. Each digit has a known preceding character, so direct indexing is sufficient.

### 9. Do we need sorting?

No. The order of characters is already fixed and must be preserved.

### 10. Is this a dynamic programming problem?

No. Every replacement is independent and can be calculated directly from the input.

---

## Related Concepts

### 1. String Traversal

Visiting each character of a string in a defined order.

### 2. Character Arithmetic

Using numeric character codes to shift letters.

### 3. ASCII Character Conversion

Converting digit characters into numeric values and letters into character codes.

### 4. Mutable and Immutable Strings

Understanding why Java and Python need a mutable intermediate representation for direct modification.

### 5. Simulation

Following the operation described in the problem statement exactly.

### 6. Two-Step Index Traversal

Using an index increment of two when the input has an alternating pattern.

---

## Final Complexity Summary

Let `n` be the length of the input string.

| Approach | Java Time | Java Space | C++ Time | C++ Auxiliary Space | Python Time | Python Space |
|---|---:|---:|---:|---:|---:|---:|
| Direct Modification | O(n) | O(n) | O(n) | O(1) beyond mutable string | O(n) | O(n) |
| Build Result | O(n) | O(n) | O(n) | O(n) | O(n) | O(n) |
| Functional Mapping | O(n) | O(n) | - | - | O(n) | O(n) |

The functional mapping version is shown in Python because it expresses the index-based transformation clearly. It has the same asymptotic complexity as the other approaches.

---

## Recommended Solution

**Approach 1: Direct Character Array Modification**

Why this approach?

- It directly follows the problem statement.
- It visits only digit positions.
- It uses simple character arithmetic.
- It does not require a hash map or another complex data structure.
- It runs in linear time.

### Recommended Java Code

```java
class Solution {

    // Approach-1 (Direct Character Array Modification)
    // T.C: O(n)
    // S.C: O(n)

    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            int shift = chars[i] - '0';

            chars[i] = (char) (chars[i - 1] + shift);
        }

        return new String(chars);
    }
}
```

### Recommended C++ Code

```cpp
class Solution {
public:

    // Approach-1 (Direct String Modification)
    // T.C: O(n)
    // S.C: O(1) auxiliary space beyond the mutable string

    string replaceDigits(string s) {
        for (int i = 1; i < (int)s.size(); i += 2) {
            int shift = s[i] - '0';

            s[i] = s[i - 1] + shift;
        }

        return s;
    }
};
```

### Recommended Python Code

```python
class Solution:

    # Approach-1 (Direct Character List Modification)
    # T.C: O(n)
    # S.C: O(n)

    def replaceDigits(self, s: str) -> str:
        chars = list(s)

        for i in range(1, len(chars), 2):
            shift = int(chars[i])

            chars[i] = chr(ord(chars[i - 1]) + shift)

        return ''.join(chars)
```

---

## Key Takeaways

- The problem is a simple string simulation.
- A digit represents the number of positions to shift the previous character.
- Subtracting `'0'` converts a digit character into an integer in Java and C++.
- Python provides `int()` for digit conversion.
- Character arithmetic makes alphabet shifting straightforward.
- The alternating input structure lets us visit only odd indices.
- A single traversal is sufficient.
- The optimal time complexity is **O(n)**.
- No sorting, hashing, recursion, or dynamic programming is required.

---

## Final Verdict

<details>
<summary>Best approach and complexity</summary>

**Approach:** Direct Character Array/String Modification

**Time Complexity:**

\[
\boxed{O(n)}
\]

**Auxiliary Space:**

- Java: O(n)
- C++: O(1) beyond the mutable string
- Python: O(n)

**Core Technique:** String Traversal + Character Arithmetic

</details>

**Problem:** [1844. Replace All Digits with Characters](https://leetcode.com/problems/replace-all-digits-with-characters/)
