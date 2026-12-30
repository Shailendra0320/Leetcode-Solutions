
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Frequency Hash Map + Two Pass)
    // T.C : O(n) average hash operations
    // S.C : O(n)

    string kthDistinct(vector<string>& arr, int k) {

        unordered_map<string, int> frequency;

        // Step 1: Count frequency of every string
        for (string& str : arr) {
            frequency[str]++;
        }

        // Step 2: Traverse in original order
        for (string& str : arr) {

            // Check whether the string appears exactly once
            if (frequency[str] == 1) {

                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
};


// Approach-2 (Two Hash Sets + Classification)
// T.C : O(n) average hash operations
// S.C : O(n)

class Solution2 {

public:

    string kthDistinct(vector<string>& arr, int k) {

        unordered_set<string> once;
        unordered_set<string> duplicate;

        // Step 1: Classify strings
        for (string& str : arr) {

            // Already repeated
            if (duplicate.find(str) != duplicate.end()) {
                continue;
            }

            // Second occurrence
            if (once.find(str) != once.end()) {

                once.erase(str);
                duplicate.insert(str);

            } else {

                // First occurrence
                once.insert(str);
            }
        }

        // Step 2: Find k-th distinct string
        for (string& str : arr) {

            if (once.find(str) != once.end()) {

                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
};
