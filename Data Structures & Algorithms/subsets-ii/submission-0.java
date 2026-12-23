class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);                                // CHÌA KHÓA 1: gom số trùng cạnh nhau
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start,
                           List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));                // mọi nút đều là một tập con

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue; // CHÌA KHÓA 2: skip trùng cùng tầng

            path.add(nums[i]);                            // choose
            backtrack(nums, i + 1, path, result);         // explore: mỗi phần tử dùng 1 lần
            path.remove(path.size() - 1);                 // un-choose
        }
    }
}