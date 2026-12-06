
import java.util.*;

class Solution {

    // Approach-1 (BFS + Bitmasking + Visited State)
    // T.C: O(m * n * energy * 2^L)
    // S.C: O(m * n * energy * 2^L)

    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length, n = classroom[0].length();

        int[][] id = new int[m][n];
        for (int[] row : id) Arrays.fill(row, -1);

        int L = 0, sr = 0, sc = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = classroom[i].charAt(j);
                if (ch == 'L') id[i][j] = L++;
                else if (ch == 'S') {
                    sr = i;
                    sc = j;
                }
            }
        }

        if (L == 0) return 0;

        int target = (1 << L) - 1;

        boolean[][][][] visited =
            new boolean[m][n][energy + 1][1 << L];

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{sr, sc, energy, 0, 0});
        visited[sr][sc][energy][0] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1], e = cur[2];
            int mask = cur[3], steps = cur[4];

            if (mask == target) return steps;
            if (e == 0) continue;

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n)
                    continue;

                char ch = classroom[nr].charAt(nc);
                if (ch == 'X') continue;

                int ne = e - 1;
                int nm = mask;

                if (ch == 'R') ne = energy;
                if (ch == 'L') nm |= 1 << id[nr][nc];

                if (nm == target) return steps + 1;

                if (!visited[nr][nc][ne][nm]) {
                    visited[nr][nc][ne][nm] = true;
                    q.offer(new int[]{nr, nc, ne, nm, steps + 1});
                }
            }
        }

        return -1;
    }
}


// Approach-2 (Optimized BFS + Bitmasking + Maximum Energy Pruning)
// T.C: O(m * n * energy * 2^L)
// S.C: O(m * n * 2^L) for bestEnergy table

class Solution2 {

    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length, n = classroom[0].length();

        int[][] id = new int[m][n];
        for (int[] row : id) Arrays.fill(row, -1);

        int L = 0, sr = 0, sc = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = classroom[i].charAt(j);
                if (ch == 'L') id[i][j] = L++;
                else if (ch == 'S') {
                    sr = i;
                    sc = j;
                }
            }
        }

        if (L == 0) return 0;

        int target = (1 << L) - 1;

        int[][][] bestEnergy = new int[m][n][1 << L];

        for (int[][] row : bestEnergy)
            for (int[] cell : row)
                Arrays.fill(cell, -1);

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{sr, sc, energy, 0, 0});
        bestEnergy[sr][sc][0] = energy;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1], e = cur[2];
            int mask = cur[3], steps = cur[4];

            if (mask == target) return steps;
            if (e == 0) continue;

            // Ignore stale states already dominated by a better state.
            if (e < bestEnergy[r][c][mask]) continue;

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n)
                    continue;

                char ch = classroom[nr].charAt(nc);
                if (ch == 'X') continue;

                int ne = e - 1;
                int nm = mask;

                if (ch == 'R') ne = energy;
                if (ch == 'L') nm |= 1 << id[nr][nc];

                if (nm == target) return steps + 1;

                if (ne <= bestEnergy[nr][nc][nm]) continue;

                bestEnergy[nr][nc][nm] = ne;
                q.offer(new int[]{nr, nc, ne, nm, steps + 1});
            }
        }

        return -1;
    }
}
