
from functools import lru_cache


class Solution:

    # Approach-1 (DFS + Memoization + Length Difference)
    # T.C: O(m * n * D)
    # S.C: O(m * n * D)

    def possiblyEquals(self, s1: str, s2: str) -> bool:

        m, n = len(s1), len(s2)

        @lru_cache(None)
        def dfs(i: int, j: int, diff: int) -> bool:

            if i == m and j == n:
                return diff == 0

            # Parse numeric prefixes from s1.
            if i < m and s1[i].isdigit():
                value = 0

                for k in range(i, min(m, i + 3)):
                    if not s1[k].isdigit():
                        break

                    value = value * 10 + int(s1[k])

                    if dfs(k + 1, j, diff + value):
                        return True

            # Parse numeric prefixes from s2.
            if j < n and s2[j].isdigit():
                value = 0

                for k in range(j, min(n, j + 3)):
                    if not s2[k].isdigit():
                        break

                    value = value * 10 + int(s2[k])

                    if dfs(i, k + 1, diff - value):
                        return True

            # s1 is ahead.
            if diff > 0:
                if j < n and s2[j].isalpha():
                    return dfs(i, j + 1, diff - 1)

            # s2 is ahead.
            elif diff < 0:
                if i < m and s1[i].isalpha():
                    return dfs(i + 1, j, diff + 1)

            # Both sides are aligned.
            else:
                if i < m and j < n:
                    if s1[i].isalpha() and s2[j].isalpha():
                        if s1[i] == s2[j]:
                            return dfs(i + 1, j + 1, 0)

            return False

        return dfs(0, 0, 0)


# Approach-2 (Bottom-Up Dynamic Programming)
# T.C: O(m * n * D)
# S.C: O(m * n * D)

class Solution2:

    def possiblyEquals(self, s1: str, s2: str) -> bool:
        m, n = len(s1), len(s2)

        dp = [
            [set() for _ in range(n + 1)]
            for _ in range(m + 1)
        ]

        dp[0][0].add(0)

        for i in range(m + 1):
            for j in range(n + 1):

                for diff in list(dp[i][j]):

                    # Parse numeric prefixes from s1.
                    if i < m and s1[i].isdigit():
                        value = 0

                        for k in range(i, min(m, i + 3)):
                            if not s1[k].isdigit():
                                break

                            value = value * 10 + int(s1[k])
                            dp[k + 1][j].add(diff + value)

                    # Parse numeric prefixes from s2.
                    if j < n and s2[j].isdigit():
                        value = 0

                        for k in range(j, min(n, j + 3)):
                            if not s2[k].isdigit():
                                break

                            value = value * 10 + int(s2[k])
                            dp[i][k + 1].add(diff - value)

                    # s1 is ahead.
                    if diff > 0 and j < n and s2[j].isalpha():
                        dp[i][j + 1].add(diff - 1)

                    # s2 is ahead.
                    elif diff < 0 and i < m and s1[i].isalpha():
                        dp[i + 1][j].add(diff + 1)

                    # Both sides are aligned.
                    elif diff == 0 and i < m and j < n:
                        if s1[i].isalpha() and s2[j].isalpha():
                            if s1[i] == s2[j]:
                                dp[i + 1][j + 1].add(0)

        return 0 in dp[m][n]
