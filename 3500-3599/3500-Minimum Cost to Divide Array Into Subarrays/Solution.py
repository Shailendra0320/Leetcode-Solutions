
from typing import List


class Solution:

    # Approach-1: Prefix Sum + Dynamic Programming
    # T.C: O(n^2)
    # S.C: O(n)

    def minimumCost(
        self,
        nums: List[int],
        cost: List[int],
        k: int
    ) -> int:

        n = len(nums)

        s = [0] * (n + 1)
        c = [0] * (n + 1)

        for i in range(n):
            s[i + 1] = s[i] + nums[i]
            c[i + 1] = c[i] + cost[i]

        dp = [float('inf')] * (n + 1)
        dp[0] = 0

        for i in range(1, n + 1):
            for j in range(i):

                current = (
                    dp[j]
                    + s[i] * (c[i] - c[j])
                    + k * (c[n] - c[j])
                )

                dp[i] = min(dp[i], current)

        return dp[n]


# Approach-2: Prefix Sum + DP + Monotonic Convex Hull Trick
# T.C: O(n)
# S.C: O(n)

class Solution2:

    def evaluate(self, line, x):
        m, b = line
        return m * x + b

    def is_redundant(self, l1, l2, l3):
        m1, b1 = l1
        m2, b2 = l2
        m3, b3 = l3

        return (
            (b3 - b1) * (m1 - m2)
            <=
            (b2 - b1) * (m1 - m3)
        )

    def minimumCost(
        self,
        nums: List[int],
        cost: List[int],
        k: int
    ) -> int:

        n = len(nums)

        s = [0] * (n + 1)
        c = [0] * (n + 1)

        for i in range(n):
            s[i + 1] = s[i] + nums[i]
            c[i + 1] = c[i] + cost[i]

        # Initial line: y = 0
        hull = [(0, 0)]

        head = 0
        dp = [0] * (n + 1)

        for i in range(1, n + 1):

            x = s[i]

            # Query minimum line value.
            while (
                head + 1 < len(hull)
                and self.evaluate(hull[head + 1], x)
                <= self.evaluate(hull[head], x)
            ):
                head += 1

            dp[i] = (
                s[i] * c[i]
                + k * c[n]
                + self.evaluate(hull[head], x)
            )

            # Insert new line:
            # slope = -c[i]
            # intercept = dp[i] - k*c[i]

            new_line = (
                -c[i],
                dp[i] - k * c[i]
            )

            while (
                len(hull) - head >= 2
                and self.is_redundant(
                    hull[-2],
                    hull[-1],
                    new_line
                )
            ):
                hull.pop()

            hull.append(new_line)

        return dp[n]
