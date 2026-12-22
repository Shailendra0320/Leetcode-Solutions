
import java.util.*;

class Solution {

    // Approach-1: Frequency Counting + Sorting
    // T.C: O(n + 26 log 26) = O(n)
    // S.C: O(26) = O(1)

    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        List<Integer> frequencies = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                frequencies.add(f);
            }
        }

        Collections.sort(frequencies);

        int deletions = 0;
        int remove = frequencies.size() - k;

        for (int i = 0; i < remove; i++) {
            deletions += frequencies.get(i);
        }

        return deletions;
    }
}

// Approach-2: Greedy Minimum Frequency Selection
// T.C: O(n + 26 * 26) = O(n)
// S.C: O(26) = O(1)

class Solution2 {

    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int deletions = 0;
        int remove = distinct - k;

        while (remove > 0) {
            int minFreq = Integer.MAX_VALUE;
            int minIndex = -1;

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 && freq[i] < minFreq) {
                    minFreq = freq[i];
                    minIndex = i;
                }
            }

            deletions += minFreq;
            freq[minIndex] = 0;
            remove--;
        }

        return deletions;
    }
}
