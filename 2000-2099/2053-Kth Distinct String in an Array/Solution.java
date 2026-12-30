
import java.util.*;

class Solution {

    // Approach-1 (Frequency Hash Map + Two Pass)
    // T.C : O(n) average hash operations
    // S.C : O(n)

    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> frequency = new HashMap<>();

        // Step 1: Count frequency of every string
        for (String str : arr) {
            frequency.put(
                str,
                frequency.getOrDefault(str, 0) + 1
            );
        }

        // Step 2: Traverse in original order
        for (String str : arr) {

            // Check whether the string appears exactly once
            if (frequency.get(str) == 1) {

                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
}


// Approach-2 (Two Hash Sets + Classification)
// T.C : O(n) average hash operations
// S.C : O(n)

class Solution2 {

    public String kthDistinct(String[] arr, int k) {

        HashSet<String> once = new HashSet<>();
        HashSet<String> duplicate = new HashSet<>();

        // Step 1: Classify strings
        for (String str : arr) {

            // Already repeated
            if (duplicate.contains(str)) {
                continue;
            }

            // Second occurrence
            if (once.contains(str)) {

                once.remove(str);
                duplicate.add(str);

            } else {

                // First occurrence
                once.add(str);
            }
        }

        // Step 2: Find k-th distinct string
        for (String str : arr) {

            if (once.contains(str)) {

                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
}
