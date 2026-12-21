
import java.util.*;

class Solution {

    // Approach-1 (DFS + Memoization + Length Difference)
    // T.C: O(m * n * D)
    // S.C: O(m * n * D)

    private String s1, s2;
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        memo = new HashMap<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean result = false;

        // Parse numeric prefixes from s1.
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int value = 0;

            for (int k = i; k < s1.length() && k < i + 3; k++) {
                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                value = value * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + value)) {
                    result = true;
                    break;
                }
            }
        }

        // Parse numeric prefixes from s2.
        if (!result && j < s2.length()
                && Character.isDigit(s2.charAt(j))) {

            int value = 0;

            for (int k = j; k < s2.length() && k < j + 3; k++) {
                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                value = value * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - value)) {
                    result = true;
                    break;
                }
            }
        }

        // s1 has extra decoded characters.
        if (!result && diff > 0) {
            if (j < s2.length()
                    && Character.isLetter(s2.charAt(j))) {
                result = dfs(i, j + 1, diff - 1);
            }
        }

        // s2 has extra decoded characters.
        else if (!result && diff < 0) {
            if (i < s1.length()
                    && Character.isLetter(s1.charAt(i))) {
                result = dfs(i + 1, j, diff + 1);
            }
        }

        // Both sides are aligned.
        else if (!result && diff == 0) {
            if (i < s1.length() && j < s2.length()
                    && Character.isLetter(s1.charAt(i))
                    && Character.isLetter(s2.charAt(j))
                    && s1.charAt(i) == s2.charAt(j)) {

                result = dfs(i + 1, j + 1, 0);
            }
        }

        memo.put(key, result);
        return result;
    }
}


// Approach-2 (Bottom-Up Dynamic Programming)
// T.C: O(m * n * D)
// S.C: O(m * n * D)

class Solution2 {

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        Set<Integer>[][] dp = new HashSet[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = new HashSet<>();
            }
        }

        dp[0][0].add(0);

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {

                for (int diff : new ArrayList<>(dp[i][j])) {

                    // Parse numeric prefixes from s1.
                    if (i < m && Character.isDigit(s1.charAt(i))) {
                        int value = 0;

                        for (int k = i; k < m && k < i + 3; k++) {
                            if (!Character.isDigit(s1.charAt(k))) {
                                break;
                            }

                            value = value * 10 + (s1.charAt(k) - '0');
                            dp[k + 1][j].add(diff + value);
                        }
                    }

                    // Parse numeric prefixes from s2.
                    if (j < n && Character.isDigit(s2.charAt(j))) {
                        int value = 0;

                        for (int k = j; k < n && k < j + 3; k++) {
                            if (!Character.isDigit(s2.charAt(k))) {
                                break;
                            }

                            value = value * 10 + (s2.charAt(k) - '0');
                            dp[i][k + 1].add(diff - value);
                        }
                    }

                    // s1 is ahead.
                    if (diff > 0 && j < n
                            && Character.isLetter(s2.charAt(j))) {
                        dp[i][j + 1].add(diff - 1);
                    }

                    // s2 is ahead.
                    else if (diff < 0 && i < m
                            && Character.isLetter(s1.charAt(i))) {
                        dp[i + 1][j].add(diff + 1);
                    }

                    // Both sides are aligned.
                    else if (diff == 0 && i < m && j < n
                            && Character.isLetter(s1.charAt(i))
                            && Character.isLetter(s2.charAt(j))
                            && s1.charAt(i) == s2.charAt(j)) {
                        dp[i + 1][j + 1].add(0);
                    }
                }
            }
        }

        return dp[m][n].contains(0);
    }
}
