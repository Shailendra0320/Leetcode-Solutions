
#include <bits/stdc++.h>
using namespace std;

// Approach-1 (Brute Force Simulation)
// T.C: O(n^2) worst case
// S.C: O(n)

class Solution {
private:
    bool isConsecutive(char a, char b) {
        int diff = abs(a - b);
        return diff == 1 || diff == 25;
    }

public:
    string resultingString(string s) {
        while (true) {
            bool removed = false;

            for (int i = 0; i + 1 < (int)s.size(); i++) {
                if (isConsecutive(s[i], s[i + 1])) {
                    s.erase(i, 2);
                    removed = true;
                    break;
                }
            }

            if (!removed) {
                return s;
            }
        }
    }
};


// Approach-2 (Stack Using String)
// T.C: O(n)
// S.C: O(n)

class Solution2 {
private:
    bool isConsecutive(char a, char b) {
        int diff = abs(a - b);
        return diff == 1 || diff == 25;
    }

public:
    string resultingString(string s) {
        string st;

        for (char current : s) {
            if (!st.empty() &&
                isConsecutive(st.back(), current)) {

                st.pop_back();

            } else {
                st.push_back(current);
            }
        }

        return st;
    }
};


// Approach-3 (Mutable String as Stack)
// T.C: O(n)
// S.C: O(n)

class Solution3 {
public:
    string resultingString(string s) {
        string result;
        result.reserve(s.size());

        for (char current : s) {
            if (!result.empty()) {
                int diff = abs(result.back() - current);

                if (diff == 1 || diff == 25) {
                    result.pop_back();
                    continue;
                }
            }

            result.push_back(current);
        }

        return result;
    }
};
