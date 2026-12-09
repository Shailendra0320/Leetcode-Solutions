
class Solution:

    # Approach-1 (DFS + Graph Reachability)
    # T.C: O(26 * (26 + M) + (N - K + 1) * K)
    # S.C: O(26 * 26 + M)

    def matchReplacement(
        self, s: str, sub: str, mappings: list[list[str]]
    ) -> bool:

        graph = [[] for _ in range(26)]

        for old, new in mappings:
            graph[ord(old) - ord('a')].append(
                ord(new) - ord('a')
            )

        reachable = [[False] * 26 for _ in range(26)]

        def dfs(u, source, visited):
            visited[u] = True
            reachable[source][u] = True

            for v in graph[u]:
                if not visited[v]:
                    dfs(v, source, visited)

        for i in range(26):
            dfs(i, i, [False] * 26)

        n, k = len(s), len(sub)

        for i in range(n - k + 1):
            match = True

            for j in range(k):
                source = ord(sub[j]) - ord('a')
                target = ord(s[i + j]) - ord('a')

                if not reachable[source][target]:
                    match = False
                    break

            if match:
                return True

        return False


class Solution2:

    # Approach-2 (Floyd-Warshall + Transitive Closure)
    # T.C: O(26^3 + M + (N - K + 1) * K)
    # S.C: O(26 * 26)

    def matchReplacement(
        self, s: str, sub: str, mappings: list[list[str]]
    ) -> bool:

        reachable = [[False] * 26 for _ in range(26)]

        for i in range(26):
            reachable[i][i] = True

        for old, new in mappings:
            u = ord(old) - ord('a')
            v = ord(new) - ord('a')

            reachable[u][v] = True

        for k in range(26):
            for i in range(26):
                for j in range(26):
                    reachable[i][j] = (
                        reachable[i][j] or
                        (reachable[i][k] and reachable[k][j])
                    )

        n, m = len(s), len(sub)

        for i in range(n - m + 1):
            match = True

            for j in range(m):
                source = ord(sub[j]) - ord('a')
                target = ord(s[i + j]) - ord('a')

                if not reachable[source][target]:
                    match = False
                    break

            if match:
                return True

        return False
