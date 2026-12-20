
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Brute Force with Running Minimum and Maximum)
    // T.C: O(n^2)
    // S.C: O(1)

    long long subArrayRanges(vector<int>& nums) {
        int n = nums.size();
        long long answer = 0;

        for (int left = 0; left < n; left++) {
            int minValue = nums[left];
            int maxValue = nums[left];

            for (int right = left; right < n; right++) {
                minValue = min(minValue, nums[right]);
                maxValue = max(maxValue, nums[right]);

                answer += (long long)maxValue - minValue;
            }
        }

        return answer;
    }
};


// Approach-2 (Monotonic Stack + Contribution Technique)
// T.C: O(n)
// S.C: O(n)

class Solution2 {

private:

    // Sum of maximum elements of all subarrays.
    long long sumOfMaximums(vector<int>& nums) {
        int n = nums.size();
        stack<int> st;
        long long total = 0;

        for (int right = 0; right <= n; right++) {

            while (!st.empty() &&
                   (right == n || nums[st.top()] <= nums[right])) {

                int mid = st.top();
                st.pop();

                int left = st.empty() ? -1 : st.top();

                long long leftCount = mid - left;
                long long rightCount = right - mid;

                total += 1LL * nums[mid] * leftCount * rightCount;
            }

            if (right < n) {
                st.push(right);
            }
        }

        return total;
    }

    // Sum of minimum elements of all subarrays.
    long long sumOfMinimums(vector<int>& nums) {
        int n = nums.size();
        stack<int> st;
        long long total = 0;

        for (int right = 0; right <= n; right++) {

            while (!st.empty() &&
                   (right == n || nums[st.top()] >= nums[right])) {

                int mid = st.top();
                st.pop();

                int left = st.empty() ? -1 : st.top();

                long long leftCount = mid - left;
                long long rightCount = right - mid;

                total += 1LL * nums[mid] * leftCount * rightCount;
            }

            if (right < n) {
                st.push(right);
            }
        }

        return total;
    }

public:

    long long subArrayRanges(vector<int>& nums) {
        return sumOfMaximums(nums) - sumOfMinimums(nums);
    }
};
