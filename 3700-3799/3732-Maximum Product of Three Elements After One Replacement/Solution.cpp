
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:
    // Approach-1 (Sorting by Absolute Value)
    // T.C: O(n log n)
    // S.C: O(n)

    long long maxProduct(vector<int>& nums) {
        vector<long long> arr;

        for (int num : nums) {
            arr.push_back(abs((long long)num));
        }

        sort(arr.rbegin(), arr.rend());

        return 100000LL * arr[0] * arr[1];
    }
};

// Approach-2 (Single Traversal - Two Largest Absolute Values)
// T.C: O(n)
// S.C: O(1)

class Solution2 {

public:
    long long maxProduct(vector<int>& nums) {
        long long max1 = 0;
        long long max2 = 0;

        for (int num : nums) {
            long long value = abs((long long)num);

            if (value >= max1) {
                max2 = max1;
                max1 = value;
            }
            else if (value > max2) {
                max2 = value;
            }
        }

        return 100000LL * max1 * max2;
    }
};
