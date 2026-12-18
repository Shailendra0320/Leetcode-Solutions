
import java.util.*;
import java.math.BigInteger;

class Solution {

    // Approach-1: Prefix Sum + Dynamic Programming
    // T.C: O(n^2)
    // S.C: O(n)

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long current =
                    dp[j]
                    + s[i] * (c[i] - c[j])
                    + (long) k * (c[n] - c[j]);

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n];
    }
}


// Approach-2: Prefix Sum + DP + Monotonic Convex Hull Trick
// T.C: O(n)
// S.C: O(n)

class Solution2 {

    private long evaluate(long m, long b, long x) {
        return m * x + b;
    }

    private boolean isRedundant(
        long m1, long b1,
        long m2, long b2,
        long m3, long b3
    ) {
        // Compare cross products using BigInteger
        // to avoid overflow in geometric comparisons.

        BigInteger left =
            BigInteger.valueOf(b3 - b1)
                .multiply(BigInteger.valueOf(m1 - m2));

        BigInteger right =
            BigInteger.valueOf(b2 - b1)
                .multiply(BigInteger.valueOf(m1 - m3));

        return left.compareTo(right) <= 0;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] m = new long[n + 1];
        long[] b = new long[n + 1];

        // Initially, the line is y = 0.
        int head = 0;
        int tail = 0;

        m[0] = 0;
        b[0] = 0;

        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {

            long x = s[i];

            // Query the minimum line value.
            while (head < tail &&
                evaluate(m[head + 1], b[head + 1], x)
                <= evaluate(m[head], b[head], x)) {
                head++;
            }

            dp[i] = s[i] * c[i]
                    + (long) k * c[n]
                    + evaluate(m[head], b[head], x);

            // Insert line:
            // slope = -c[i]
            // intercept = dp[i] - k * c[i]

            long newM = -c[i];
            long newB = dp[i] - (long) k * c[i];

            while (tail - head >= 1 &&
                isRedundant(
                    m[tail - 1], b[tail - 1],
                    m[tail], b[tail],
                    newM, newB
                )) {
                tail--;
            }

            tail++;
            m[tail] = newM;
            b[tail] = newB;
        }

        return dp[n];
    }
}
