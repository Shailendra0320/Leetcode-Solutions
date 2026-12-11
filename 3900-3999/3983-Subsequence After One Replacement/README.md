# [3983. Subsequence After One Replacement](https://leetcode.com/problems/subsequence-after-one-replacement/)

![LeetCode](https://img.shields.io/badge/LeetCode-3983-orange?logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)
![Topics](https://img.shields.io/badge/Topics-String%20%7C%20Greedy%20%7C%20Two%20Pointers-blue)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## 1. Problem Statement

You are given two strings, `s` and `t`, consisting of lowercase English letters.

You may choose **at most one index in `s`** and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

A subsequence is formed by deleting zero or more characters from a string without changing the relative order of the remaining characters.

**Important:** We modify `s`, not `t`. The resulting string must have the same length as the original `s`.

---

## 2. Examples

### Example 1

```text
Input: s = "cat", t = "chat"
Output: true

Explanation:
Replace s[1] from 'a' to 'h'.
The resulting string is "cht".
"cht" is a subsequence of "chat".
```

### Example 2

```text
Input: s = "plane", t = "apple"
Output: false

Explanation:
Even after replacing one character in s, it is
impossible to match all characters in order in t.
```

Source: [LeetCode 3983 — Subsequence After One Replacement](https://leetcode.com/problems/subsequence-after-one-replacement/).

---

## 3. Constraints

```text
1 <= s.length, t.length <= 10^5
s and t consist only of lowercase English letters.
```

---

## 4. Understanding the Problem

We need to check whether all characters of `s` can be matched in `t` in the same relative order.

We are allowed to change one character of `s`, if necessary.

This means:

- We may match every character exactly, without using the replacement.
- Or, we may match all but one character exactly and use one character of `t` to match the replaced position.
- We cannot change the order of characters.
- We cannot insert or delete characters from `s`.
- Characters in `t` that are not used in the subsequence can be skipped.

### Example intuition

```text
s = "cat"
t = "chat"
```

We can change `s` from `"cat"` to `"cht"`:

```text
s:  c  h  t
t:  c  h  a  t
    |  |     |
    c  h     t
```

The characters `c`, `h`, and `t` appear in `t` in the required order.

Therefore, the answer is `true`.

---

## 5. Key Observations

1. If `s` is already a subsequence of `t`, the answer is immediately `true`.
2. If `s.length() > t.length()`, the answer must be `false`.
3. Exactly one position of `s` may be replaced, but the replacement is optional.
4. For a chosen replacement index `i`, all characters before `i` must match in the left part of `t`.
5. All characters after `i` must match in the right part of `t`.
6. At least one unused position must remain between those two matched portions to represent the replaced character.
7. Greedily matching a prefix as early as possible and a suffix as late as possible maximizes the available gap.

---

## 6. Approach 1 — Brute Force (Try Every Replacement)

### Intuition

Try every index of `s` as the position to replace.

For each index:

1. Temporarily replace its character with each lowercase letter.
2. Check whether the modified string is a subsequence of `t`.
3. If any candidate works, return `true`.
4. Restore the original character before trying the next index.

We should first check whether `s` is already a subsequence of `t`, because replacement is optional.

### Pseudocode

```text
function canMakeSubsequence(s, t):
    if s is already a subsequence of t:
        return true

    if length(s) > length(t):
        return false

    for i from 0 to length(s) - 1:
        original = s[i]

        for ch from 'a' to 'z':
            if ch == original:
                continue

            replace s[i] with ch

            if s is a subsequence of t:
                return true

        restore s[i] = original

    return false
```

### Subsequence Check

```text
function isSubsequence(s, t):
    i = 0

    for j from 0 to length(t) - 1:
        if i < length(s) and s[i] == t[j]:
            i++

    return i == length(s)
```

### Complexity Analysis

Let `N = s.length()` and `M = t.length()`.

| Metric | Complexity |
|---|---|
| Time | `O(26 * N * M)` |
| Auxiliary Space | `O(N)` if a mutable copy of `s` is used; `O(1)` extra for the scan itself |

This approach is useful for understanding the choices, but it is too slow for strings of length up to `10^5`.

---

## 7. Approach 2 — Prefix and Suffix Greedy Matching (Optimal)

<badge color="success">Recommended</badge>

### Intuition

Instead of trying every possible replacement character, observe that the replacement can be **any lowercase letter**.

Therefore, we do not need to determine which letter to replace with. We only need to determine whether there is an available position in `t` for that character.

For every possible replacement index `i` in `s`:

- Match `s[0 ... i-1]` as early as possible in `t`.
- Match `s[i+1 ... N-1]` as late as possible in `t`.
- Check whether at least one position of `t` is left between these two matches.

We precompute these matches using two arrays.

### Step 1 — Prefix Array

Define:

```text
prefix[i] = earliest index in t where s[i] can be matched
             after matching s[0 ... i-1].
```

Build it by scanning both strings from left to right.

For every `s[i]`, find the earliest matching character in `t` after the previous prefix match.

If a character cannot be matched, store `-1`.

### Step 2 — Suffix Array

Define:

```text
suffix[i] = latest index in t where s[i] can be matched
             before matching s[i+1 ... N-1].
```

Build it by scanning both strings from right to left.

For every `s[i]`, find the latest matching character in `t` before the next suffix match.

If a character cannot be matched, store `-1`.

### Step 3 — Try Every Replacement Position

Suppose we replace `s[i]`.

The left portion of `s` must fit before the replacement position, and the right portion must fit after it.

Define:

```text
left  = prefix[i - 1]   (or -1 when i == 0)
right = suffix[i + 1]   (or M when i == N - 1)
```

A valid position for the replaced character exists exactly when:

```text
right - left > 1
```

Why?

The indices strictly between `left` and `right` are:

```text
left + 1, left + 2, ..., right - 1
```

At least one such index must exist.

If the condition is true, we can use any character at one of those positions as the replacement character.

### Algorithm

1. Let `N = s.length()` and `M = t.length()`.
2. If `N > M`, return `false`.
3. Build `prefix` by greedily matching `s` from left to right in `t`.
4. Build `suffix` by greedily matching `s` from right to left in `t`.
5. If the complete string is already matched, return `true`.
6. For each possible replacement index `i`:
   - Ensure the prefix before `i` can be matched.
   - Ensure the suffix after `i` can be matched.
   - Calculate the nearest available boundaries.
   - If `right - left > 1`, return `true`.
7. If no replacement position works, return `false`.

---

## 8. Java Solution — Prefix and Suffix

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Step 1: Earliest positions for matching prefixes.
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                prefix[i] = -1;
            } else {
                prefix[i] = j;
                j++;
            }
        }

        // Step 2: Latest positions for matching suffixes.
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                suffix[i] = -1;
            } else {
                suffix[i] = j;
                j--;
            }
        }

        // Step 3: Check whether s is already a subsequence.
        if (prefix[n - 1] != -1) {
            return true;
        }

        // Step 4: Try every index as the replacement position.
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            // Both remaining portions must be matchable.
            if (i > 0 && left == -1) {
                continue;
            }

            if (i < n - 1 && right == -1) {
                continue;
            }

            // At least one position must remain for replacement.
            if (right - left > 1) {
                return true;
            }
        }

        return false;
    }
}
```

### Complexity Analysis

| Metric | Complexity | Explanation |
|---|---|---|
| Time | `O(N + M)` | One forward scan, one backward scan, and one scan over replacement positions. |
| Auxiliary Space | `O(N)` | Two arrays of size `N`. |

---

## 9. C++ Solution — Prefix and Suffix

```cpp
class Solution {
public:
    bool canMakeSubsequence(string s, string t) {
        int n = s.size();
        int m = t.size();

        if (n > m) {
            return false;
        }

        vector<int> prefix(n, -1);
        vector<int> suffix(n, -1);

        // Step 1: Earliest positions for matching prefixes.
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s[i] != t[j]) {
                j++;
            }

