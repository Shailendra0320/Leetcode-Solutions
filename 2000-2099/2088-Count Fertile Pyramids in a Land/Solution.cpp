
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1 (2D Dynamic Programming)
    // T.C: O(m * n)
    // S.C: O(m * n)

    int countPyramids(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();

        vector<vector<int>> down(m, vector<int>(n, 0));
        vector<vector<int>> up(m, vector<int>(n, 0));

        int ans = 0;

        // Count downward pyramids
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                down[i][j] = 1;

                if (i + 1 < m && j - 1 >= 0 && j + 1 < n) {
                    down[i][j] += min({
                        down[i + 1][j - 1],
                        down[i + 1][j],
                        down[i + 1][j + 1]
                    });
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
                    up[i][j] += min({
                        up[i - 1][j - 1],
                        up[i - 1][j],
                        up[i - 1][j + 1]
                    });
                }

                ans += up[i][j] - 1;
            }
        }

        return ans;
    }
};


class Solution2 {

public:

    // Approach-2 (Space Optimized DP - Rolling Array)
    // T.C: O(m * n)
    // S.C: O(n)

    int countPyramids(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();

        int ans = 0;

        vector<int> prev(n, 0);
        vector<int> curr(n, 0);

        // Count downward pyramids
        for (int i = m - 1; i >= 0; i--) {

            fill(curr.begin(), curr.end(), 0);

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                curr[j] = 1;

                if (i + 1 < m && j - 1 >= 0 && j + 1 < n) {
                    curr[j] += min({
                        prev[j - 1],
                        prev[j],
                        prev[j + 1]
                    });
                }

                ans += curr[j] - 1;
            }

            swap(prev, curr);
        }

        // Count upward pyramids
        fill(prev.begin(), prev.end(), 0);
        fill(curr.begin(), curr.end(), 0);

        for (int i = 0; i < m; i++) {

            fill(curr.begin(), curr.end(), 0);

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                curr[j] = 1;

                if (i - 1 >= 0 && j - 1 >= 0 && j + 1 < n) {
                    curr[j] += min({
                        prev[j - 1],
                        prev[j],
                        prev[j + 1]
                    });
                }

                ans += curr[j] - 1;
            }

            swap(prev, curr);
        }

        return ans;
    }
};
