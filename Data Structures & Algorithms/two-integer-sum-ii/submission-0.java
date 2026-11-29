class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                // Đề yêu cầu 1-indexed nên phải cộng 1
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;  // tổng nhỏ -> cần số lớn hơn
            } else {
                right--; // tổng lớn -> cần số nhỏ hơn
            }
        }
        // Đề đảm bảo luôn có đúng 1 đáp án nên không tới được đây
        return new int[]{};
    }
}