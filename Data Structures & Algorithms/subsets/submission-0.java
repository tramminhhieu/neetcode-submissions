class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start,
                           List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));      // CHÌA KHÓA 1: mọi nút đều là đáp án (kể cả [])

        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);                  // choose
            backtrack(nums, i + 1, path, result); // CHÌA KHÓA 2: i + 1, mỗi số dùng 1 lần
            path.remove(path.size() - 1);       // un-choose
        }
    }
}