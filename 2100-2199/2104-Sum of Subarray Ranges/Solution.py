
from typing import List


class Solution:

    # Approach-1 (Brute Force with Running Minimum and Maximum)
    # T.C: O(n^2)
    # S.C: O(1)

    def subArrayRanges(self, nums: List[int]) -> int:
        n = len(nums)
        answer = 0

        for left in range(n):
            min_value = nums[left]
            max_value = nums[left]

            for right in range(left, n):
                min_value = min(min_value, nums[right])
                max_value = max(max_value, nums[right])

                answer += max_value - min_value

        return answer


# Approach-2 (Monotonic Stack + Contribution Technique)
# T.C: O(n)
# S.C: O(n)

class Solution2:

    def subArrayRanges(self, nums: List[int]) -> int:

        def sum_of_maximums():
            n = len(nums)
            stack = []
            total = 0

            for right in range(n + 1):

                while stack and (
                    right == n or nums[stack[-1]] <= nums[right]
                ):
                    mid = stack.pop()

                    left = stack[-1] if stack else -1

                    left_count = mid - left
                    right_count = right - mid

                    total += nums[mid] * left_count * right_count

                if right < n:
                    stack.append(right)

            return total

        def sum_of_minimums():
            n = len(nums)
            stack = []
            total = 0

            for right in range(n + 1):

                while stack and (
                    right == n or nums[stack[-1]] >= nums[right]
                ):
                    mid = stack.pop()

                    left = stack[-1] if stack else -1

                    left_count = mid - left
                    right_count = right - mid

                    total += nums[mid] * left_count * right_count

                if right < n:
                    stack.append(right)

            return total

        return sum_of_maximums() - sum_of_minimums()
