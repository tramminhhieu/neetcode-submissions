class Solution {
    public int findDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) { // add trả về false nếu đã tồn tại
                return num;
            }
        }
        return -1; // không bao giờ xảy ra theo đề
    }
}