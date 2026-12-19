class Solution {
    public int goodNodes(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE);
    }

    // maxSoFar: giá trị lớn nhất trên đường đi từ root tới cha của node
    private int dfs(TreeNode node, int maxSoFar) {
        if (node == null) {
            return 0;
        }

        // Node good nếu không có tổ tiên nào lớn hơn nó
        int count = node.val >= maxSoFar ? 1 : 0;

        // Cập nhật max trước khi đi xuống 2 con
        int newMax = Math.max(maxSoFar, node.val);

        return count + dfs(node.left, newMax) + dfs(node.right, newMax);
    }
}