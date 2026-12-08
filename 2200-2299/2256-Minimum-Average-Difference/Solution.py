# Approach-1: Prefix Sum Array
# T.C: O(n)
# S.C: O(n)

class Solution:
    def minimumAverageDifference(self, nums: List[int]) -> int:
        n = len(nums)

        prefix = [0] * n
        prefix[0] = nums[0]

        for i in range(1, n):
            prefix[i] = prefix[i - 1] + nums[i]

        total_sum = prefix[-1]
        min_diff = float('inf')
        answer = 0

        for i in range(n):
            left_avg = prefix[i] // (i + 1)
            right_avg = 0

            if i != n - 1:
                right_sum = total_sum - prefix[i]
                right_avg = right_sum // (n - i - 1)

            diff = abs(left_avg - right_avg)

            if diff < min_diff:
                min_diff = diff
                answer = i

        return answer


# Approach-2: Running Sum + Total Sum
# T.C: O(n)
# S.C: O(1)

class Solution2:
    def minimumAverageDifference(self, nums: List[int]) -> int:
        n = len(nums)

        total_sum = sum(nums)
        left_sum = 0

        min_diff = float('inf')
        answer = 0

        for i in range(n):
            left_sum += nums[i]

            left_avg = left_sum // (i + 1)
            right_avg = 0

            if i != n - 1:
                right_sum = total_sum - left_sum
                right_avg = right_sum // (n - i - 1)

            diff = abs(left_avg - right_avg)

            if diff < min_diff:
                min_diff = diff
                answer = i

        return answer