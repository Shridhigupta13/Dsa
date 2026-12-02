
class Solution {
    private static final int[][] DIRS = {
        {-1,0}, {1,0}, {0,-1}, {0,1}
    };

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[][] dist = new int[m][n];
        Queue<int[]> queue = new LinkedList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(mat[i][j] == 0) {
                    dist[i][j] = 0;
                    queue.add(new int[]{i, j});
                } else {
                    dist[i][j] = -1;
                }
            }
        }

        bfs(dist, queue, m, n);

        return dist;
    }

    void bfs(int[][] dist, Queue<int[]> queue, int m, int n) {

        while(!queue.isEmpty()) {
            int[] curr = queue.poll();

            int r = curr[0];
            int c = curr[1];

            for(int[] dir : DIRS) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if(isValid(nr, nc, m, n) && dist[nr][nc] == -1) {
                    dist[nr][nc] = dist[r][c] + 1;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
    }

    boolean isValid(int r, int c, int m, int n) {
        return r >= 0 && r < m && c >= 0 && c < n;
    }
}
