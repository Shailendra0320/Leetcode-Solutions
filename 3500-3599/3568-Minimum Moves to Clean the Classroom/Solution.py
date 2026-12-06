
from collections import deque


class Solution:

    # Approach-1 (BFS + Bitmasking + Visited State)
    # T.C: O(m * n * energy * 2^L)
    # S.C: O(m * n * energy * 2^L)

    def minMoves(self, classroom: list[str], energy: int) -> int:
        m, n = len(classroom), len(classroom[0])

        litter_id = [[-1] * n for _ in range(m)]
        L = 0
        sr = sc = 0

        for i in range(m):
            for j in range(n):
                ch = classroom[i][j]
                if ch == 'L':
                    litter_id[i][j] = L
                    L += 1
                elif ch == 'S':
                    sr, sc = i, j

        if L == 0:
            return 0

        target = (1 << L) - 1

        visited = [
            [
                [[False] * (1 << L) for _ in range(energy + 1)]
                for _ in range(n)
            ]
            for _ in range(m)
        ]

        q = deque([(sr, sc, energy, 0, 0)])
        visited[sr][sc][energy][0] = True

        directions = [(-1, 0), (1, 0), (0, -1), (0, 1)]

        while q:
            r, c, e, mask, steps = q.popleft()

            if mask == target:
                return steps

            if e == 0:
                continue

            for dr, dc in directions:
                nr, nc = r + dr, c + dc

                if not (0 <= nr < m and 0 <= nc < n):
                    continue

                ch = classroom[nr][nc]
                if ch == 'X':
                    continue

                ne = e - 1
                nm = mask

                if ch == 'R':
                    ne = energy
                if ch == 'L':
                    nm |= 1 << litter_id[nr][nc]

                if nm == target:
                    return steps + 1

                if not visited[nr][nc][ne][nm]:
                    visited[nr][nc][ne][nm] = True
                    q.append((nr, nc, ne, nm, steps + 1))

        return -1


# Approach-2 (Optimized BFS + Bitmasking + Maximum Energy Pruning)
# T.C: O(m * n * energy * 2^L)
# S.C: O(m * n * 2^L) for best_energy table


class Solution2:

    def minMoves(self, classroom: list[str], energy: int) -> int:
        m, n = len(classroom), len(classroom[0])

        litter_id = [[-1] * n for _ in range(m)]
        L = 0
        sr = sc = 0

        for i in range(m):
            for j in range(n):
                ch = classroom[i][j]
                if ch == 'L':
                    litter_id[i][j] = L
                    L += 1
                elif ch == 'S':
                    sr, sc = i, j

        if L == 0:
            return 0

        target = (1 << L) - 1

        best_energy = [
            [[-1] * (1 << L) for _ in range(n)]
            for _ in range(m)
        ]

        q = deque([(sr, sc, energy, 0, 0)])
        best_energy[sr][sc][0] = energy

        directions = [(-1, 0), (1, 0), (0, -1), (0, 1)]

        while q:
            r, c, e, mask, steps = q.popleft()

            if mask == target:
                return steps

            if e == 0:
                continue

            if e < best_energy[r][c][mask]:
                continue

            for dr, dc in directions:
                nr, nc = r + dr, c + dc

                if not (0 <= nr < m and 0 <= nc < n):
                    continue

                ch = classroom[nr][nc]
                if ch == 'X':
                    continue

                ne = e - 1
                nm = mask

                if ch == 'R':
                    ne = energy
                if ch == 'L':
                    nm |= 1 << litter_id[nr][nc]

                if nm == target:
                    return steps + 1

                if ne <= best_energy[nr][nc][nm]:
                    continue

                best_energy[nr][nc][nm] = ne
                q.append((nr, nc, ne, nm, steps + 1))

        return -1
