// Approach-1: Prefix Sum Array
// T.C: O(n)
// S.C: O(n)

class Solution {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();

        vector<long long> prefix(n);
        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        long long totalSum = prefix[n - 1];
        long long minDiff = LLONG_MAX;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            long long leftAvg = prefix[i] / (i + 1);
            long long rightAvg = 0;

            if (i != n - 1) {
                long long rightSum = totalSum - prefix[i];
                rightAvg = rightSum / (n - i - 1);
            }

            long long diff = abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
};


// Approach-2: Running Sum + Total Sum
// T.C: O(n)
// S.C: O(1)

class Solution2 {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();

        long long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long long leftSum = 0;
        long long minDiff = LLONG_MAX;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long long leftAvg = leftSum / (i + 1);
            long long rightAvg = 0;

            if (i != n - 1) {
                long long rightSum = totalSum - leftSum;
                rightAvg = rightSum / (n - i - 1);
            }

            long long diff = abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
};