            if (j < m) {
                prefix[i] = j;
                j++;
            }
        }

        // Step 2: Latest positions for matching suffixes.
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s[i] != t[j]) {
                j--;
            }

            if (j >= 0) {
                suffix[i] = j;
                j--;
            }
        }

        // Step 3: Already a subsequence.
        if (prefix[n - 1] != -1) {
            return true;
        }

        // Step 4: Try every replacement position.
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            if (i > 0 && left == -1) {
                continue;
            }

            if (i < n - 1 && right == -1) {
                continue;
            }

            if (right - left > 1) {
                return true;
            }
        }

        return false;
    }
};
```

### Complexity Analysis

| Metric | Complexity |
|---|---|
| Time | `O(N + M)` |
| Auxiliary Space | `O(N)` |

---

## 10. Python Solution — Prefix and Suffix

```python
class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        n = len(s)
        m = len(t)

        if n > m:
            return False

        prefix = [-1] * n
        suffix = [-1] * n

        # Step 1: Earliest positions for matching prefixes.
        j = 0

        for i in range(n):
            while j < m and s[i] != t[j]:
                j += 1

            if j < m:
                prefix[i] = j
                j += 1

        # Step 2: Latest positions for matching suffixes.
        j = m - 1

        for i in range(n - 1, -1, -1):
            while j >= 0 and s[i] != t[j]:
                j -= 1

            if j >= 0:
                suffix[i] = j
                j -= 1

        # Step 3: Already a subsequence.
        if prefix[n - 1] != -1:
            return True

        # Step 4: Try every replacement position.
        for i in range(n):
            left = -1 if i == 0 else prefix[i - 1]
            right = m if i == n - 1 else suffix[i + 1]

            if i > 0 and left == -1:
                continue

            if i < n - 1 and right == -1:
                continue

            if right - left > 1:
                return True

        return False
