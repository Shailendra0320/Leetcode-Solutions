
import java.util.*;

class Solution {

    // Approach-1 (Sorting by Absolute Value)
    // T.C: O(n log n)
    // S.C: O(n)

    public long maxProduct(int[] nums) {
        int n = nums.length;
        Integer[] arr = new Integer[n];

        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];
        }

        Arrays.sort(arr, (a, b) ->
            Integer.compare(Math.abs(b), Math.abs(a))
        );

        return 100000L * Math.abs(arr[0]) * Math.abs(arr[1]);
    }
}

// Approach-2 (Single Traversal - Two Largest Absolute Values)
// T.C: O(n)
// S.C: O(1)

class Solution2 {

    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long value = Math.abs((long) num);

            if (value >= max1) {
                max2 = max1;
                max1 = value;
            } else if (value > max2) {
                max2 = value;
            }
        }

        return 100000L * max1 * max2;
    }
}
