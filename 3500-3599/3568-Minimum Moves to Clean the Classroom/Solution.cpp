
#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    // Approach-1 (BFS + Bitmasking + Visited State)
    // T.C: O(m * n * energy * 2^L)
    // S.C: O(m * n * energy * 2^L)

    int minMoves(vector<string>& classroom, int energy) {
        int m = classroom.size(), n = classroom[0].size();

        vector<vector<int>> id(m, vector<int>(n, -1));
        int L = 0, sr = 0, sc = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = classroom[i][j];
                if (ch == 'L') id[i][j] = L++;
                else if (ch == 'S') {
                    sr = i;
                    sc = j;
                }
            }
        }

        if (L == 0) return 0;

        int target = (1 << L) - 1;

        vector<vector<vector<vector<bool>>>> visited(
            m, vector<vector<vector<bool>>>(
                n, vector<vector<bool>>(
                    energy + 1, vector<bool>(1 << L, false)
                )
            )
        );

        queue<array<int, 5>> q;
        q.push({sr, sc, energy, 0, 0});
        visited[sr][sc][energy][0] = true;

        int dr[] = {-1, 1, 0, 0};
        int dc[] = {0, 0, -1, 1};

        while (!q.empty()) {
            auto [r, c, e, mask, steps] = q.front();
            q.pop();

            if (mask == target) return steps;
            if (e == 0) continue;

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n)
                    continue;

                char ch = classroom[nr][nc];
                if (ch == 'X') continue;

                int ne = e - 1;
                int nm = mask;

                if (ch == 'R') ne = energy;
                if (ch == 'L') nm |= (1 << id[nr][nc]);

                if (nm == target) return steps + 1;

                if (!visited[nr][nc][ne][nm]) {
                    visited[nr][nc][ne][nm] = true;
                    q.push({nr, nc, ne, nm, steps + 1});
                }
            }
        }

        return -1;
    }
};


// Approach-2 (Optimized BFS + Bitmasking + Maximum Energy Pruning)
// T.C: O(m * n * energy * 2^L)
// S.C: O(m * n * 2^L) for bestEnergy table

class Solution2 {
public:

    int minMoves(vector<string>& classroom, int energy) {
        int m = classroom.size(), n = classroom[0].size();

        vector<vector<int>> id(m, vector<int>(n, -1));
        int L = 0, sr = 0, sc = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = classroom[i][j];
                if (ch == 'L') id[i][j] = L++;
                else if (ch == 'S') {
                    sr = i;
                    sc = j;
                }
            }
        }

        if (L == 0) return 0;

        int target = (1 << L) - 1;

        vector<vector<vector<int>>> bestEnergy(
            m, vector<vector<int>>(
                n, vector<int>(1 << L, -1)
            )
        );

        queue<array<int, 5>> q;
        q.push({sr, sc, energy, 0, 0});
        bestEnergy[sr][sc][0] = energy;

        int dr[] = {-1, 1, 0, 0};
        int dc[] = {0, 0, -1, 1};

        while (!q.empty()) {
            auto [r, c, e, mask, steps] = q.front();
            q.pop();

            if (mask == target) return steps;
            if (e == 0) continue;

            if (e < bestEnergy[r][c][mask]) continue;

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n)
                    continue;

                char ch = classroom[nr][nc];
                if (ch == 'X') continue;

                int ne = e - 1;
                int nm = mask;

                if (ch == 'R') ne = energy;
                if (ch == 'L') nm |= (1 << id[nr][nc]);

                if (nm == target) return steps + 1;

                if (ne <= bestEnergy[nr][nc][nm]) continue;

                bestEnergy[nr][nc][nm] = ne;
                q.push({nr, nc, ne, nm, steps + 1});
            }
        }

        return -1;
    }
};
