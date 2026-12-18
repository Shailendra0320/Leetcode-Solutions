
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1: Prefix Sum + Dynamic Programming
    // T.C: O(n^2)
    // S.C: O(n)

    long long minimumCost(
        vector<int>& nums,
        vector<int>& cost,
        int k
    ) {
        int n = nums.size();

        vector<long long> s(n + 1, 0);
        vector<long long> c(n + 1, 0);

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        vector<long long> dp(n + 1, LLONG_MAX);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {

                long long current =
                    dp[j]
                    + s[i] * (c[i] - c[j])
                    + 1LL * k * (c[n] - c[j]);

                dp[i] = min(dp[i], current);
            }
        }

        return dp[n];
    }
};


// Approach-2: Prefix Sum + DP + Monotonic Convex Hull Trick
// T.C: O(n)
// S.C: O(n)

class Solution2 {

    struct Line {
        long long m, b;
    };

    long long evaluate(const Line& line, long long x) {
        return line.m * x + line.b;
    }

    bool isRedundant(
        const Line& l1,
        const Line& l2,
        const Line& l3
    ) {
        __int128 left =
            (__int128)(l3.b - l1.b) * (l1.m - l2.m);

        __int128 right =
            (__int128)(l2.b - l1.b) * (l1.m - l3.m);

        return left <= right;
    }

public:

    long long minimumCost(
        vector<int>& nums,
        vector<int>& cost,
        int k
    ) {
        int n = nums.size();

        vector<long long> s(n + 1, 0);
        vector<long long> c(n + 1, 0);

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        vector<Line> hull(n + 1);

        int head = 0;
        int tail = 0;

        // Initial line: y = 0
        hull[0] = {0, 0};

        vector<long long> dp(n + 1, 0);

        for (int i = 1; i <= n; i++) {

            long long x = s[i];

            // Query minimum value.
            while (head < tail &&
                evaluate(hull[head + 1], x)
                <= evaluate(hull[head], x)) {
                head++;
            }

            dp[i] =
                s[i] * c[i]
                + 1LL * k * c[n]
                + evaluate(hull[head], x);

            // Insert new line:
            // y = (-c[i]) * x + dp[i] - k*c[i]

            Line newLine = {
                -c[i],
                dp[i] - 1LL * k * c[i]
            };

            while (tail - head >= 1 &&
                isRedundant(
                    hull[tail - 1],
                    hull[tail],
                    newLine
                )) {
                tail--;
            }

            hull[++tail] = newLine;
        }

        return dp[n];
    }
};
