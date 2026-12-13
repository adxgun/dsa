class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        if (grid[0][0] == 1 || grid[rows - 1][cols - 1] == 1) return -1;

        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[rows][cols];
        queue.offer(new int[]{0, 0});
        visited[0][0] = true;

        int[][] directions = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}, {1, 1}, {-1, 1}, {1, -1}, {-1, -1}};
        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                if (cur[0] == rows - 1 && cur[1] == cols - 1) return steps + 1;

                for (int[] dir : directions) {
                    int nr = dir[0] + cur[0], nc = dir[1] + cur[1];
                    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || grid[nr][nc] == 1 || visited[nr][nc]) continue;
                    
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
            steps++;
        }

        return -1;
    }
}