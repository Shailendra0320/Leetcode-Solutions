
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Direct Character-by-Character Matching)
    // T.C: O(M), where M = s.length()
    // S.C: O(1)

    bool isPrefixString(string s, vector<string>& words) {
        int j = 0;
        int m = s.length();

        for (string& word : words) {

            for (char ch : word) {

                if (j == m || s[j] != ch) {
                    return false;
                }

                j++;
            }

            // The complete prefix must end at a word boundary.
            if (j == m) {
                return true;
            }
        }

        return false;
    }
};


// Approach-2 (Incremental String Concatenation)
// T.C: O(M + L), where L is the length of the final appended word
// S.C: O(M + L)

class Solution2 {

public:

    bool isPrefixString(string s, vector<string>& words) {
        string result = "";

        for (string& word : words) {

            result += word;

            if (result.length() == s.length()) {
                return result == s;
            }

            if (result.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
};
