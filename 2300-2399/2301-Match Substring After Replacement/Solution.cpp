
#include <bits/stdc++.h>
using namespace std;

class Solution {

    // Approach-1 (DFS + Graph Reachability)
    // T.C: O(26 * (26 + M) + (N - K + 1) * K)
    // S.C: O(26 * 26 + M)

private:
    vector<int> graph[26];
    bool reachable[26][26] = {};

    void dfs(int u, int source, bool visited[]) {
        visited[u] = true;
        reachable[source][u] = true;

        for (int v : graph[u]) {
            if (!visited[v]) {
                dfs(v, source, visited);
            }
        }
    }

public:

    bool matchReplacement(
        string s, string sub, vector<vector<char>>& mappings
    ) {
        for (auto& mapping : mappings) {
            graph[mapping[0] - 'a'].push_back(
                mapping[1] - 'a'
            );
        }

        for (int i = 0; i < 26; i++) {
            bool visited[26] = {};
            dfs(i, i, visited);
        }

        int n = s.size();
        int k = sub.size();

        for (int i = 0; i <= n - k; i++) {
            bool match = true;

            for (int j = 0; j < k; j++) {
                int from = sub[j] - 'a';
                int to = s[i + j] - 'a';

                if (!reachable[from][to]) {
                    match = false;
                    break;
                }
            }

            if (match) return true;
        }

        return false;
    }
};


// Approach-2 (Floyd-Warshall + Transitive Closure)
// T.C: O(26^3 + M + (N - K + 1) * K)
// S.C: O(26 * 26)

class Solution2 {
public:

    bool matchReplacement(
        string s, string sub, vector<vector<char>>& mappings
    ) {
        bool reachable[26][26] = {};

        for (int i = 0; i < 26; i++) {
            reachable[i][i] = true;
        }

        for (auto& mapping : mappings) {
            int u = mapping[0] - 'a';
            int v = mapping[1] - 'a';

            reachable[u][v] = true;
        }

        for (int k = 0; k < 26; k++) {
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < 26; j++) {
                    reachable[i][j] =
                        reachable[i][j] ||
                        (reachable[i][k] && reachable[k][j]);
                }
            }
        }

        int n = s.size();
        int m = sub.size();

        for (int i = 0; i <= n - m; i++) {
            bool match = true;

            for (int j = 0; j < m; j++) {
                int from = sub[j] - 'a';
                int to = s[i + j] - 'a';

                if (!reachable[from][to]) {
                    match = false;
                    break;
                }
            }

            if (match) return true;
        }

        return false;
    }
};
