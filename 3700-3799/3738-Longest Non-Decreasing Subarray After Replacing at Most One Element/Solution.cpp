
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Prefix + Suffix DP)
    // T.C: O(n)
    // S.C: O(n)

    int maxNonDecreasingLength(vector<int>& nums) {
        int n = nums.size();

        vector<int> left(n, 1);
        vector<int> right(n, 1);

        // Calculate prefix lengths.
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Calculate suffix lengths.
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {
            ans = max(ans, left[i]);

            int L = (i > 0) ? left[i - 1] : 0;
            int R = (i < n - 1) ? right[i + 1] : 0;

            if (i > 0 && i < n - 1 &&
                nums[i - 1] > nums[i + 1]) {

                ans = max(ans, max(L + 1, R + 1));

            } else {
                ans = max(ans, L + 1 + R);
            }
        }

        return ans;
    }
};

// Approach-2 (Brute Force: Check Every Replacement)
// T.C: O(n^2)
// S.C: O(1)

class Solution2 {

public:

    int maxNonDecreasingLength(vector<int>& nums) {
        int n = nums.size();
        int ans = 1;

        // Original longest subarray.
        int current = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                current++;
            } else {
                current = 1;
            }

            ans = max(ans, current);
        }

        // Try replacing each element.
        for (int i = 0; i < n; i++) {

            int L = 0;
            int R = 0;

            // Left non-decreasing run.
            for (int j = i - 1; j > 0; j--) {
                if (nums[j - 1] <= nums[j]) {
                    L++;
                } else {
                    break;
                }
            }

            if (i > 0) L++;

            // Right non-decreasing run.
            for (int j = i + 1; j < n - 1; j++) {
                if (nums[j] <= nums[j + 1]) {
                    R++;
                } else {
                    break;
                }
            }

            if (i < n - 1) R++;

            if (i > 0 && i < n - 1 &&
                nums[i - 1] > nums[i + 1]) {

                ans = max(ans, max(L + 1, R + 1));

            } else {
                ans = max(ans, L + 1 + R);
            }
        }

        return ans;
    }
};
