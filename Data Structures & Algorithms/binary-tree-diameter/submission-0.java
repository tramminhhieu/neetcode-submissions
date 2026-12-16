class Solution {
    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    // Trả về chiều cao (số node trên đường đi xuống dài nhất) của node
    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        // Đường đi bẻ cong tại node này: số cạnh = left + right
        diameter = Math.max(diameter, leftHeight + rightHeight);

        // Trả lên cho cha: chỉ chọn 1 nhánh dài hơn, cộng 1 cạnh nối lên cha
        return 1 + Math.max(leftHeight, rightHeight);
    }
}