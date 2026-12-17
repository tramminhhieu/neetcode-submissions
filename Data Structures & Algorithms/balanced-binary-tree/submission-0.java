class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    // Trả về chiều cao của node nếu subtree cân bằng, ngược lại trả về -1
    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = height(node.left);
        if (leftHeight == -1) return -1;   // con trái đã mất cân bằng -> dừng sớm

        int rightHeight = height(node.right);
        if (rightHeight == -1) return -1;  // con phải đã mất cân bằng -> dừng sớm

        // Chênh lệch quá 1 -> node này mất cân bằng
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        return 1 + Math.max(leftHeight, rightHeight);
    }
}