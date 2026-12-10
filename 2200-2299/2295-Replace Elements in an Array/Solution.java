
import java.util.*;

class Solution {

    // Approach-1 (Direct Simulation)
    // T.C: O(N * M)
    // S.C: O(1)

    public int[] arrayChange(int[] nums, int[][] operations) {
        for (int[] op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == oldValue) {
                    nums[i] = newValue;
                    break;
                }
            }
        }

        return nums;
    }
}


// Approach-2 (Hash Map: Value to Index)
// T.C: O(N + M) average
// S.C: O(N)

class Solution2 {

    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valueToIndex = new HashMap<>();

        // Store each value with its index.
        for (int i = 0; i < nums.length; i++) {
            valueToIndex.put(nums[i], i);
        }

        // Apply operations in order.
        for (int[] op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            int index = valueToIndex.get(oldValue);

            nums[index] = newValue;

            valueToIndex.remove(oldValue);
            valueToIndex.put(newValue, index);
        }

        return nums;
    }
}