```

### Complexity Analysis

| Metric | Complexity |
|---|---|
| Time | `O(N + M)` |
| Auxiliary Space | `O(N)` |

---

## 11. Dry Run — Example 1

```text
s = "cat"
t = "chat"
```

Indices:

```text
s:  c  a  t
   0  1  2

t:  c  h  a  t
   0  1  2  3
```

### Prefix Matching

Match `s` from the beginning of `t`:

| Character in `s` | Matched index in `t` |
|---|---:|
| `c` | 0 |
| `a` | 2 |
| `t` | 3 |

```text
prefix = [0, 2, 3]
```

The original `s` is already a subsequence in this example, so the algorithm returns `true` immediately.

The replacement is not required because the operation is optional.

### Replacement Interpretation

If we choose to replace index `1`, the prefix before it is `c` at index `0`, and the suffix after it is `t` at index `3`.

```text
left  = 0
right = 3

right - left = 3 > 1
```

There are available positions between the two matches, so a replacement can also be accommodated.

---

## 12. Dry Run — Replacement Is Necessary

```text
s = "abc"
t = "axc"
```

We can replace `s[1] = 'b'` with `'x'`, producing `"axc"`.

Prefix and suffix matching:

```text
prefix = [0, -1, 2]
suffix = [0, -1, 2]
```

Try replacing index `1`:

```text
left  = prefix[0] = 0
right = suffix[2] = 2

