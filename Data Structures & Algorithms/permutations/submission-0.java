class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           List<Integer> path, List<List<Integer>> result) {
        if (path.size() == nums.length) {            // đủ n phần tử thì là một hoán vị
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {      // CHÌA KHÓA 1: duyệt từ 0, không có start
            if (used[i]) continue;                   // CHÌA KHÓA 2: bỏ số đã nằm trong path

            used[i] = true;                          // choose
            path.add(nums[i]);
            backtrack(nums, used, path, result);     // explore
            path.remove(path.size() - 1);            // un-choose: khôi phục CẢ HAI
            used[i] = false;
        }
    }
}