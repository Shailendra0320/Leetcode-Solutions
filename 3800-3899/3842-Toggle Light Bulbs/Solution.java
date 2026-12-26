
import java.util.*;

// Approach-1: Boolean Array Simulation (XOR)
// T.C: O(n + 100) = O(n)
// S.C: O(100) = O(1)

class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int[] state = new int[101];

        for (int bulb : bulbs) {
            state[bulb] ^= 1;
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {

            if (state[i] == 1) {
                ans.add(i);
            }
        }

        return ans;
    }
}

// Approach-2: HashSet Toggle
// T.C: Expected O(n + k log k)
// S.C: O(k)

class Solution2 {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Set<Integer> on = new HashSet<>();

        for (int bulb : bulbs) {

            if (on.contains(bulb)) {
                on.remove(bulb);
            } else {
                on.add(bulb);
            }
        }

        List<Integer> ans = new ArrayList<>(on);

        Collections.sort(ans);

        return ans;
    }
}

// Approach-3: Sorting + Frequency Counting
// T.C: O(n log n)
// S.C: O(n)

class Solution3 {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> arr = new ArrayList<>(bulbs);

        Collections.sort(arr);

        List<Integer> ans = new ArrayList<>();

        int n = arr.size();
        int i = 0;

        while (i < n) {

            int j = i;

            while (j < n && arr.get(j).equals(arr.get(i))) {
                j++;
            }

            int frequency = j - i;

            if (frequency % 2 == 1) {
                ans.add(arr.get(i));
            }

            i = j;
        }

        return ans;
    }
}