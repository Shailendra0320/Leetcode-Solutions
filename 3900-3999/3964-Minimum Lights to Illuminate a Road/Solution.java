// Approach-1 (Difference Array + Prefix Sum + Greedy Counting)
// T.C : O(n)
// S.C : O(n)

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Record the illumination range of every existing bulb.
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        // Sentinel to process the final dark segment.
        diff[n]++;

        int coverage = 0;
        int len = 0;
        int ans = 0;

        // Calculate prefix sum and count dark segments.
        for (int i = 0; i <= n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}


// Approach-2 (Difference Array + Greedy Placement)
// T.C : O(n)
// S.C : O(n)

class SolutionGreedy {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Record existing bulb coverage.
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int coverage = 0;
        int nextFree = 0;
        int ans = 0;

        // Step 2: Greedily install additional bulbs.
        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            // Current position is not covered.
            if (coverage == 0 && i >= nextFree) {
                ans++;

                // New bulb covers i, i+1 and i+2.
                nextFree = i + 3;
            }
        }

        return ans;
    }
}