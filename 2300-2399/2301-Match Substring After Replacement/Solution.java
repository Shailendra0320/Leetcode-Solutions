
import java.util.*;

class Solution {

    // Approach-1 (DFS + Graph Reachability)
    // T.C: O(26 * (26 + M) + (N - K + 1) * K)
    // S.C: O(26 * 26 + M)

    private List<Integer>[] graph;
    private boolean[][] reachable;

    private void dfs(int u, int source, boolean[] visited) {
        visited[u] = true;
        reachable[source][u] = true;

        for (int v : graph[u]) {
            if (!visited[v]) {
                dfs(v, source, visited);
            }
        }
    }

    public boolean matchReplacement(
        String s, String sub, char[][] mappings
    ) {
        graph = new ArrayList[26];

        for (int i = 0; i < 26; i++) {
            graph[i] = new ArrayList<>();
        }

        for (char[] mapping : mappings) {
            graph[mapping[0] - 'a'].add(mapping[1] - 'a');
        }

        reachable = new boolean[26][26];

        for (int i = 0; i < 26; i++) {
            dfs(i, i, new boolean[26]);
        }

        int n = s.length();
        int k = sub.length();

        for (int i = 0; i <= n - k; i++) {
            boolean match = true;

            for (int j = 0; j < k; j++) {
                int from = sub.charAt(j) - 'a';
                int to = s.charAt(i + j) - 'a';

                if (!reachable[from][to]) {
                    match = false;
                    break;
                }
            }

            if (match) return true;
        }

        return false;
    }
}


// Approach-2 (Floyd-Warshall + Transitive Closure)
// T.C: O(26^3 + M + (N - K + 1) * K)
// S.C: O(26 * 26)

class Solution2 {

    public boolean matchReplacement(
        String s, String sub, char[][] mappings
    ) {
        boolean[][] reachable = new boolean[26][26];

        for (int i = 0; i < 26; i++) {
            reachable[i][i] = true;
        }

        for (char[] mapping : mappings) {
            int u = mapping[0] - 'a';
            int v = mapping[1] - 'a';

            reachable[u][v] = true;
        }

        for (int k = 0; k < 26; k++) {
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < 26; j++) {
                    reachable[i][j] |=
                        reachable[i][k] && reachable[k][j];
                }
            }
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                int from = sub.charAt(j) - 'a';
                int to = s.charAt(i + j) - 'a';

                if (!reachable[from][to]) {
                    match = false;
                    break;
                }
            }

            if (match) return true;
        }

        return false;
    }
}
