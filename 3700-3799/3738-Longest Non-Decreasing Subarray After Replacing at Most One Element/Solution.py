
from typing import List

class Solution:

    # Approach-1 (Prefix + Suffix DP)
    # T.C: O(n)
    # S.C: O(n)

    def maxNonDecreasingLength(self, nums: List[int]) -> int:
        n = len(nums)

        left = [1] * n
        right = [1] * n

        # Calculate prefix lengths.
        for i in range(1, n):
            if nums[i - 1] <= nums[i]:
                left[i] = left[i - 1] + 1

        # Calculate suffix lengths.
        for i in range(n - 2, -1, -1):
            if nums[i] <= nums[i + 1]:
                right[i] = right[i + 1] + 1

        ans = 1

        for i in range(n):
            ans = max(ans, left[i])

            L = left[i - 1] if i > 0 else 0
            R = right[i + 1] if i < n - 1 else 0

            if i > 0 and i < n - 1 and nums[i - 1] > nums[i + 1]:
                ans = max(ans, L + 1, R + 1)
            else:
                ans = max(ans, L + 1 + R)

        return ans


# Approach-2 (Brute Force: Check Every Replacement)
# T.C: O(n^2)
# S.C: O(1)

class Solution2:

    def maxNonDecreasingLength(self, nums: List[int]) -> int:
        n = len(nums)
        ans = 1

        # Original longest subarray.
        current = 1

        for i in range(1, n):
            if nums[i - 1] <= nums[i]:
                current += 1
            else:
                current = 1

            ans = max(ans, current)

        # Try replacing each element.
        for i in range(n):

            L = 0
            R = 0

            # Left non-decreasing run.
            for j in range(i - 1, 0, -1):
                if nums[j - 1] <= nums[j]:
                    L += 1
                else:
                    break

            if i > 0:
                L += 1

            # Right non-decreasing run.
            for j in range(i + 1, n - 1):
                if nums[j] <= nums[j + 1]:
                    R += 1
                else:
                    break

            if i < n - 1:
                R += 1

            if i > 0 and i < n - 1 and nums[i - 1] > nums[i + 1]:
                ans = max(ans, L + 1, R + 1)
            else:
                ans = max(ans, L + 1 + R)

        return ans
