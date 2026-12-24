
from math import isqrt


# Approach-1: Mathematical Approach - Perfect Square Counting
# T.C: O(1) for fixed-width integer constraints
# S.C: O(1)
#
# How to Solve:
# 1. Every bulb is toggled once for each divisor of its position.
# 2. Divisors occur in pairs except for perfect squares.
# 3. The square root of a perfect square is its own paired divisor.
# 4. Thus, only perfect-square positions remain ON.
# 5. Return the integer square root of n.

class Solution:

    def bulbSwitch(self, n: int) -> int:
        return isqrt(n)


# Approach-2: Binary Search - Integer Square Root
# T.C: O(log n)
# S.C: O(1)
#
# How to Solve:
# 1. Find the largest integer k such that k*k <= n.
# 2. Apply binary search over [0, n].
# 3. If mid <= n//mid, mid is valid; move right.
# 4. Otherwise, move left.
# 5. Return the largest valid value found.

class Solution2:

    def bulbSwitch(self, n: int) -> int:
        low = 0
        high = n
        answer = 0

        while low <= high:
            mid = low + (high - low) // 2

            if mid == 0 or mid <= n // mid:
                answer = mid
                low = mid + 1
            else:
                high = mid - 1

        return answer
