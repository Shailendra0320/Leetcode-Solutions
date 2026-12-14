
import java.util.*;

class Solution {

    // Approach-1 (2D Dynamic Programming)
    // T.C: O(m * n)
    // S.C: O(m * n)

    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] down = new int[m][n];
        int[][] up = new int[m][n];

        int ans = 0;

        // Count downward pyramids
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                down[i][j] = 1;

                if (i + 1 < m && j - 1 >= 0 && j + 1 < n) {
                    down[i][j] += Math.min(
                        down[i + 1][j - 1],
                        Math.min(
                            down[i + 1][j],
                            down[i + 1][j + 1]
                        )
                    );
                }

                ans += down[i][j] - 1;
            }
        }

        // Count upward pyramids
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                up[i][j] = 1;

                if (i - 1 >= 0 && j - 1 >= 0 && j + 1 < n) {
                    up[i][j] += Math.min(
                        up[i - 1][j - 1],
                        Math.min(
                            up[i - 1][j],
                            up[i - 1][j + 1]
                        )
                    );
                }

                ans += up[i][j] - 1;
            }
        }

        return ans;
    }
}


class Solution2 {

    // Approach-2 (Space Optimized DP - Rolling Array)
    // T.C: O(m * n)
    // S.C: O(n)

    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;

        int[] prev = new int[n];
        int[] curr = new int[n];

        // Count downward pyramids
        for (int i = m - 1; i >= 0; i--) {

            Arrays.fill(curr, 0);

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                curr[j] = 1;

                if (i + 1 < m && j - 1 >= 0 && j + 1 < n) {
                    curr[j] += Math.min(
                        prev[j - 1],
                        Math.min(prev[j], prev[j + 1])
                    );
                }

                ans += curr[j] - 1;
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        // Count upward pyramids
        Arrays.fill(prev, 0);
        Arrays.fill(curr, 0);

        for (int i = 0; i < m; i++) {

            Arrays.fill(curr, 0);

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                curr[j] = 1;

                if (i - 1 >= 0 && j - 1 >= 0 && j + 1 < n) {
                    curr[j] += Math.min(
                        prev[j - 1],
                        Math.min(prev[j], prev[j + 1])
                    );
                }

                ans += curr[j] - 1;
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return ans;
    }
}
