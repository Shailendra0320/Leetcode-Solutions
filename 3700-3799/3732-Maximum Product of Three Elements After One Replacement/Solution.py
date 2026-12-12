
class Solution:

    # Approach-1 (Sorting by Absolute Value)
    # T.C: O(n log n)
    # S.C: O(n)

    def maxProduct(self, nums: list[int]) -> int:
        arr = sorted(nums, key=abs, reverse=True)

        return 100000 * abs(arr[0]) * abs(arr[1])


# Approach-2 (Single Traversal - Two Largest Absolute Values)
# T.C: O(n)
# S.C: O(1)

class Solution2:

    def maxProduct(self, nums: list[int]) -> int:
        max1 = 0
        max2 = 0

        for num in nums:
            value = abs(num)

            if value >= max1:
                max2 = max1
                max1 = value
            elif value > max2:
                max2 = value

        return 100000 * max1 * max2
