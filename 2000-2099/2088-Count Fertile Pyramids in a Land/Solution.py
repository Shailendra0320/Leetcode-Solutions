
class Solution:

    # Approach-1 (2D Dynamic Programming)
    # T.C: O(m * n)
    # S.C: O(m * n)

    def countPyramids(self, grid):
        m, n = len(grid), len(grid[0])

        down = [[0] * n for _ in range(m)]
        up = [[0] * n for _ in range(m)]

        ans = 0

        # Count downward pyramids
        for i in range(m - 1, -1, -1):
            for j in range(n):

                if grid[i][j] == 0:
                    continue

                down[i][j] = 1

                if i + 1 < m and j - 1 >= 0 and j + 1 < n:
                    down[i][j] += min(
                        down[i + 1][j - 1],
                        down[i + 1][j],
                        down[i + 1][j + 1]
                    )

                ans += down[i][j] - 1

        # Count upward pyramids
        for i in range(m):
            for j in range(n):

                if grid[i][j] == 0:
                    continue

                up[i][j] = 1

                if i - 1 >= 0 and j - 1 >= 0 and j + 1 < n:
                    up[i][j] += min(
                        up[i - 1][j - 1],
                        up[i - 1][j],
                        up[i - 1][j + 1]
                    )

                ans += up[i][j] - 1

        return ans


class Solution2:

    # Approach-2 (Space Optimized DP - Rolling Array)
    # T.C: O(m * n)
    # S.C: O(n)

    def countPyramids(self, grid):
        m, n = len(grid), len(grid[0])

        ans = 0

        prev = [0] * n
        curr = [0] * n

        # Count downward pyramids
        for i in range(m - 1, -1, -1):

            curr = [0] * n

            for j in range(n):

                if grid[i][j] == 0:
                    continue

                curr[j] = 1

                if i + 1 < m and j - 1 >= 0 and j + 1 < n:
                    curr[j] += min(
                        prev[j - 1],
                        prev[j],
                        prev[j + 1]
                    )

                ans += curr[j] - 1

            prev = curr

        # Count upward pyramids
        prev = [0] * n

        for i in range(m):

            curr = [0] * n

            for j in range(n):

                if grid[i][j] == 0:
                    continue

                curr[j] = 1

                if i - 1 >= 0 and j - 1 >= 0 and j + 1 < n:
                    curr[j] += min(
                        prev[j - 1],
                        prev[j],
                        prev[j + 1]
                    )

                ans += curr[j] - 1

            prev = curr

        return ans
