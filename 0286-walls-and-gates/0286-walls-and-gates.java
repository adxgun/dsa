class Solution {
    public void wallsAndGates(int[][] rooms) {
        final int INF = Integer.MAX_VALUE, WALL = -1, GATE = 0;
        final int[][] DIRS = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
        int rows = rooms.length, cols = rooms[0].length;

        Queue<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (rooms[r][c] == GATE) queue.offer(new int[]{r, c, 0});
            }
        }

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int row = cur[0], col = cur[1], distance = cur[2];

            for (int[] dir : DIRS) {
                int nr = row + dir[0], nc = col + dir[1];
                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) continue;
                if (rooms[nr][nc] != INF) continue;

                rooms[nr][nc] = distance + 1;
                queue.offer(new int[]{nr, nc, distance + 1});
            }
        }
    }
}