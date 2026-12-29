class Solution {
    private static final int INF = Integer.MAX_VALUE;
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public void islandsAndTreasure(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();

        // Bước 1: đưa TẤT CẢ kho báu vào queue cùng lúc (multi-source)
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0) {
                    queue.offer(new int[]{r, c});
                }
            }
        }

        // Bước 2: BFS loang ra từng vòng
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0], c = cell[1];

            for (int[] d : DIRS) {
                int nr = r + d[0], nc = c + d[1];
                // Chỉ đi vào ô đất CHƯA thăm (còn INF); nước (-1) và kho báu (0) bị loại tự nhiên
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == INF) {
                    grid[nr][nc] = grid[r][c] + 1;   // vừa ghi khoảng cách, vừa đánh dấu đã thăm
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
        // Ô đất không tới được kho báu nào vẫn giữ INF
    }
}