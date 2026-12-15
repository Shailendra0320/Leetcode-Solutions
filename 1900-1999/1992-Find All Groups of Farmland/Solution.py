
from collections import deque


class Solution:

    # Approach-1: Iterative DFS (Connected Components)
    # T.C: O(m * n)
    # S.C: O(m * n)

    def findFarmland(self, land: List[List[int]]) -> List[List[int]]:

        m = len(land)
        n = len(land[0])

        visited = [[False] * n for _ in range(m)]

        result = []

        directions = [
            (-1, 0),
            (1, 0),
            (0, -1),
            (0, 1)
        ]

        for i in range(m):

            for j in range(n):

                if land[i][j] == 1 and not visited[i][j]:

                    minRow = maxRow = i
                    minCol = maxCol = j

                    queue = deque([(i, j)])
                    visited[i][j] = True

                    while queue:

                        r, c = queue.popleft()

                        minRow = min(minRow, r)
                        minCol = min(minCol, c)

                        maxRow = max(maxRow, r)
                        maxCol = max(maxCol, c)

                        for dr, dc in directions:

                            nr = r + dr
                            nc = c + dc

                            if (0 <= nr < m and
                                0 <= nc < n and
                                land[nr][nc] == 1 and
                                not visited[nr][nc]):

                                visited[nr][nc] = True
                                queue.append((nr, nc))

                    result.append([
                        minRow, minCol, maxRow, maxCol
                    ])

        return result


class Solution2:

    # Approach-2: Top-Left Corner Detection + Boundary Traversal
    # T.C: O(m * n)
    # S.C: O(1) auxiliary space (excluding output)

    def findFarmland(self, land: List[List[int]]) -> List[List[int]]:

        m = len(land)
        n = len(land[0])

        result = []

        for i in range(m):

            for j in range(n):

                # Detect the top-left corner.
                if (land[i][j] == 1 and
                    (i == 0 or land[i - 1][j] == 0) and
                    (j == 0 or land[i][j - 1] == 0)):

                    bottom = i
                    right = j

                    # Find bottom boundary.
                    while (bottom + 1 < m and
                           land[bottom + 1][j] == 1):

                        bottom += 1

                    # Find right boundary.
                    while (right + 1 < n and
                           land[i][right + 1] == 1):

                        right += 1

                    result.append([
                        i, j, bottom, right
                    ])

        return result
