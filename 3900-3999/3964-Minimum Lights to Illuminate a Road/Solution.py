from typing import List


# Approach-1 (Difference Array + Prefix Sum + Greedy Counting)
# T.C : O(n)
# S.C : O(n)

class Solution:
    def minLights(self, lights: List[int]) -> int:
        n = len(lights)

        diff = [0] * (n + 1)

        # Record existing bulb coverage.
        for i, v in enumerate(lights):
            if v > 0:
                l = max(0, i - v)
                r = min(n - 1, i + v)

                diff[l] += 1
                diff[r + 1] -= 1

        # Sentinel for the final dark segment.
        diff[n] += 1

        coverage = 0
        length = 0
        ans = 0

        # Prefix sum + dark segment counting.
        for i in range(n + 1):
            coverage += diff[i]

            if coverage > 0:
                ans += (length + 2) // 3
                length = 0
            else:
                length += 1

        return ans


# Approach-2 (Difference Array + Greedy Placement)
# T.C : O(n)
# S.C : O(n)

class SolutionGreedy:
    def minLights(self, lights: List[int]) -> int:
        n = len(lights)

        diff = [0] * (n + 1)

        # Step 1: Record existing bulb coverage.
        for i, v in enumerate(lights):
            if v > 0:
                l = max(0, i - v)
                r = min(n - 1, i + v)

                diff[l] += 1
                diff[r + 1] -= 1

        coverage = 0
        next_free = 0
        ans = 0

        # Step 2: Greedily install additional bulbs.
        for i in range(n):
            coverage += diff[i]

            if coverage == 0 and i >= next_free:
                ans += 1

                # New bulb covers i, i+1 and i+2.
                next_free = i + 3

        return ans