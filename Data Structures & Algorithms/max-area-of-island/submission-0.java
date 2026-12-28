class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {   // int[][] → so với 1, KHÔNG phải '1'
                    maxArea = Math.max(maxArea, dfs(grid, r, c));
                }
            }
        }
        return maxArea;
    }

    // Trả về số ô đất của đảo chứa (r, c), đồng thời dìm cả đảo
    private int dfs(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
                || grid[r][c] != 1) {
            return 0;   // ngoài biên / nước / đã dìm → không đóng góp diện tích
        }
        grid[r][c] = 0;   // dìm NGAY để không bị đếm lại

        return 1                      // chính ô hiện tại
             + dfs(grid, r + 1, c)
             + dfs(grid, r - 1, c)
             + dfs(grid, r, c + 1)
             + dfs(grid, r, c - 1);
    }
}