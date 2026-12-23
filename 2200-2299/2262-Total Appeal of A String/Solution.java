
import java.util.Arrays;

class Solution {

    // Approach-1: Brute Force
    // T.C: O(n^2)
    // S.C: O(26) = O(1)

    public long appealSum(String s) {
        int n = s.length();
        long answer = 0;

        for (int left = 0; left < n; left++) {
            int[] freq = new int[26];
            int distinct = 0;

            for (int right = left; right < n; right++) {
                int index = s.charAt(right) - 'a';

                if (freq[index] == 0) {
                    distinct++;
                }

                freq[index]++;
                answer += distinct;
            }
        }

        return answer;
    }
}


// Approach-2: Contribution Counting + Last Occurrence
// T.C: O(n)
// S.C: O(26) = O(1)

class Solution2 {

    public long appealSum(String s) {
        int n = s.length();

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long answer = 0;

        for (int i = 0; i < n; i++) {
            int index = s.charAt(i) - 'a';

            int previous = last[index];

            long contribution =
                (long) (i - previous) * (n - i);

            answer += contribution;

            last[index] = i;
        }

        return answer;
    }
}


// Approach-3: Dynamic Programming
// T.C: O(n)
// S.C: O(26) = O(1)

class Solution3 {

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long endingAppeal = 0;
        long answer = 0;

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';

            endingAppeal += i - last[index];

            answer += endingAppeal;

            last[index] = i;
        }

        return answer;
    }
}
