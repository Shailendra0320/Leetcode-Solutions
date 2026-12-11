
#include <bits/stdc++.h>
using namespace std;

class Solution {
private:
    // Check whether s is a subsequence of t.
    bool isSubsequence(const string& s, const string& t) {
        int i = 0;

        for (int j = 0; j < (int)t.size() && i < (int)s.size(); j++) {
            if (s[i] == t[j]) {
                i++;
            }
        }

        return i == (int)s.size();
    }

public:

    // Approach-1 (Brute Force: Try Every Replacement)
    // T.C: O(26 * N * M)
    // S.C: O(N)

    bool canMakeSubsequence(string s, string t) {
        int n = s.size();
        int m = t.size();

        if (n > m) return false;

        if (isSubsequence(s, t)) {
            return true;
        }

        for (int i = 0; i < n; i++) {
            char original = s[i];

            for (char ch = 'a'; ch <= 'z'; ch++) {
                if (ch == original) continue;

                s[i] = ch;

                if (isSubsequence(s, t)) {
                    return true;
                }
            }

            s[i] = original;
        }

        return false;
    }
};


// Approach-2 (Prefix + Suffix Greedy Matching)
// T.C: O(N + M)
// S.C: O(N)

class Solution2 {
public:

    bool canMakeSubsequence(string s, string t) {
        int n = s.size();
        int m = t.size();

        if (n > m) return false;

        vector<int> prefix(n, -1);
        vector<int> suffix(n, -1);

        // Step 1: Earliest matching positions.
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s[i] != t[j]) {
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

        // Step 2: Latest matching positions.
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s[i] != t[j]) {
                j--;
            }

            if (j >= 0) {
                suffix[i] = j;
                j--;
            } else {
                suffix[i] = -1;
            }
        }

        // Step 3: Try every replacement position.
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            if (i > 0 && left == -1) continue;
            if (i < n - 1 && right == -1) continue;

            if (right - left > 1) {
                return true;
            }
        }

        return false;
    }
};
