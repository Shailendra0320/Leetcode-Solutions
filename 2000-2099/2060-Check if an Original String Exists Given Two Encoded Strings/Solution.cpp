
#include <bits/stdc++.h>
using namespace std;

class Solution {

private:
    string s1, s2;
    map<tuple<int, int, int>, bool> memo;

    bool dfs(int i, int j, int diff) {

        if (i == s1.size() && j == s2.size()) {
            return diff == 0;
        }

        auto state = make_tuple(i, j, diff);

        if (memo.count(state)) {
            return memo[state];
        }

        bool result = false;

        // Parse numeric prefixes from s1.
        if (i < s1.size() && isdigit(s1[i])) {
            int value = 0;

            for (int k = i; k < (int)s1.size() && k < i + 3; k++) {
                if (!isdigit(s1[k])) {
                    break;
                }

                value = value * 10 + (s1[k] - '0');

                if (dfs(k + 1, j, diff + value)) {
                    result = true;
                    break;
                }
            }
        }

        // Parse numeric prefixes from s2.
        if (!result && j < s2.size() && isdigit(s2[j])) {
            int value = 0;

            for (int k = j; k < (int)s2.size() && k < j + 3; k++) {
                if (!isdigit(s2[k])) {
                    break;
                }

                value = value * 10 + (s2[k] - '0');

                if (dfs(i, k + 1, diff - value)) {
                    result = true;
                    break;
                }
            }
        }

        // s1 is ahead.
        if (!result && diff > 0) {
            if (j < s2.size() && isalpha(s2[j])) {
                result = dfs(i, j + 1, diff - 1);
            }
        }

        // s2 is ahead.
        else if (!result && diff < 0) {
            if (i < s1.size() && isalpha(s1[i])) {
                result = dfs(i + 1, j, diff + 1);
            }
        }

        // Both sides are aligned.
        else if (!result && diff == 0) {
            if (i < s1.size() && j < s2.size()
                    && isalpha(s1[i]) && isalpha(s2[j])
                    && s1[i] == s2[j]) {
                result = dfs(i + 1, j + 1, 0);
            }
        }

        return memo[state] = result;
    }

public:

    // Approach-1 (DFS + Memoization + Length Difference)
    // T.C: O(m * n * D)
    // S.C: O(m * n * D)

    bool possiblyEquals(string s1, string s2) {
        this->s1 = s1;
        this->s2 = s2;
        memo.clear();

        return dfs(0, 0, 0);
    }
};


// Approach-2 (Bottom-Up Dynamic Programming)
// T.C: O(m * n * D)
// S.C: O(m * n * D)

class Solution2 {

public:

    bool possiblyEquals(string s1, string s2) {
        int m = s1.size();
        int n = s2.size();

        vector<vector<unordered_set<int>>> dp(
            m + 1, vector<unordered_set<int>>(n + 1)
        );

        dp[0][0].insert(0);

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {

                for (int diff : dp[i][j]) {

                    // Parse numeric prefixes from s1.
                    if (i < m && isdigit(s1[i])) {
                        int value = 0;

                        for (int k = i; k < m && k < i + 3; k++) {
                            if (!isdigit(s1[k])) {
                                break;
                            }

                            value = value * 10 + (s1[k] - '0');
                            dp[k + 1][j].insert(diff + value);
                        }
                    }

                    // Parse numeric prefixes from s2.
                    if (j < n && isdigit(s2[j])) {
                        int value = 0;

                        for (int k = j; k < n && k < j + 3; k++) {
                            if (!isdigit(s2[k])) {
                                break;
                            }

                            value = value * 10 + (s2[k] - '0');
                            dp[i][k + 1].insert(diff - value);
                        }
                    }

                    // s1 is ahead.
                    if (diff > 0 && j < n && isalpha(s2[j])) {
                        dp[i][j + 1].insert(diff - 1);
                    }

                    // s2 is ahead.
                    else if (diff < 0 && i < m && isalpha(s1[i])) {
                        dp[i + 1][j].insert(diff + 1);
                    }

                    // Both sides are aligned.
                    else if (diff == 0 && i < m && j < n
                            && isalpha(s1[i]) && isalpha(s2[j])
                            && s1[i] == s2[j]) {
                        dp[i + 1][j + 1].insert(0);
                    }
                }
            }
        }

        return dp[m][n].count(0) > 0;
    }
};
