
import java.util.*;

class Solution {

    // Approach-1 (Brute Force with Running Minimum and Maximum)
    // T.C: O(n^2)
    // S.C: O(1)

    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;

        for (int left = 0; left < n; left++) {
            int minValue = nums[left];
            int maxValue = nums[left];

            for (int right = left; right < n; right++) {
                minValue = Math.min(minValue, nums[right]);
                maxValue = Math.max(maxValue, nums[right]);

                answer += (long) maxValue - minValue;
            }
        }

        return answer;
    }
}


// Approach-2 (Monotonic Stack + Contribution Technique)
// T.C: O(n)
// S.C: O(n)

class Solution2 {

    public long subArrayRanges(int[] nums) {
        return sumOfMaximums(nums) - sumOfMinimums(nums);
    }

    // Calculate the sum of maximum elements of all subarrays.
    private long sumOfMaximums(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long total = 0;

        for (int right = 0; right <= n; right++) {

            while (!stack.isEmpty() &&
                   (right == n ||
                    nums[stack.peek()] <= nums[right])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                long leftCount = mid - left;
                long rightCount = right - mid;

                total += (long) nums[mid] * leftCount * rightCount;
            }

            if (right < n) {
                stack.push(right);
            }
        }

        return total;
    }

    // Calculate the sum of minimum elements of all subarrays.
    private long sumOfMinimums(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long total = 0;

        for (int right = 0; right <= n; right++) {

            while (!stack.isEmpty() &&
                   (right == n ||
                    nums[stack.peek()] >= nums[right])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                long leftCount = mid - left;
                long rightCount = right - mid;

                total += (long) nums[mid] * leftCount * rightCount;
            }

            if (right < n) {
                stack.push(right);
            }
        }

        return total;
    }
}
