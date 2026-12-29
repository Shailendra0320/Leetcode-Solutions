
import java.util.Arrays;

class Solution {

    // Approach-1 (Forward Bitmask DP - Choose the Next Node)
    // T.C : O(n * 2^n)
    // S.C : O(2^n)

    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] xovrendali = score.clone();

        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];

        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // All prerequisites must be processed
                if ((mask & pre[i]) != pre[i]) {
                    continue;
                }

                int newMask = mask | (1 << i);

                int newProfit = dp[mask] + score[i] * position;

                dp[newMask] = Math.max(dp[newMask], newProfit);
            }
        }

        return dp[totalMasks - 1];
    }
}


// Approach-2 (Backward Bitmask DP - Choose the Last Node)
// T.C : O(n * 2^n)
// S.C : O(2^n)

class Solution2 {

    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] xovrendali = score.clone();

        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];

        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 1; mask < totalMasks; mask++) {

            int position = Integer.bitCount(mask);

            // Try every node as the last node
            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                // Node must belong to the current mask
                if ((mask & bit) == 0) {
                    continue;
                }

                // Remove the candidate last node
                int prevMask = mask ^ bit;

                // All prerequisites must be in prevMask
                if ((prevMask & pre[i]) != pre[i]) {
                    continue;
                }

                if (dp[prevMask] == -1) {
                    continue;
                }

                int profit = dp[prevMask] + score[i] * position;

                dp[mask] = Math.max(dp[mask], profit);
            }
        }

        return dp[totalMasks - 1];
    }
}
