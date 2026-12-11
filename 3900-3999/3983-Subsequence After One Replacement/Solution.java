
class Solution {

    // Approach-1 (Brute Force: Try Every Replacement)
    // T.C: O(26 * N * M)
    // S.C: O(N)

    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        char[] arr = s.toCharArray();

        // Check without replacement first.
        if (isSubsequence(arr, t)) {
            return true;
        }

        // Try every index and every lowercase character.
        for (int i = 0; i < n; i++) {
            char original = arr[i];

            for (char ch = 'a'; ch <= 'z'; ch++) {
                if (ch == original) continue;

                arr[i] = ch;

                if (isSubsequence(arr, t)) {
                    return true;
                }
            }

            arr[i] = original;
        }

        return false;
    }

    private boolean isSubsequence(char[] s, String t) {
        int i = 0;

        for (int j = 0; j < t.length() && i < s.length; j++) {
            if (s[i] == t.charAt(j)) {
                i++;
            }
        }

        return i == s.length;
    }
}


// Approach-2 (Prefix + Suffix Greedy Matching)
// T.C: O(N + M)
// S.C: O(N)

class Solution2 {

    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Step 1: Earliest matching positions from left to right.
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < m) {
                prefix[i] = j;
                j++;
            } else {
                prefix[i] = -1;
            }
        }

        // Already a subsequence.
        if (prefix[n - 1] != -1) {
            return true;
        }

        // Step 2: Latest matching positions from right to left.
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                suffix[i] = j;
                j--;
            } else {
                suffix[i] = -1;
            }
        }

        // Step 3: Try every index as the replacement position.
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            if (i > 0 && left == -1) continue;
            if (i < n - 1 && right == -1) continue;

            // At least one position must remain for replacement.
            if (right - left > 1) {
                return true;
            }
        }

        return false;
    }
}
