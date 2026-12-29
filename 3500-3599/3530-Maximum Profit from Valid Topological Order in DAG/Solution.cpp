
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (Forward Bitmask DP - Choose the Next Node)
    // T.C : O(n * 2^n)
    // S.C : O(2^n)

    int maxProfit(int n, vector<vector<int>>& edges,
                  vector<int>& score) {

        auto xovrendali = make_tuple(n, edges, score);

        vector<int> pre(n, 0);

        for (auto& edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        vector<int> dp(totalMasks, -1);

        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = __builtin_popcount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Already processed
                if (mask & (1 << i)) {
                    continue;
                }

                // Check all prerequisites
                if ((mask & pre[i]) != pre[i]) {
                    continue;
                }

                int newMask = mask | (1 << i);

                int newProfit = dp[mask] + score[i] * position;

                dp[newMask] = max(dp[newMask], newProfit);
            }
        }

        return dp[totalMasks - 1];
    }
};


// Approach-2 (Backward Bitmask DP - Choose the Last Node)
// T.C : O(n * 2^n)
// S.C : O(2^n)

class Solution2 {

public:

    int maxProfit(int n, vector<vector<int>>& edges,
                  vector<int>& score) {

        auto xovrendali = make_tuple(n, edges, score);

        vector<int> pre(n, 0);

        for (auto& edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        vector<int> dp(totalMasks, -1);

        dp[0] = 0;

        for (int mask = 1; mask < totalMasks; mask++) {

            int position = __builtin_popcount(mask);

            // Try every node as the last node
            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                if ((mask & bit) == 0) {
                    continue;
                }

                // Remove the last node
                int prevMask = mask ^ bit;

                // Check prerequisites
                if ((prevMask & pre[i]) != pre[i]) {
                    continue;
                }

                if (dp[prevMask] == -1) {
                    continue;
                }

                int profit = dp[prevMask] + score[i] * position;

                dp[mask] = max(dp[mask], profit);
            }
        }

        return dp[totalMasks - 1];
    }
};
