class Solution {
    public void solve(char[][] board) {
        int rows = board.length, cols = board[0].length;

        // Bước 1: đánh dấu mọi 'O' nối với biên thành 'T' (an toàn)
        for (int r = 0; r < rows; r++) {
            markSafe(board, r, 0);          // cột trái
            markSafe(board, r, cols - 1);   // cột phải
        }
        for (int c = 0; c < cols; c++) {
            markSafe(board, 0, c);          // hàng trên
            markSafe(board, rows - 1, c);   // hàng dưới
        }

        // Bước 2: 'O' còn lại bị bao vây → 'X'; 'T' khôi phục → 'O'
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == 'T') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private void markSafe(char[][] board, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
                || board[r][c] != 'O') {   // chữ 'O', KHÔNG phải số '0'
            return;
        }
        board[r][c] = 'T';   // đánh dấu NGAY trước khi đệ quy
        markSafe(board, r + 1, c);
        markSafe(board, r - 1, c);
        markSafe(board, r, c + 1);
        markSafe(board, r, c - 1);
    }
}