right - left = 2 > 1
```

Index `1` in `t` is available for the replaced character.

Therefore, return `true`.

---

## 13. Dry Run — No Valid Replacement

```text
s = "plane"
t = "apple"
```

The characters cannot be matched in the required order even after allowing one replacement.

The prefix and suffix matches cannot leave a valid position for a single replacement while preserving the order of all remaining characters.

Therefore, return `false`.

---

## 14. Why the Greedy Prefix and Suffix Strategy Works

For a fixed replacement position `i`, we need to match two independent parts:

```text
Left part:  s[0 ... i-1]
Right part: s[i+1 ... N-1]
```

The left part should finish as early as possible. Greedy left-to-right matching gives exactly that earliest finishing position.

The right part should start as late as possible. Greedy right-to-left matching gives exactly that latest starting position.

These choices maximize the gap available for the replaced character.

If even the maximum possible gap contains no position, no other matching arrangement can make that replacement position work.

If the gap contains at least one position, we can select any character at that position as the replacement value.

Trying every index `i` covers every possible location of the one replacement.

Thus, the algorithm returns `true` if and only if a valid replacement position exists, or the original string is already a subsequence.

---

## 15. Edge Cases

| Case | Expected Result | Reason |
|---|---|---|
| `s` is already a subsequence of `t` | `true` | Replacement is optional. |
| `s.length() > t.length()` | `false` | There are not enough positions. |
| `s.length() == 1` | `true` | Any one character can be matched by replacing it with a character from non-empty `t`. |
| Replacement needed at index `0` | Depends on suffix and available earlier position | The suffix must fit after one available position. |
| Replacement needed at last index | Depends on prefix and available later position | The prefix must fit before one available position. |
| Replacement needed in the middle | Depends on the gap between prefix and suffix | At least one unused position must remain. |
| No replacement can fix the ordering | `false` | Relative order cannot be changed. |

---

## 16. Common Mistakes

1. **Changing `t` instead of `s`:** The problem allows replacement only at an index in `s`.
2. **Assuming the first mismatch must be replaced:** It may be better to skip a position in `t` and match the character later.
3. **Ignoring subsequence order:** Matching all characters is not enough; their order must be preserved.
4. **Forgetting the optional nature of replacement:** If `s` is already a subsequence, return `true`.
5. **Checking only the prefix:** The suffix after the replacement position must also be matchable.
6. **Checking only the suffix:** The prefix before the replacement position must also be matchable.
7. **Using `right - left >= 1`:** This is insufficient. We need `right - left > 1` so at least one index lies strictly between the boundaries.
8. **Using an `O(N × M)` DP solution:** With both strings up to `10^5`, this is too slow.

---

## 17. Approach Comparison

| Approach | Time Complexity | Space Complexity | Suitable? |
|---|---:|---:|---|
| Brute Force: Try Every Replacement | `O(26 × N × M)` | `O(N)` with a mutable copy | No, too slow |
| Prefix + Suffix Greedy | `O(N + M)` | `O(N)` | Yes, optimal |

---

## 18. Interview Explanation

“We need to determine whether `s` can become a subsequence of `t` after changing at most one character in `s`. Since the replacement can be any lowercase letter, we do not need to try all 26 possibilities. Instead, I precompute the earliest positions where each prefix of `s` can be matched in `t`, and the latest positions where each suffix can be matched. Then I try each index as the replacement position. The prefix must fit before that position, the suffix must fit after it, and at least one unused position must remain between them. This gives linear time and O(N) extra space.”

---

## 19. Final Takeaways

- The problem is a subsequence matching problem with one optional replacement.
- The replacement character itself does not matter; only the available position matters.
- Prefix matching from the left gives the earliest possible boundary.
- Suffix matching from the right gives the latest possible boundary.
- A valid replacement position exists when `right - left > 1`.
- The optimal solution runs in `O(N + M)` time and uses `O(N)` auxiliary space.

---

## 20. References

- [LeetCode 3983 — Subsequence After One Replacement](https://leetcode.com/problems/subsequence-after-one-replacement/)
- [Two Pointers](https://leetcode.com/tag/two-pointers/)
- [Greedy](https://leetcode.com/tag/greedy/)
- [String](https://leetcode.com/tag/string/)

---

**Recommended Approach:** Prefix and Suffix Greedy Matching.
