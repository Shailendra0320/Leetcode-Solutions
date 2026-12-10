
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-1 (Direct Simulation)
    // T.C: O(N * M)
    // S.C: O(1)

    vector<int> arrayChange(
        vector<int>& nums,
        vector<vector<int>>& operations
    ) {
        for (auto& op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            for (int i = 0; i < nums.size(); i++) {
                if (nums[i] == oldValue) {
                    nums[i] = newValue;
                    break;
                }
            }
        }

        return nums;
    }
};


// Approach-2 (Hash Map: Value to Index)
// T.C: O(N + M) average
// S.C: O(N)

class Solution2 {
public:

    vector<int> arrayChange(
        vector<int>& nums,
        vector<vector<int>>& operations
    ) {
        unordered_map<int, int> valueToIndex;

        // Store each value with its index.
        for (int i = 0; i < nums.size(); i++) {
            valueToIndex[nums[i]] = i;
        }

        // Apply operations in order.
        for (auto& op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            int index = valueToIndex[oldValue];

            nums[index] = newValue;

            valueToIndex.erase(oldValue);
            valueToIndex[newValue] = index;
        }

        return nums;
    }
};
