class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(n, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(int n, int open, int close,
                           StringBuilder sb, List<String> result) {
        if (sb.length() == 2 * n) {              // đủ 2n ký tự thì chắc chắn hợp lệ
            result.add(sb.toString());           // toString() tạo String mới, tự động là bản copy
            return;
        }
        if (open < n) {                          // LUẬT 1: còn dấu mở để dùng
            sb.append('(');                      // choose
            backtrack(n, open + 1, close, sb, result); // explore
            sb.deleteCharAt(sb.length() - 1);    // un-choose
        }
        if (close < open) {                      // LUẬT 2: có dấu mở đang chờ đóng
            sb.append(')');
            backtrack(n, open, close + 1, sb, result);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}