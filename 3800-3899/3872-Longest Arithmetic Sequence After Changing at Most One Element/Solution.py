
class Solution:

    # Approach-1 (Prefix + Suffix DP + Enumeration)
    # T.C: O(n)
    # S.C: O(n)

    def longestArithmetic(self, nums: list[int]) -> int:
        n = len(nums)

        diff = [0] * n

        for i in range(1, n):
            diff[i] = nums[i] - nums[i - 1]

        # left[i]: Longest arithmetic subarray ending at i.
        # right[i]: Longest arithmetic subarray starting at i.

        left = [2] * n
        right = [2] * n

        left[0] = 1
        right[n - 1] = 1

        # Build prefix DP.
        for i in range(2, n):
            if diff[i] == diff[i - 1]:
                left[i] = left[i - 1] + 1

        # Build suffix DP.
        for i in range(n - 3, -1, -1):
            if diff[i + 1] == diff[i + 2]:
                right[i] = right[i + 1] + 1

        ans = 3

        for i in range(n):

            # No replacement needed.
            ans = max(ans, left[i], right[i])

            # Replace current element to extend left.
            if i > 0:
                ans = max(ans, left[i - 1] + 1)

            # Replace current element to extend right.
            if i + 1 < n:
                ans = max(ans, right[i + 1] + 1)

            # Replace current element to connect both sides.
            if 0 < i < n - 1:

                d = nums[i + 1] - nums[i - 1]

                # Midpoint must be an integer.
                if d % 2 == 0:
                    d //= 2

                    length = 3

                    # Extend the left arithmetic subarray.
                    if i > 1 and d == diff[i - 1]:
                        length += left[i - 1] - 1

                    # Extend the right arithmetic subarray.
                    if i < n - 2 and d == diff[i + 2]:
                        length += right[i + 1] - 1

                    ans = max(ans, length)

        return ans