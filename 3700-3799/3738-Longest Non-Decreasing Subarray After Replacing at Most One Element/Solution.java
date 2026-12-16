
import java.util.*;

class Solution {

    // Approach-1 (Prefix + Suffix DP)
    // T.C: O(n)
    // S.C: O(n)

    public int maxNonDecreasingLength(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // Calculate longest non-decreasing subarray ending at i.
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Calculate longest non-decreasing subarray starting at i.
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {
            // Do not replace any element.
            ans = Math.max(ans, left[i]);

            int L = (i > 0) ? left[i - 1] : 0;
            int R = (i < n - 1) ? right[i + 1] : 0;

            // Replace nums[i] with a suitable value.
            if (i > 0 && i < n - 1 &&
                nums[i - 1] > nums[i + 1]) {

                ans = Math.max(ans, Math.max(L + 1, R + 1));

            } else {
                ans = Math.max(ans, L + 1 + R);
            }
        }

        return ans;
    }
}

// Approach-2 (Brute Force: Check Every Replacement)
// T.C: O(n^2)
// S.C: O(1)

class Solution2 {

    public int maxNonDecreasingLength(int[] nums) {
        int n = nums.length;
        int ans = 1;

        // Original longest non-decreasing subarray.
        int current = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                current++;
            } else {
                current = 1;
            }

            ans = Math.max(ans, current);
        }

        // Try replacing every index.
        for (int i = 0; i < n; i++) {

            int L = 0;
            int R = 0;

            // Count the non-decreasing run on the left.
            for (int j = i - 1; j > 0; j--) {
                if (nums[j - 1] <= nums[j]) {
                    L++;
                } else {
                    break;
                }
            }

            if (i > 0) L++;

            // Count the non-decreasing run on the right.
            for (int j = i + 1; j < n - 1; j++) {
                if (nums[j] <= nums[j + 1]) {
                    R++;
                } else {
                    break;
                }
            }

            if (i < n - 1) R++;

            // Check whether both sides can be connected.
            if (i > 0 && i < n - 1 &&
                nums[i - 1] > nums[i + 1]) {

                ans = Math.max(ans, Math.max(L + 1, R + 1));

            } else {
                ans = Math.max(ans, L + 1 + R);
            }
        }

        return ans;
    }
}
