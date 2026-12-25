# [672. Bulb Switcher II](https://leetcode.com/problems/bulb-switcher-ii/)

![LeetCode](https://img.shields.io/badge/LeetCode-672-orange?style=for-the-badge&logo=leetcode)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow?style=for-the-badge)
![Topic](https://img.shields.io/badge/Topic-Math%20%7C%20Bit%20Manipulation-blue?style=for-the-badge)

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?style=flat&logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?style=flat&logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?style=flat&logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-blue?style=flat&logo=googlechrome)](https://shailendra0320.github.io/shailendra-portfolio/)

A detailed solution guide for **LeetCode 672 — Bulb Switcher II**, covering the problem, toggle operations, parity, state-space reduction, BFS, bitmask enumeration, mathematical case analysis, correctness proofs, dry runs, edge cases, and implementations in **Java, C++, and Python**.

---

## Table of Contents

- [1. Problem Overview](#1-problem-overview)
- [2. Problem Statement](#2-problem-statement)
- [3. Button Operations](#3-button-operations)
- [4. Examples](#4-examples)
- [5. Constraints](#5-constraints)
- [6. Important Observations](#6-important-observations)
- [7. Toggle Operations Are XOR Operations](#7-toggle-operations-are-xor-operations)
- [8. Why Only a Small Number of Bulbs Matter](#8-why-only-a-small-number-of-bulbs-matter)
- [9. Press Parity and Reachability](#9-press-parity-and-reachability)
- [10. Approach 1 — BFS State Simulation](#10-approach-1--bfs-state-simulation)
- [11. Approach 2 — Bitmask Enumeration](#11-approach-2--bitmask-enumeration)
- [12. Approach 3 — Mathematical Case Analysis](#12-approach-3--mathematical-case-analysis)
- [13. Java Solutions](#13-java-solutions)
- [14. C++ Solutions](#14-c-solutions)
- [15. Python Solutions](#15-python-solutions)
- [16. Dry Runs](#16-dry-runs)
- [17. Reachable-State Analysis](#17-reachable-state-analysis)
- [18. Correctness Proofs](#18-correctness-proofs)
- [19. Complexity Analysis](#19-complexity-analysis)
- [20. Edge Cases](#20-edge-cases)
- [21. Common Mistakes](#21-common-mistakes)
- [22. Interview Explanation](#22-interview-explanation)
- [23. Frequently Asked Questions](#23-frequently-asked-questions)
- [24. Key Takeaways](#24-key-takeaways)

---

## 1. Problem Overview

We are given `n` bulbs. Initially, every bulb is turned **ON**.

There are four buttons. Each button flips a particular group of bulbs:

1. Flip every bulb.
2. Flip every even-numbered bulb.
3. Flip every odd-numbered bulb.
4. Flip every bulb whose label is of the form `3k + 1`.

We must press exactly `presses` buttons. A button may be selected multiple times, and the order of presses is unrestricted.

The task is to return the number of **distinct final configurations** that can be produced.

The important word is **distinct**. Different button sequences may lead to the same final arrangement because pressing the same button twice cancels its effect.

### Core challenge

A direct simulation over all `n` bulbs and all possible button sequences appears expensive. However:

- Each button is a toggle operation.
- Toggling the same set twice restores the original state.
- The four operations have repeating patterns.
- The number of distinct final configurations is at most eight when `n >= 3`.

The problem can therefore be solved using a tiny state space.

---

## 2. Problem Statement

There is a room with `n` bulbs labeled from `1` to `n`. All bulbs are initially ON.

Four buttons are available:

- **Button 1:** Flips the status of all bulbs.
- **Button 2:** Flips the status of all bulbs with even labels.
- **Button 3:** Flips the status of all bulbs with odd labels.
- **Button 4:** Flips the status of all bulbs whose label is `j = 3k + 1`, where `k = 0, 1, 2, ...`.

We must perform exactly `presses` button presses. At every press, we may choose any one of the four buttons.

Return the number of different bulb configurations that are possible after all presses.

For the official statement and examples, see [LeetCode 672](https://leetcode.com/problems/bulb-switcher-ii/).

---

## 3. Button Operations

Let the bulbs be numbered:

`1, 2, 3, 4, 5, 6, 7, 8, 9, ...`

### Button 1 — Flip all bulbs

Every bulb changes its state.

- ON becomes OFF.
- OFF becomes ON.

For the first six bulbs:

```text
Before:  1 1 1 1 1 1
Button:  1 1 1 1 1 1
After:   0 0 0 0 0 0
```

### Button 2 — Flip even-numbered bulbs

Only bulbs `2, 4, 6, 8, ...` are flipped.

```text
Bulb:    1 2 3 4 5 6
Toggle:  0 1 0 1 0 1
```

### Button 3 — Flip odd-numbered bulbs

Only bulbs `1, 3, 5, 7, ...` are flipped.

```text
Bulb:    1 2 3 4 5 6
Toggle:  1 0 1 0 1 0
```

### Button 4 — Flip bulbs at positions 3k + 1

The affected bulb labels are:

```text
1, 4, 7, 10, 13, 16, ...
```

For the first six bulbs:

```text
Bulb:    1 2 3 4 5 6
Toggle:  1 0 0 1 0 0
```

### Summary table

| Button | Affected labels | First six toggle bits |
|---|---|---|
| 1 | Every bulb | `111111` |
| 2 | Even labels | `010101` |
| 3 | Odd labels | `101010` |
| 4 | `1 mod 3` labels | `100100` |

The bit strings above are written in bulb-label order, from bulb 1 to bulb 6. In the code, bit `i` represents bulb `i + 1`.

---

## 4. Examples

### Example 1

```text
Input: n = 1, presses = 1
Output: 2
```

Explanation:

There is only one bulb.

- Press Button 1: the bulb becomes OFF.
- Press Button 2: the bulb remains ON because it is not even-numbered.
- Press Button 3: the bulb becomes OFF.
- Press Button 4: the bulb becomes OFF.

The distinct configurations are:

```text
[ON]
[OFF]
```

Therefore, the answer is `2`.

### Example 2

```text
Input: n = 2, presses = 1
Output: 3
```

Explanation:

Initially:

```text
[ON, ON]
```

Possible results after one press:

| Button | Final configuration |
|---|---|
| Button 1 | `[OFF, OFF]` |
| Button 2 | `[ON, OFF]` |
| Button 3 | `[OFF, ON]` |
| Button 4 | `[OFF, ON]` |

Button 3 and Button 4 produce the same result for two bulbs.

The distinct configurations reachable after exactly one press are:

```text
[OFF, OFF]
[ON, OFF]
[OFF, ON]
```

The initial state `[ON, ON]` is not reachable after exactly one press.

Therefore, the answer is `3`.

### Example 3

```text
Input: n = 3, presses = 1
Output: 4
```

Possible configurations:

```text
Button 1: [OFF, OFF, OFF]
Button 2: [ON, OFF, ON]
Button 3: [OFF, ON, OFF]
Button 4: [OFF, ON, ON]
```

All four results are different.

Therefore, the answer is `4`.

### Example 4

```text
Input: n = 3, presses = 2
Output: 7
```

With two presses, we can produce seven distinct configurations. Pressing the same button twice returns to the initial state, while pressing different buttons creates additional states.

Therefore, the answer is `7`.

### Example 5

```text
Input: n = 3, presses = 3
Output: 8
```

With at least three presses, all eight possible configurations of the three relevant bulbs can be reached.

Therefore, the answer is `8`.

### Example 6

```text
Input: n = 1000, presses = 1000
Output: 8
```

Even though there are 1000 bulbs, the repeating toggle relationships mean that only eight distinct final configurations are possible.

---

## 5. Constraints

```text
1 <= n <= 1000
0 <= presses <= 1000
```

### What do the constraints tell us?

- `n` can be large, so repeatedly processing every bulb for every possible sequence is unnecessary.
- `presses` can also be large.
- The answer is small because only four independent toggle operations exist.
- A constant-size state representation is sufficient.

---

## 6. Important Observations

This section contains the most important reasoning in the problem.

### Observation 1 — Every button is a toggle

A button does not set a bulb to a fixed value. It flips the current value.

Thus, applying the same button twice cancels the effect.

```text
ON  -> OFF -> ON
OFF -> ON  -> OFF
```

Therefore:

```text
Button X + Button X = No net change
```

### Observation 2 — The order of presses does not matter

All operations are XOR flips.

For two toggle masks `A` and `B`:

```text
A XOR B = B XOR A
```

So pressing Button 1 followed by Button 2 has the same final effect as pressing Button 2 followed by Button 1.

The final configuration depends only on the parity of the number of times each button is pressed.

### Observation 3 — Only button-use parity matters

For each button, only two possibilities matter:

- Pressed an even number of times: no net effect.
- Pressed an odd number of times: its toggle effect remains.

We can represent the parity of four buttons using four bits.

For example:

```text
0000 -> No button has an odd number of presses.
0001 -> Button 1 has odd press parity.
1010 -> Buttons 2 and 4 have odd press parity.
1111 -> Every button has odd press parity.
```

There are only:

\[
2^4 = 16
\]

possible button-parity combinations.

### Observation 4 — Extra presses can be spent in pairs

Suppose a combination uses `c` buttons an odd number of times.

It can be achieved in exactly `presses` operations if:

\[
c \le presses
\]

and

\[
(presses-c)\bmod 2=0
\]

Why?

Every button included in the parity mask needs at least one press. The remaining number of presses must be even, and we can spend those extra presses by pressing any button twice.

This observation makes bitmask enumeration possible.

### Observation 5 — The bulb patterns repeat

The four toggle patterns repeat with a period of six:

- Odd/even membership repeats every two positions.
- Membership in `3k + 1` repeats every three positions.
- The combined pattern repeats every `lcm(2, 3) = 6` positions.

Therefore, bulbs with labels that differ by six always receive exactly the same sequence of toggles.

For example, bulbs:

```text
1 and 7
2 and 8
3 and 9
4 and 10
5 and 11
6 and 12
```

always have identical final states.

This means the entire configuration is determined by at most the first six bulbs.

We can safely use:

\[
k = \min(n, 6)
\]

in the simulation and bitmask approaches.

### Observation 6 — The answer is bounded by eight for n >= 3

The full six-position representation is useful for general enumeration, but the mathematical structure is even smaller.

For `n >= 3`, the four button effects produce only eight distinct final configurations.

The final answer can therefore be derived using a few cases.

---

## 7. Toggle Operations Are XOR Operations

XOR is a natural operation for toggling binary states.

The XOR truth table is:

| A | B | A XOR B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

If a bulb is represented by:

- `1` for ON
- `0` for OFF

then XOR with `1` flips it, and XOR with `0` leaves it unchanged.

```text
1 XOR 1 = 0
0 XOR 1 = 1
1 XOR 0 = 1
0 XOR 0 = 0
```

### Applying XOR to a complete configuration

Suppose the current configuration is:

```text
111111
```

and Button 2 toggles:

```text
010101
```

The next state is:

```text
111111
XOR 010101
---------
101010
```

The same idea works for every button.

### Why repeated presses cancel

\[
x \oplus 1 \oplus 1 = x
\]

Therefore:

\[
A \oplus A = 0
\]

This is why only the parity of each button's press count matters.

---

## 8. Why Only a Small Number of Bulbs Matter

The toggle behavior of a bulb depends on:

1. Whether its label is odd or even.
2. Whether its label is congruent to 1 modulo 3.

Both properties repeat every six labels.

For a bulb with label `j`, consider the pair:

```text
(j mod 2, j mod 3)
```

The combined pair repeats every six positions.

Thus, for every button sequence:

\[
state(j) = state(j+6)
\]

whenever both bulb positions exist.

### Example

Consider bulbs 1 through 12.

Their final states always follow this pattern:

```text
Position: 1 2 3 4 5 6 7 8 9 10 11 12
Pattern:  A B C D E F A B C  D  E  F
```

The first six bulbs completely determine the remaining bulbs.

### Why the implementation uses six bits

We represent the first `k = min(n, 6)` bulbs using a bitmask.

Bit `0` represents bulb 1.

Bit `1` represents bulb 2.

And so on.

A six-bit mask has only:

\[
2^6 = 64
\]

possible values.

That is a tiny state space, regardless of whether `n` is 6 or 1000.

---

## 9. Press Parity and Reachability

Let:

- `presses` be the exact number of operations.
- `mask` represent which buttons are pressed an odd number of times.
- `c = popcount(mask)` be the number of set bits.

A parity mask is reachable exactly when:

\[
c \le presses
\]

and

\[
(presses-c)\bmod 2=0
\]

### Why these conditions are necessary

If a button is represented by a set bit, it must have been pressed at least once.

Therefore, at least `c` presses are required.

Every additional press that does not change the final parity must be paired with another press of the same button.

So the difference between the exact number of presses and `c` must be even.

### Why these conditions are sufficient

Suppose the conditions hold.

- Press each selected button once.
- There are `c` presses so far.
- The remaining `presses - c` operations form an even number.
- Spend the remaining operations as repeated pairs of any button.

The final parity mask remains unchanged.

Therefore, the conditions are sufficient.

### Valid parity masks example

Suppose:

```text
presses = 2
```

The valid parity masks have:

- Zero set bits.
- Two set bits.

Masks with one or three set bits are invalid because their difference from two is odd or they require too many presses.

For four buttons, the number of valid parity masks is:

\[
\binom{4}{0}+\binom{4}{2}=1+6=7
\]

For `n >= 3`, these seven masks produce seven distinct configurations after two presses.

---

## 10. Approach 1 — BFS State Simulation

### Intuition

We can directly simulate all possible configurations after each press.

Instead of storing all `n` bulbs, store only the first:

\[
k = \min(n,6)
\]

bulbs.

Each state is represented by a bitmask.

From every current state, we can press any of the four buttons and obtain a new state.

We use a set to avoid storing duplicate configurations.

### State representation

Initially, all relevant bulbs are ON.

For `k` bulbs, the initial state is:

\[
initial = (1 \ll k)-1
\]

Examples:

| k | Initial mask |
|---:|---|
| 1 | `1` |
| 2 | `11` |
| 3 | `111` |
| 4 | `1111` |
| 5 | `11111` |
| 6 | `111111` |

### Constructing the four toggle masks

For each bulb index `i`, where `i` starts at zero:

- Button 1 always toggles the bit.
- Button 2 toggles when `(i + 1) % 2 == 0`.
- Button 3 toggles when `(i + 1) % 2 == 1`.
- Button 4 toggles when `(i + 1) % 3 == 1`.

The masks are built using bitwise OR.

### BFS transition

For every state:

```text
nextState = currentState XOR buttonMask
```

After exactly one more press, the next set contains every reachable configuration.

Repeat this process exactly `presses` times.

### Pseudocode

```text
function flipLights(n, presses):

    if presses == 0:
        return 1

    k = min(n, 6)

    initial = (1 << k) - 1
    states = {initial}

    build four button masks

    repeat presses times:

        nextStates = empty set

        for each state in states:

            for each buttonMask:

                nextState = state XOR buttonMask
                add nextState to nextStates

        states = nextStates

    return size(states)
```

### Why use a set?

Different button presses may produce the same state.

For example, when `n = 2`, Button 3 and Button 4 have identical effects.

A set automatically stores a configuration only once.

### Complexity

Let `S` be the number of possible stored states.

Since we keep at most six bulbs:

\[
S \le 2^6 = 64
\]

There are four transitions per state and `presses` BFS layers.

**Time Complexity:**

\[
O(presses \times 64 \times 4)=O(presses)
\]

The constants are very small.

**Space Complexity:**

\[
O(64)=O(1)
\]

### Advantages

- Very intuitive.
- Closely follows the problem statement.
- Demonstrates state-space search.
- Easy to verify for small configurations.

### Disadvantages

- Performs more work than necessary.
- Requires a set and repeated transitions.
- Does not directly expose the mathematical relationship between the buttons.

---

## 11. Approach 2 — Bitmask Enumeration

### Intuition

BFS explores states one press at a time.

But we already know that the order of button presses does not matter.

Only the parity of the four button counts matters.

There are only 16 possible parity masks.

We can enumerate all of them directly.

### Four-bit parity mask

Each bit indicates whether the corresponding button is pressed an odd number of times.

```text
Bit 0 -> Button 1
Bit 1 -> Button 2
Bit 2 -> Button 3
Bit 3 -> Button 4
```

For example:

```text
mask = 0101
```

means Buttons 1 and 3 have odd press counts.

### Step 1 — Enumerate all masks

There are:

\[
2^4 = 16
\]

possible masks.

### Step 2 — Count selected buttons

Use the population count operation:

\[
c = popcount(mask)
\]

### Step 3 — Check exact-press reachability

A mask is valid only if:

\[
c \le presses
\]

and:

\[
(presses-c)\bmod 2=0
\]

### Step 4 — Combine button effects

Start with all bulbs ON.

For every button whose parity bit is set, XOR its toggle mask into the state.

```text
state = initial

if button 1 is selected:
    state ^= buttonMask1

if button 2 is selected:
    state ^= buttonMask2

if button 3 is selected:
    state ^= buttonMask3

if button 4 is selected:
    state ^= buttonMask4
```

### Step 5 — Count distinct configurations

Insert the resulting state into a set.

The answer is the size of the set.

### Pseudocode

```text
function flipLights(n, presses):

    k = min(n, 6)
    initial = (1 << k) - 1

    build four button masks

    states = empty set

    for parityMask from 0 to 15:

        count = popcount(parityMask)

        if count > presses:
            continue

        if (presses - count) is odd:
            continue

        state = initial

        for button from 0 to 3:

            if parityMask contains button:
                state ^= buttonMask[button]

        add state to states

    return size(states)
```

### Complexity

There are exactly 16 parity masks and four buttons.

Each state uses at most six bits.

**Time Complexity:**

\[
O(16 \times 4)=O(1)
\]

**Space Complexity:**

\[
O(16)=O(1)
\]

### Why this is better than BFS

BFS explores every intermediate press layer.

Bitmask enumeration jumps directly to the final parity combinations that can be achieved with exactly the required number of presses.

It avoids exploring duplicate sequences.

### Important implementation detail

The `presses` count must be checked using both conditions.

Checking only `count <= presses` is insufficient.

For example, with one press, a parity mask containing zero selected buttons cannot be reached because the difference is one, which is odd.

---

## 12. Approach 3 — Mathematical Case Analysis

### Intuition

The previous approach proves that the number of possible configurations is small.

We can simplify the solution even further.

The final answer depends only on:

- Whether `presses` is zero, one, two, or at least three.
- Whether `n` is one, two, or at least three.

### Case 1 — No button presses

If:

```text
presses == 0
```

No operation is performed.

Only the initial all-ON configuration exists.

\[
answer=1
\]

### Case 2 — One bulb

If:

```text
n == 1
```

There are only two possible states for one bulb:

```text
ON
OFF
```

With at least one press, both states can be produced.

Therefore:

\[
answer=2
\]

### Case 3 — Two bulbs

For two bulbs, the four possible binary configurations are:

```text
[ON, ON]
[ON, OFF]
[OFF, ON]
[OFF, OFF]
```

With exactly one press, only three configurations are possible:

```text
Button 1 -> [OFF, OFF]
Button 2 -> [ON, OFF]
Button 3 -> [OFF, ON]
Button 4 -> [OFF, ON]
```

So:

\[
presses=1 \Rightarrow answer=3
\]

With at least two presses, all four configurations can be reached:

\[
presses \ge 2 \Rightarrow answer=4
\]

### Case 4 — Three or more bulbs

For `n >= 3`, the four button operations produce a maximum of eight distinct configurations.

#### Zero presses

Only the original state:

\[
answer=1
\]

#### One press

Each of the four buttons produces a distinct configuration:

\[
answer=4
\]

#### Two presses

The valid button parity masks have zero or two set bits.

There are:

\[
\binom{4}{0}+\binom{4}{2}=7
\]

valid combinations.

They produce seven distinct configurations:

\[
answer=7
\]

#### Three or more presses

All eight configurations of the three relevant bulbs can be reached.

\[
answer=8
\]

### Final case table

| Bulbs `n` | Presses | Answer |
|---|---:|---:|
| Any | 0 | 1 |
| 1 | At least 1 | 2 |
| 2 | 1 | 3 |
| 2 | At least 2 | 4 |
| At least 3 | 1 | 4 |
| At least 3 | 2 | 7 |
| At least 3 | At least 3 | 8 |

### Final formula

```text
if presses == 0:
    return 1

if n == 1:
    return 2

if n == 2:
    return presses == 1 ? 3 : 4

if presses == 1:
    return 4

if presses == 2:
    return 7

return 8
```

### Complexity

**Time Complexity:**

\[
O(1)
\]

**Space Complexity:**

\[
O(1)
\]

This is the shortest and most efficient solution.

---

## 13. Java Solutions

The following code contains three independent approaches.

- `Solution` — BFS state simulation.
- `Solution2` — Bitmask enumeration.
- `Solution3` — Mathematical case analysis.

For LeetCode submission, submit one class at a time and keep its name as `Solution`.

### Java — Approach 1: BFS State Simulation

```java
import java.util.*;

class Solution {

    // Approach-1: BFS State Simulation
    // T.C: O(presses * 64 * 4) = O(presses)
    // S.C: O(64) = O(1)

    public int flipLights(int n, int presses) {

        if (presses == 0) {
            return 1;
        }

        int k = Math.min(n, 6);

        int initial = (1 << k) - 1;

        int[] buttons = new int[4];

        for (int i = 0; i < k; i++) {

            int bulb = i + 1;

            buttons[0] |= (1 << i);

            if (bulb % 2 == 0) {
                buttons[1] |= (1 << i);
            }

            if (bulb % 2 == 1) {
                buttons[2] |= (1 << i);
            }

            if (bulb % 3 == 1) {
                buttons[3] |= (1 << i);
            }
        }

        Set<Integer> states = new HashSet<>();
        states.add(initial);

        for (int step = 0; step < presses; step++) {

            Set<Integer> nextStates = new HashSet<>();

            for (int state : states) {

                for (int button : buttons) {

                    int nextState = state ^ button;

                    nextStates.add(nextState);
                }
            }

            states = nextStates;
        }

        return states.size();
    }
}
```

### Java — Approach 2: Bitmask Enumeration

```java
import java.util.*;

class Solution2 {

    // Approach-2: Bitmask Enumeration
    // T.C: O(16 * 4) = O(1)
    // S.C: O(16) = O(1)

    public int flipLights(int n, int presses) {

        int k = Math.min(n, 6);

        int initial = (1 << k) - 1;

        int[] buttons = new int[4];

        for (int i = 0; i < k; i++) {

            int bulb = i + 1;

            buttons[0] |= (1 << i);

            if (bulb % 2 == 0) {
                buttons[1] |= (1 << i);
            }

            if (bulb % 2 == 1) {
                buttons[2] |= (1 << i);
            }

            if (bulb % 3 == 1) {
                buttons[3] |= (1 << i);
            }
        }

        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses) {
                continue;
            }

            if ((presses - count) % 2 != 0) {
                continue;
            }

            int state = initial;

            for (int button = 0; button < 4; button++) {

                if ((mask & (1 << button)) != 0) {
                    state ^= buttons[button];
                }
            }

            states.add(state);
        }

        return states.size();
    }
}
```

### Java — Approach 3: Mathematical Case Analysis

```java
class Solution3 {

    // Approach-3: Mathematical Case Analysis
    // T.C: O(1)
    // S.C: O(1)

    public int flipLights(int n, int presses) {

        if (presses == 0) {
            return 1;
        }

        if (n == 1) {
            return 2;
        }

        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        if (presses == 1) {
            return 4;
        }

        if (presses == 2) {
            return 7;
        }

        return 8;
    }
}
```

### Java implementation notes

- `Integer.bitCount(mask)` counts the number of selected buttons.
- `1 << i` creates the bit corresponding to a bulb.
- XOR applies a toggle.
- `HashSet` prevents duplicate final configurations.
- The mathematical solution does not need a set or an array.

---

## 14. C++ Solutions

### C++ — Approach 1: BFS State Simulation

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1: BFS State Simulation
    // T.C: O(presses * 64 * 4) = O(presses)
    // S.C: O(64) = O(1)

    int flipLights(int n, int presses) {

        if (presses == 0) {
            return 1;
        }

        int k = min(n, 6);

        int initial = (1 << k) - 1;

        vector<int> buttons(4, 0);

        for (int i = 0; i < k; i++) {

            int bulb = i + 1;

            buttons[0] |= (1 << i);

            if (bulb % 2 == 0) {
                buttons[1] |= (1 << i);
            }

            if (bulb % 2 == 1) {
                buttons[2] |= (1 << i);
            }

            if (bulb % 3 == 1) {
                buttons[3] |= (1 << i);
            }
        }

        unordered_set<int> states;
        states.insert(initial);

        for (int step = 0; step < presses; step++) {

            unordered_set<int> nextStates;

            for (int state : states) {

                for (int button : buttons) {

                    int nextState = state ^ button;

                    nextStates.insert(nextState);
                }
            }

            states = move(nextStates);
        }

        return (int)states.size();
    }
};
```

### C++ — Approach 2: Bitmask Enumeration

```cpp
#include <bits/stdc++.h>
using namespace std;

class Solution2 {

public:

    // Approach-2: Bitmask Enumeration
    // T.C: O(16 * 4) = O(1)
    // S.C: O(16) = O(1)

    int flipLights(int n, int presses) {

        int k = min(n, 6);

        int initial = (1 << k) - 1;

        vector<int> buttons(4, 0);

        for (int i = 0; i < k; i++) {

            int bulb = i + 1;

            buttons[0] |= (1 << i);

            if (bulb % 2 == 0) {
                buttons[1] |= (1 << i);
            }

            if (bulb % 2 == 1) {
                buttons[2] |= (1 << i);
            }

            if (bulb % 3 == 1) {
                buttons[3] |= (1 << i);
            }
        }

        unordered_set<int> states;

        for (int mask = 0; mask < 16; mask++) {

            int count = __builtin_popcount((unsigned int)mask);

            if (count > presses) {
                continue;
            }

            if ((presses - count) % 2 != 0) {
                continue;
            }

            int state = initial;

            for (int button = 0; button < 4; button++) {

                if (mask & (1 << button)) {
                    state ^= buttons[button];
                }
            }

            states.insert(state);
        }

        return (int)states.size();
    }
};
```

### C++ — Approach 3: Mathematical Case Analysis

```cpp
class Solution3 {

public:

    // Approach-3: Mathematical Case Analysis
    // T.C: O(1)
    // S.C: O(1)

    int flipLights(int n, int presses) {

        if (presses == 0) {
            return 1;
        }

        if (n == 1) {
            return 2;
        }

        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        if (presses == 1) {
            return 4;
        }

        if (presses == 2) {
            return 7;
        }

        return 8;
    }
};
```

### C++ implementation notes

- `unordered_set<int>` stores unique configurations.
- `__builtin_popcount()` counts set bits in a mask.
- `state ^ button` flips only the affected bulbs.
- `move(nextStates)` avoids an unnecessary copy of the next BFS layer.
- The final mathematical solution uses only comparisons and returns.

---

## 15. Python Solutions

### Python — Approach 1: BFS State Simulation

```python
class Solution:

    # Approach-1: BFS State Simulation
    # T.C: O(presses * 64 * 4) = O(presses)
    # S.C: O(64) = O(1)

    def flipLights(self, n: int, presses: int) -> int:

        if presses == 0:
            return 1

        k = min(n, 6)

        initial = (1 << k) - 1

        buttons = [0] * 4

        for i in range(k):

            bulb = i + 1

            buttons[0] |= (1 << i)

            if bulb % 2 == 0:
                buttons[1] |= (1 << i)

            if bulb % 2 == 1:
                buttons[2] |= (1 << i)

            if bulb % 3 == 1:
                buttons[3] |= (1 << i)

        states = {initial}

        for _ in range(presses):

            next_states = set()

            for state in states:

                for button in buttons:

                    next_state = state ^ button

                    next_states.add(next_state)

            states = next_states

        return len(states)
```

### Python — Approach 2: Bitmask Enumeration

```python
class Solution2:

    # Approach-2: Bitmask Enumeration
    # T.C: O(16 * 4) = O(1)
    # S.C: O(16) = O(1)

    def flipLights(self, n: int, presses: int) -> int:

        k = min(n, 6)

        initial = (1 << k) - 1

        buttons = [0] * 4

        for i in range(k):

            bulb = i + 1

            buttons[0] |= (1 << i)

            if bulb % 2 == 0:
                buttons[1] |= (1 << i)

            if bulb % 2 == 1:
                buttons[2] |= (1 << i)

            if bulb % 3 == 1:
                buttons[3] |= (1 << i)

        states = set()

        for mask in range(16):

            count = mask.bit_count()

            if count > presses:
                continue

            if (presses - count) % 2 != 0:
                continue

            state = initial

            for button in range(4):

                if mask & (1 << button):
                    state ^= buttons[button]

            states.add(state)

        return len(states)
```

### Python — Approach 3: Mathematical Case Analysis

```python
class Solution3:

    # Approach-3: Mathematical Case Analysis
    # T.C: O(1)
    # S.C: O(1)

    def flipLights(self, n: int, presses: int) -> int:

        if presses == 0:
            return 1

        if n == 1:
            return 2

        if n == 2:
            return 3 if presses == 1 else 4

        if presses == 1:
            return 4

        if presses == 2:
            return 7

        return 8
```

### Python implementation notes

- Python integers support bitwise operations directly.
- `set` automatically removes duplicate states.
- `int.bit_count()` returns the number of set bits.
- No external library is required.
- The mathematical solution is the most concise implementation.

---

## 16. Dry Runs

### Dry Run 1 — `n = 1, presses = 1`

Only the first bulb matters.

Initially:

```text
[ON]
```

The four buttons behave as follows:

| Button | Effect on bulb 1 | Result |
|---|---|---|
| 1 | Flip | OFF |
| 2 | No change | ON |
| 3 | Flip | OFF |
| 4 | Flip | OFF |

Unique results:

```text
ON
OFF
```

Answer:

```text
2
```

### Dry Run 2 — `n = 2, presses = 1`

Initially:

```text
[ON, ON]
```

Toggle masks in bulb order:

```text
Button 1: 11
Button 2: 10
Button 3: 01
Button 4: 01
```

Results:

```text
Initial: 11

Button 1:
11 XOR 11 = 00

Button 2:
11 XOR 10 = 01

Button 3:
11 XOR 01 = 10

Button 4:
11 XOR 01 = 10
```

Unique results:

```text
00
01
10
```

Answer:

```text
3
```

### Dry Run 3 — `n = 3, presses = 1`

Initial:

```text
111
```

Toggle masks:

```text
Button 1: 111
Button 2: 010
Button 3: 101
Button 4: 001
```

Results:

```text
Button 1: 111 XOR 111 = 000
Button 2: 111 XOR 010 = 101
Button 3: 111 XOR 101 = 010
Button 4: 111 XOR 001 = 110
```

Four unique configurations exist.

Answer:

```text
4
```

### Dry Run 4 — `n = 3, presses = 2`

There are 16 possible four-bit parity masks.

A mask is valid if its number of set bits is zero or two.

Valid masks:

```text
0000
0011
0101
0110
1001
1010
1100
```

There are seven valid masks.

For three bulbs, these masks create seven distinct final configurations.

Answer:

```text
7
```

### Dry Run 5 — `n = 3, presses = 3`

Valid parity masks have one or three set bits.

The number of such masks is:

\[
\binom{4}{1}+\binom{4}{3}=4+4=8
\]

They produce all eight possible three-bit configurations.

Answer:

```text
8
```

### Dry Run 6 — `n = 1000, presses = 2`

Although there are 1000 bulbs, the toggle patterns repeat every six positions.

We only need six bits for state simulation.

The number of possible final configurations is still determined by the four button parities.

For two presses, seven parity combinations are valid and produce seven distinct states.

Answer:

```text
7
```

---

## 17. Reachable-State Analysis

The maximum number of possible configurations depends on the number of bulbs.

### When n = 1

There are two possible configurations:

```text
0
1
```

Maximum:

\[
2
\]

### When n = 2

There are four possible configurations:

```text
00
01
10
11
```

Maximum:

\[
4
\]

### When n >= 3

The four button operations generate only eight distinct configurations.

The first three bulbs are enough to distinguish the reachable patterns.

Maximum:

\[
8
\]

### Why not 2^n configurations?

In theory, `n` binary bulbs can have:

\[
2^n
\]

possible configurations.

However, the four available buttons restrict which configurations can be produced.

For `n >= 3`, the reachable set contains only eight states, no matter how large `n` becomes.

### Summary

| Number of bulbs | Maximum reachable configurations |
|---|---:|
| 1 | 2 |
| 2 | 4 |
| 3 or more | 8 |

The exact number still depends on the number of presses.

---

## 18. Correctness Proofs

### Proof 1 — BFS State Simulation

We prove that the BFS approach returns exactly the number of reachable final configurations.

**Base case:**

Before any button press, all relevant bulbs are ON. The initial bitmask represents this configuration correctly.

**Inductive hypothesis:**

Assume the current set contains exactly every configuration reachable after `step` presses.

**Inductive step:**

Every valid next operation consists of choosing one of the four buttons.

The algorithm XORs each current state with each button mask. This produces exactly the configuration resulting from that button press.

Every possible next button is considered, so no reachable next state is omitted.

The set removes duplicates without removing any distinct configuration.

Therefore, after the next layer, the set contains exactly every configuration reachable after `step + 1` presses.

By induction, after exactly `presses` layers, the set contains all and only the reachable final configurations.

The algorithm returns the size of this set, which is the required answer.

### Proof 2 — Bitmask Enumeration

We prove that enumerating valid button-parity masks is sufficient.

**Necessity:**

For any sequence of exactly `presses` operations, let `c` be the number of buttons used an odd number of times.

Every such button must be pressed at least once, so:

\[
c \le presses
\]

All remaining presses contribute even counts to their respective buttons. Hence:

\[
(presses-c)\bmod 2=0
\]

Thus, every actual sequence corresponds to a parity mask accepted by the algorithm.

**Sufficiency:**

Consider any parity mask accepted by the algorithm.

Press each selected button once. This uses `c` operations.

The remaining number of operations is nonnegative and even. They can be performed as pairs of presses of any button, which do not change the resulting parity.

Therefore, every accepted parity mask can be realized using exactly `presses` operations.

The algorithm constructs the final configuration for every such mask and inserts it into a set.

Since identical final configurations are counted once, the set size equals the number of distinct reachable configurations.

### Proof 3 — Mathematical Case Analysis

We divide the input into cases.

**Case 1: `presses == 0`**

No button is pressed, so only the initial configuration exists. The answer is one.

**Case 2: `n == 1`**

There is one bulb, so at most two configurations exist. With at least one press, both ON and OFF can be reached. The answer is two.

**Case 3: `n == 2`**

There are four possible configurations. One press produces three distinct configurations. With at least two presses, all four configurations can be produced. The returned values are therefore correct.

**Case 4: `n >= 3`**

With one press, the four buttons produce four distinct states.

With two presses, the valid parity masks contain zero or two selected buttons. There are seven such masks, and they produce seven distinct configurations.

With at least three presses, the eight possible three-bit configurations are reachable. No more than eight distinct configurations can exist because the button operations generate only these eight patterns.

Thus, the case analysis returns the exact number of reachable configurations for every valid input.

---

## 19. Complexity Analysis

Let:

- `n` be the number of bulbs.
- `presses` be the number of button presses.
- `k = min(n, 6)` be the number of represented bulbs.

### Approach 1 — BFS

At most 64 states exist.

Each state has four outgoing transitions.

There are `presses` layers.

\[
T=O(presses \times 64 \times 4)
\]

Since 64 and 4 are constants:

\[
T=O(presses)
\]

The state sets contain at most 64 elements:

\[
S=O(64)=O(1)
\]

### Approach 2 — Bitmask Enumeration

There are exactly 16 parity masks.

Each mask checks four buttons.

\[
T=O(16 \times 4)=O(1)
\]

The set stores at most 16 generated states:

\[
S=O(16)=O(1)
\]

### Approach 3 — Mathematical Case Analysis

The algorithm performs a fixed number of comparisons.

\[
T=O(1)
\]

It uses only a few variables:

\[
S=O(1)
\]

### Comparison table

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| BFS State Simulation | `O(presses)` | `O(1)` |
| Bitmask Enumeration | `O(1)` | `O(1)` |
| Mathematical Case Analysis | `O(1)` | `O(1)` |

### Which approach should be used?

- Use BFS when learning state-space simulation.
- Use bitmask enumeration when learning parity and XOR.
- Use mathematical case analysis for the shortest optimal submission.

---

## 20. Edge Cases

### Edge Case 1 — Zero presses

```text
n = 5
presses = 0
```

No button is pressed.

Expected output:

```text
1
```

### Edge Case 2 — One bulb

```text
n = 1
presses = 10
```

Only ON and OFF are possible.

Expected output:

```text
2
```

### Edge Case 3 — Two bulbs and one press

```text
n = 2
presses = 1
```

Expected output:

```text
3
```

### Edge Case 4 — Two bulbs and multiple presses

```text
n = 2
presses = 100
```

All four configurations are reachable.

Expected output:

```text
4
```

### Edge Case 5 — Three bulbs and two presses

```text
n = 3
presses = 2
```

Seven configurations are reachable.

Expected output:

```text
7
```

### Edge Case 6 — Three bulbs and three presses

```text
n = 3
presses = 3
```

All eight configurations are reachable.

Expected output:

```text
8
```

### Edge Case 7 — Large number of bulbs

```text
n = 1000
presses = 1
```

Only four configurations are reachable.

Expected output:

```text
4
```

### Edge Case 8 — Large number of presses

```text
n = 1000
presses = 1000
```

The answer is eight.

Expected output:

```text
8
```

---

## 21. Common Mistakes

### Mistake 1 — Counting button sequences instead of final configurations

Different sequences can produce the same final state.

For example, pressing Button 3 or Button 4 can produce the same configuration when only two bulbs exist.

**Correction:** Store final states in a set.

### Mistake 2 — Forgetting that a button pressed twice cancels itself

A button's effect depends on press parity, not its total count.

**Correction:** Use XOR or track odd/even button usage.

### Mistake 3 — Ignoring the exact number of presses

A parity combination that uses fewer than `presses` buttons is not always reachable in exactly that many operations.

**Correction:** Check both:

```text
count <= presses
(presses - count) % 2 == 0
```

### Mistake 4 — Treating Button 4 as every third bulb

Button 4 affects labels:

```text
1, 4, 7, 10, ...
```

It does not affect labels:

```text
3, 6, 9, 12, ...
```

**Correction:** Use:

```text
bulb % 3 == 1
```

### Mistake 5 — Assuming all 2^n states are reachable

The four buttons impose strict restrictions on reachable configurations.

**Correction:** Use the button relationships to reduce the state space.

### Mistake 6 — Using all n bulbs in a state-search solution

The patterns repeat every six positions.

**Correction:** Use only `min(n, 6)` bits for the general simulation.

### Mistake 7 — Forgetting the initial configuration

The bulbs start ON, not OFF.

**Correction:** Initialize the mask as:

```text
(1 << k) - 1
```

### Mistake 8 — Using an incorrect bit order

The code uses bit `i` for bulb `i + 1`.

**Correction:** Build every button mask using the same mapping.

### Mistake 9 — Returning the number of valid parity masks without deduplicating states

For small `n`, different parity masks may create the same bulb configuration.

For example, with two bulbs, Button 3 and Button 4 have identical effects.

**Correction:** Use a set in the bitmask approach.

### Mistake 10 — Applying the final formula in the wrong order

The zero-press case must be checked first.

**Correction:** Start with:

```java
if (presses == 0) return 1;
```

---

## 22. Interview Explanation

A concise way to explain the optimal solution in an interview:

> All four buttons are toggle operations, so pressing the same button twice cancels its effect. The order of operations does not matter because XOR is commutative. Therefore, only the parity of the number of presses for each button matters.
>
> There are only four buttons, so there are 16 possible parity combinations. A parity combination is reachable after exactly `presses` operations if its number of set bits does not exceed `presses` and the difference is even.
>
> Also, the toggle patterns repeat every six bulbs because the operations depend on odd/even positions and positions modulo three. This keeps the state space constant.
>
> We can enumerate the 16 parity masks, construct the resulting bulb configurations, and count distinct states. An even simpler mathematical case analysis gives the answer in constant time.

### Interview follow-up: Why does the answer become eight?

For three or more bulbs, the button operations can produce eight distinct patterns. Once three presses are available, every one of these patterns is reachable. Additional presses can be added in pairs without changing a final state.

### Interview follow-up: Why is BFS not necessary?

Because button operations commute and each operation is its own inverse. We do not need to explore every sequence; we can directly enumerate the parity of each button.

---

## 23. Frequently Asked Questions

### Q1. Why does pressing the same button twice have no effect?

A button flips every bulb in its affected group. Two flips restore the original state.

### Q2. Does the order of button presses matter?

No. Each operation is an XOR toggle, and XOR is commutative.

### Q3. Why are there only 16 button-parity combinations?

There are four buttons, and each can have either even or odd usage parity.

\[
2^4=16
\]

### Q4. Why do we use a set?

Different button combinations can result in the same bulb configuration. A set counts each configuration once.

### Q5. Why do the patterns repeat every six bulbs?

Odd/even behavior repeats every two positions, while the fourth button repeats every three positions. Their least common multiple is six.

### Q6. Why is `min(n, 6)` sufficient?

Every bulb after the first six has the same toggle behavior as one of the first six bulbs. The first six therefore determine the entire final configuration.

### Q7. Why can the exact number of presses be reduced to parity?

Every pair of presses of the same button cancels. Only whether each button is pressed an odd or even number of times affects the final state.

### Q8. Why must the difference between `presses` and the number of selected buttons be even?

The selected buttons each need at least one press. Every additional press that preserves the same parity must be added in pairs.

### Q9. Why is the answer seven for `n >= 3` and `presses = 2`?

The valid parity masks contain either zero or two set bits:

\[
\binom{4}{0}+\binom{4}{2}=7
\]

These combinations produce seven distinct states for at least three bulbs.

### Q10. Why is the answer eight for at least three presses?

The four buttons generate eight distinct configurations for three or more bulbs. With three presses, all eight are reachable. Additional presses can be added in pairs.

### Q11. Which approach is easiest to understand?

BFS is easiest to connect to the problem statement. Bitmask enumeration is a good balance between implementation and mathematical reasoning.

### Q12. Which approach is optimal?

The mathematical case-analysis solution takes constant time and constant space.

---

## 24. Key Takeaways

1. A toggle operation can be represented using XOR.
2. Applying the same toggle twice cancels the effect.
3. The order of XOR operations does not matter.
4. Only the parity of each button's press count matters.
5. Four buttons create only 16 possible parity masks.
6. A parity mask is reachable when its set-bit count is at most `presses` and has the same parity as `presses`.
7. The bulb patterns repeat every six positions.
8. A set is required when different button combinations may produce the same configuration.
9. BFS is a useful simulation approach.
10. Bitmask enumeration directly explores all possible button parities.
11. Mathematical case analysis gives the most efficient implementation.
12. The final answer never exceeds eight for `n >= 3`.

### Final Recommended Solution

For a LeetCode submission, the mathematical approach is the best choice:

```java
class Solution {
    public int flipLights(int n, int presses) {

        if (presses == 0) return 1;

        if (n == 1) return 2;

        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        if (presses == 1) return 4;

        if (presses == 2) return 7;

        return 8;
    }
}
```

**Final Complexity:**

- Time: `O(1)`
- Space: `O(1)`

---

## Author

**Shailendra Vishwakarma**

- GitHub: [Shailendra0320](https://github.com/Shailendra0320)
- LeetCode: [Shailu03](https://leetcode.com/u/Shailu03/)
- Portfolio: [shailendra0320.github.io](https://shailendra0320.github.io/shailendra-portfolio/)

If this explanation helped you understand the problem, consider starring the repository and exploring the other solutions.
