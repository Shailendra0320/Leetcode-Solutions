
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1: Iterative DFS (Connected Components)
    // T.C: O(m * n)
    // S.C: O(m * n)

    vector<vector<int>> findFarmland(vector<vector<int>>& land) {

        int m = land.size();
        int n = land[0].size();

        vector<vector<int>> visited(m, vector<int>(n, 0));

        vector<vector<int>> result;

        int dr[] = {-1, 1, 0, 0};
        int dc[] = {0, 0, -1, 1};

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {

                    int minRow = i;
                    int minCol = j;
                    int maxRow = i;
                    int maxCol = j;

                    queue<pair<int, int>> q;

                    q.push({i, j});
                    visited[i][j] = 1;

                    while (!q.empty()) {

                        auto [r, c] = q.front();
                        q.pop();

                        minRow = min(minRow, r);
                        minCol = min(minCol, c);

                        maxRow = max(maxRow, r);
                        maxCol = max(maxCol, c);

                        for (int d = 0; d < 4; d++) {

                            int nr = r + dr[d];
                            int nc = c + dc[d];

                            if (nr >= 0 && nr < m &&
                                nc >= 0 && nc < n &&
                                land[nr][nc] == 1 &&
                                !visited[nr][nc]) {

                                visited[nr][nc] = 1;
                                q.push({nr, nc});
                            }
                        }
                    }

                    result.push_back({
                        minRow, minCol, maxRow, maxCol
                    });
                }
            }
        }

        return result;
    }
};


// Approach-2: Top-Left Corner Detection + Boundary Traversal
// T.C: O(m * n)
// S.C: O(1) auxiliary space (excluding output)

class Solution2 {

public:

    vector<vector<int>> findFarmland(vector<vector<int>>& land) {

        int m = land.size();
        int n = land[0].size();

        vector<vector<int>> result;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                // Detect the top-left corner.
                if (land[i][j] == 1 &&
                    (i == 0 || land[i - 1][j] == 0) &&
                    (j == 0 || land[i][j - 1] == 0)) {

                    int bottom = i;
                    int right = j;

                    // Find bottom boundary.
                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {

                        bottom++;
                    }

                    // Find right boundary.
                    while (right + 1 < n &&
                           land[i][right + 1] == 1) {

                        right++;
                    }

                    result.push_back({
                        i, j, bottom, right
                    });
                }
            }
        }

        return result;
    }
};
