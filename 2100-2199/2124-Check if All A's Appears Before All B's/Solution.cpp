
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:
    // Approach-1 (Single Pass + State Tracking)
    // T.C: O(n)
    // S.C: O(1)
    bool checkString(string s) {
        bool seenB = false;

        for (char ch : s) {
            if (ch == 'b') {
                seenB = true;
            }
            else if (seenB) {
                return false;
            }
        }

        return true;
    }
};

// Approach-2 (Find First 'b' + Check Remaining Characters)
// T.C: O(n)
// S.C: O(1)
class Solution2 {
public:
    bool checkString(string s) {
        int firstB = s.find('b');

        if (firstB == string::npos) {
            return true;
        }

        for (int i = firstB; i < s.size(); i++) {
            if (s[i] == 'a') {
                return false;
            }
        }

        return true;
    }
};

// Approach-3 (Last 'a' Index + First 'b' Index)
// T.C: O(n)
// S.C: O(1)
class Solution3 {
public:
    bool checkString(string s) {
        int lastA = s.rfind('a');
        int firstB = s.find('b');

        return lastA == string::npos ||
               firstB == string::npos ||
               lastA < firstB;
    }
};
