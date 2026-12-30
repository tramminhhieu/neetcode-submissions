class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();
        int fresh = 0;

        // Bước 1: đưa mọi trái hỏng vào queue + đếm trái tươi
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    fresh++;
                }
            }
        }

        int minutes = 0;
        // Bước 2: BFS theo level; dừng ngay khi hết trái tươi
        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();   // số ô thuộc level hiện tại (chốt TRƯỚC khi offer thêm)
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                for (int[] d : DIRS) {
                    int nr = cell[0] + d[0], nc = cell[1] + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                            && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;      // làm hỏng = đánh dấu đã thăm
                        fresh--;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            minutes++;   // xong một level = trôi qua một phút
        }

        // Bước 3: còn trái tươi → không thể làm hỏng hết
        return fresh == 0 ? minutes : -1;
    }
}