
import java.util.*;

class Solution {

    // Approach-1: Iterative DFS (Connected Components)
    // T.C: O(m * n)
    // S.C: O(m * n)

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];

        List<int[]> result = new ArrayList<>();

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {

                    int minRow = i;
                    int minCol = j;
                    int maxRow = i;
                    int maxCol = j;

                    Queue<int[]> queue = new LinkedList<>();

                    queue.offer(new int[]{i, j});
                    visited[i][j] = true;

                    while (!queue.isEmpty()) {

                        int[] curr = queue.poll();

                        int r = curr[0];
                        int c = curr[1];

                        minRow = Math.min(minRow, r);
                        minCol = Math.min(minCol, c);

                        maxRow = Math.max(maxRow, r);
                        maxCol = Math.max(maxCol, c);

                        for (int d = 0; d < 4; d++) {

                            int nr = r + dr[d];
                            int nc = c + dc[d];

                            if (nr >= 0 && nr < m &&
                                nc >= 0 && nc < n &&
                                land[nr][nc] == 1 &&
                                !visited[nr][nc]) {

                                visited[nr][nc] = true;
                                queue.offer(new int[]{nr, nc});
                            }
                        }
                    }

                    result.add(new int[]{
                        minRow, minCol, maxRow, maxCol
                    });
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}


// Approach-2: Top-Left Corner Detection + Boundary Traversal
// T.C: O(m * n)
// S.C: O(1) auxiliary space (excluding output)

class Solution2 {

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                // Find the top-left corner of a farmland group.
                if (land[i][j] == 1 &&
                    (i == 0 || land[i - 1][j] == 0) &&
                    (j == 0 || land[i][j - 1] == 0)) {

                    int bottom = i;
                    int right = j;

                    // Find the bottom boundary.
                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {

                        bottom++;
                    }

                    // Find the right boundary.
                    while (right + 1 < n &&
                           land[i][right + 1] == 1) {

                        right++;
                    }

                    result.add(new int[]{
                        i, j, bottom, right
                    });
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
