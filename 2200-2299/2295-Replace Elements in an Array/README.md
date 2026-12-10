# [2295. Replace Elements in an Array](https://leetcode.com/problems/replace-elements-in-an-array/)

![LeetCode](https://img.shields.io/badge/LeetCode-2295-orange?logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)
![Topics](https://img.shields.io/badge/Topics-Array%20%7C%20Hash%20Table-blue)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Table of Contents

- [Problem Statement](#problem-statement)
- [Examples](#examples)
- [Constraints](#constraints)
- [Understanding the Problem](#understanding-the-problem)
- [Key Observations](#key-observations)
- [Approach 1: Direct Simulation](#approach-1-direct-simulation)
- [Approach 2: Hash Map of Value to Index](#approach-2-hash-map-of-value-to-index)
- [Approach 3: Maintain the Array and Update the Map](#approach-3-maintain-the-array-and-update-the-map)
- [Dry Run](#dry-run)
- [Correctness Proof](#correctness-proof)
- [Complexity Comparison](#complexity-comparison)
- [Java Solutions](#java-solutions)
- [C++ Solutions](#c-solutions)
- [Python Solutions](#python-solutions)
- [Edge Cases](#edge-cases)
- [Common Mistakes](#common-mistakes)
- [Interview Explanation](#interview-explanation)
- [Key Takeaways](#key-takeaways)

---

## Problem Statement

You are given an integer array `nums` that contains **distinct** values and a 2D integer array `operations`.

Each `operations[i] = [oldValue, newValue]` means that every occurrence of `oldValue` in `nums` must be replaced with `newValue`.

Apply all operations in the given order and return the resulting array.

The replacement from one operation affects the array used by the next operation. Therefore, the order of operations must be preserved.

### Important Details

- All values in `nums` are distinct.
- Each operation refers to a value that is currently present in the array.
- The replacement value is not already present in the array when that operation is applied.
- The array length and the positions of its elements do not change.
- Only the values at particular positions are updated.

---

## Examples

### Example 1

**Input:**

```text
nums = [1,2,4,6]
operations = [[1,3],[4,7],[6,1]]
```

**Output:**

```text
[3,2,7,1]
```

**Explanation:**

| Operation | Array after operation |
|---|---|
| Initial array | `[1, 2, 4, 6]` |
| Replace `1` with `3` | `[3, 2, 4, 6]` |
| Replace `4` with `7` | `[3, 2, 7, 6]` |
| Replace `6` with `1` | `[3, 2, 7, 1]` |

The final array is `[3,2,7,1]`.

### Example 2

**Input:**

```text
nums = [1,2]
operations = [[1,3],[2,1],[3,2]]
```

**Output:**

```text
[2,1]
```

**Explanation:**

| Operation | Array after operation |
|---|---|
| Initial array | `[1, 2]` |
| Replace `1` with `3` | `[3, 2]` |
| Replace `2` with `1` | `[3, 1]` |
| Replace `3` with `2` | `[2, 1]` |

Notice that the value `1` is introduced by the second operation and is then a valid replacement target only if a later operation names it.

---

## Constraints

```text
1 <= nums.length <= 10^5
1 <= operations.length <= 10^5
nums[i], operations[i][0], operations[i][1] are positive integers.
All values in nums are distinct.
The values in operations are valid according to the problem's replacement rules.
```

---

## Understanding the Problem

The key is to understand that operations are **sequential updates**, not independent replacements against the original array.

For example:

```text
nums = [5, 8, 12]
operations = [[5, 20], [20, 30]]
```

The first operation changes `5` to `20`:

```text
[20, 8, 12]
```

The second operation must find the newly created value `20`, so the result becomes:

```text
[30, 8, 12]
```

A solution that searches only the original array for every `oldValue` will fail on this kind of chain.

---

## Key Observations

1. **Distinct values simplify the problem.** Each value appears at exactly one index.
2. **Positions never change.** We only need to know where a value currently exists.
3. **Operations are ordered.** The lookup structure must represent the current state after every update.
4. **A hash map is a natural fit.** Store `value -> index` so that the current position of any value can be found in average constant time.
5. **The array can be updated directly.** Once the index of `oldValue` is known, assign `newValue` at that index.
6. **Update the map after every replacement.** Remove the old key and insert the new key.

---

## Approach 1: Direct Simulation

### Intuition

For every operation `[oldValue, newValue]`, scan the entire array to find `oldValue`. Once found, replace it with `newValue`.

Because the array contains distinct values, there is at most one matching position.

### Algorithm

1. Iterate through the operations in their given order.
2. For each operation, extract `oldValue` and `newValue`.
3. Scan `nums` from left to right.
4. When `nums[i] == oldValue`, set `nums[i] = newValue`.
5. Continue with the next operation.
6. Return the modified array.

### Pseudocode

```text
for each [oldValue, newValue] in operations:
    for i from 0 to nums.length - 1:
        if nums[i] == oldValue:
            nums[i] = newValue
            break

return nums
```

### Complexity Analysis

Let:

- `N` = number of elements in `nums`.
- `M` = number of operations.

| Complexity | Cost | Reason |
|---|---:|---|
| Time | `O(N * M)` | Each operation may scan the whole array. |
| Auxiliary space | `O(1)` | The array is modified in place. |

This approach is easy to understand but is too slow for the maximum constraints.

---

## Approach 2: Hash Map of Value to Index

### Intuition

Instead of searching the array for every operation, build a hash map that stores the current index of each value.

For example:

```text
nums = [1, 2, 4, 6]

valueToIndex:
1 -> 0
2 -> 1
4 -> 2
6 -> 3
```

For an operation `[oldValue, newValue]`:

1. Find the index of `oldValue` using the map.
2. Replace the value at that index in `nums`.
3. Remove `oldValue` from the map.
4. Add `newValue` with the same index.

This makes each operation average `O(1)`.

### Algorithm

1. Create an empty hash map `valueToIndex`.
2. Traverse `nums` and store `nums[i] -> i`.
3. Process every operation in order:
   - Read `oldValue` and `newValue`.
   - Get `index = valueToIndex[oldValue]`.
   - Set `nums[index] = newValue`.
   - Remove `oldValue` from the map.
   - Store `valueToIndex[newValue] = index`.
4. Return `nums`.

### Pseudocode

```text
valueToIndex = empty hash map

for i from 0 to nums.length - 1:
    valueToIndex[nums[i]] = i

for each [oldValue, newValue] in operations:
    index = valueToIndex[oldValue]

    nums[index] = newValue

    remove oldValue from valueToIndex
    valueToIndex[newValue] = index

return nums
```

### Complexity Analysis

| Complexity | Cost | Reason |
|---|---:|---|
| Time | `O(N + M)` average | Build the map in `O(N)` and process each operation in average `O(1)`. |
| Auxiliary space | `O(N)` | The map stores one entry for each current array element. |

Hash-map operations are average `O(1)`; in the theoretical worst case, a hash table operation can take longer.

---

## Approach 3: Maintain the Array and Update the Map

This is the same optimized strategy expressed as a compact implementation. The important invariant is that the map always describes the **current** array, not the original one.

### Invariant

At the beginning and after every operation:

```text
valueToIndex[nums[i]] == i
```

for every index `i`.

When replacing a value:

```text
oldValue -> index
```

becomes:

```text
newValue -> index
```

The index itself never changes.

### Why This Is Efficient

A direct search repeatedly rediscovers the position of a value. The map remembers that position.

The array and map are updated together, so later operations can immediately find values introduced by earlier operations.

---

## Dry Run

Consider:

```text
nums = [1, 2, 4, 6]

operations = [
    [1, 3],
    [4, 7],
    [6, 1]
]
```

### Initial Map

| Value | Index |
|---:|---:|
| 1 | 0 |
| 2 | 1 |
| 4 | 2 |
| 6 | 3 |

### Operation 1: `[1, 3]`

- Look up `1` → index `0`.
- Update `nums[0] = 3`.
- Remove key `1`.
- Add key `3` with index `0`.

```text
nums = [3, 2, 4, 6]
```

### Operation 2: `[4, 7]`

- Look up `4` → index `2`.
- Update `nums[2] = 7`.
- Remove key `4`.
- Add key `7` with index `2`.

```text
nums = [3, 2, 7, 6]
```

### Operation 3: `[6, 1]`

- Look up `6` → index `3`.
- Update `nums[3] = 1`.
- Remove key `6`.
- Add key `1` with index `3`.

```text
nums = [3, 2, 7, 1]
```

### Final Result

```text
[3, 2, 7, 1]
```

---

## Visual Workflow

```mermaid
flowchart TD
    A([Start]) --> B[Read nums and operations]
    B --> C[Build value-to-index hash map]
    C --> D{More operations?}
    D -- No --> H[Return updated nums]
    D -- Yes --> E[Read oldValue and newValue]
    E --> F[Find oldValue index in map]
    F --> G[Update nums at that index]
    G --> I[Remove oldValue and insert newValue with same index]
    I --> D
    H --> J([End])
```

---

## Correctness Proof

We prove that the hash-map approach returns the array obtained by applying every operation in order.

### Initialization

Initially, the algorithm inserts every array value into the map with its corresponding index.

Since all values in `nums` are distinct, every value has exactly one index. Therefore, the map correctly represents the initial array.

### Maintenance

Assume the map correctly represents the array before an operation `[oldValue, newValue]`.

By the problem constraints, `oldValue` is present in the current array. The map therefore contains its correct index `i`.

The algorithm:

1. Replaces `nums[i]` with `newValue`.
2. Removes the old mapping for `oldValue`.
3. Adds the mapping `newValue -> i`.

All other array positions and map entries remain unchanged. Thus, the map correctly represents the updated array.

### Termination

By initialization and maintenance, the map correctly represents the array after every processed operation.

Since operations are processed in their original order, the final array is exactly the result of applying all operations sequentially.

Therefore, the algorithm is correct.

---

## Complexity Comparison

Let `N = nums.length` and `M = operations.length`.

| Approach | Time Complexity | Auxiliary Space | Suitable for Constraints? |
|---|---|---|---|
| Direct Simulation | `O(N * M)` | `O(1)` | No |
| Hash Map: Value to Index | `O(N + M)` average | `O(N)` | Yes |
| In-place Array + Map Updates | `O(N + M)` average | `O(N)` | Yes |

### Recommended Approach

**Approach 2 — Hash Map of Value to Index**

It processes each operation in average constant time after a single pass over the array. It is the best practical approach for the given constraints.

---

## Java Solutions

### Approach 1 — Direct Simulation

```java
class Solution {
    // Approach-1 (Direct Simulation)
    // T.C: O(N * M)
    // S.C: O(1)

    public int[] arrayChange(int[] nums, int[][] operations) {
        for (int[] op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == oldValue) {
                    nums[i] = newValue;
                    break;
                }
            }
        }

        return nums;
    }
}
```

### Approach 2 — Hash Map of Value to Index

```java
import java.util.*;

class Solution {
    // Approach-2 (Hash Map: Value to Index)
    // T.C: O(N + M) average
    // S.C: O(N)

    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valueToIndex = new HashMap<>();

        // Store each value with its index.
        for (int i = 0; i < nums.length; i++) {
            valueToIndex.put(nums[i], i);
        }

        // Apply operations in order.
        for (int[] op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            int index = valueToIndex.get(oldValue);

            nums[index] = newValue;

            valueToIndex.remove(oldValue);
            valueToIndex.put(newValue, index);
        }

        return nums;
    }
}
```

---

## C++ Solutions

### Approach 1 — Direct Simulation

```cpp
class Solution {
public:
    // Approach-1 (Direct Simulation)
    // T.C: O(N * M)
    // S.C: O(1)

    vector<int> arrayChange(
        vector<int>& nums,
        vector<vector<int>>& operations
    ) {
        for (auto& op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            for (int i = 0; i < nums.size(); i++) {
                if (nums[i] == oldValue) {
                    nums[i] = newValue;
                    break;
                }
            }
        }

        return nums;
    }
};
```

### Approach 2 — Hash Map of Value to Index

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    // Approach-2 (Hash Map: Value to Index)
    // T.C: O(N + M) average
    // S.C: O(N)

    vector<int> arrayChange(
        vector<int>& nums,
        vector<vector<int>>& operations
    ) {
        unordered_map<int, int> valueToIndex;

        // Store each value with its index.
        for (int i = 0; i < nums.size(); i++) {
            valueToIndex[nums[i]] = i;
        }

        // Apply operations in order.
        for (auto& op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            int index = valueToIndex[oldValue];

            nums[index] = newValue;

            valueToIndex.erase(oldValue);
            valueToIndex[newValue] = index;
        }

        return nums;
    }
};
```

---

## Python Solutions

### Approach 1 — Direct Simulation

```python
class Solution:

    # Approach-1 (Direct Simulation)
    # T.C: O(N * M)
    # S.C: O(1)

    def arrayChange(
        self,
        nums: list[int],
        operations: list[list[int]]
    ) -> list[int]:

        for old_value, new_value in operations:
            for i in range(len(nums)):
                if nums[i] == old_value:
                    nums[i] = new_value
                    break

        return nums
```

### Approach 2 — Hash Map of Value to Index

```python
class Solution:

    # Approach-2 (Hash Map: Value to Index)
    # T.C: O(N + M) average
    # S.C: O(N)

    def arrayChange(
        self,
        nums: list[int],
        operations: list[list[int]]
    ) -> list[int]:

        value_to_index = {
            value: i for i, value in enumerate(nums)
        }

        # Apply operations in order.
        for old_value, new_value in operations:
            index = value_to_index[old_value]

            nums[index] = new_value

            del value_to_index[old_value]
            value_to_index[new_value] = index

        return nums
```

---

## Edge Cases

| Case | Example | Expected Behavior |
|---|---|---|
| Single element | `nums = [5]`, `operations = [[5, 9]]` | `[9]` |
| No operations | `nums = [2, 4]`, `operations = []` | `[2, 4]` |
| Multiple chained replacements | `[[1, 2], [2, 3], [3, 4]]` | The same position changes successively to `4`. |
| Replacement with a smaller value | `[[10, 3]]` | Replace normally; numeric order is irrelevant. |
| Large number of operations | Up to `10^5` operations | Hash map avoids repeated full-array scans. |

---

## Common Mistakes

1. **Searching the original array for every operation:** Later operations may refer to values created by earlier operations.
2. **Not deleting the old key:** This leaves stale information in the map.
3. **Not inserting the new key:** A later operation may need to find that newly introduced value.
4. **Changing the index:** Replacement changes the value, not the position.
5. **Ignoring operation order:** All updates must be applied sequentially.
6. **Using nested loops unnecessarily:** `O(N * M)` can be too slow for the constraints.

---

## Interview Explanation

"I use a hash map to store the index of every value in the array. First, I build the map in one traversal. Then, for each replacement operation, I find the index of the old value in average constant time, update the array at that index, erase the old value from the map, and insert the new value with the same index. This keeps the map synchronized with the current array. The total average time complexity is `O(N + M)`, and the auxiliary space complexity is `O(N)`."

---

## Key Takeaways

- Use a hash map when repeated value-to-index lookups are required.
- Keep auxiliary data structures synchronized with in-place modifications.
- Process sequential operations in their given order.
- Distinct array values make the value-to-index mapping unambiguous.
- The optimized solution reduces the time complexity from `O(N * M)` to average `O(N + M)`.

---

## Repository Structure

```text
2295-Replace Elements in an Array/
│
├── README.md
├── Solution.java
├── Solution.cpp
└── Solution.py
```

**Recommended solution:** Hash Map — Value to Index.
