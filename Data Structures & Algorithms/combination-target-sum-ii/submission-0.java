class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates); // CHÌA KHÓA 1: gom số trùng cạnh nhau + cho phép break
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remain, int start,
                           List<Integer> path, List<List<Integer>> result) {
        if (remain == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            // CHÌA KHÓA 2: cùng tầng, giá trị đã thử rồi thì bỏ qua
            if (i > start && candidates[i] == candidates[i - 1]) continue;
            if (candidates[i] > remain) break;          // pruning: số sau còn lớn hơn

            path.add(candidates[i]);                    // choose
            backtrack(candidates, remain - candidates[i], i + 1, path, result); // i+1: mỗi phần tử dùng 1 lần
            path.remove(path.size() - 1);               // un-choose
        }
    }
}