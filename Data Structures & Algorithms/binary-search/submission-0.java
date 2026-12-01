class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        // <= vì khi left == right vẫn còn 1 phần tử chưa kiểm tra
        while (left <= right) {
            // Tránh overflow khi left + right vượt Integer.MAX_VALUE
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;   // target nằm bên phải mid
            } else {
                right = mid - 1;  // target nằm bên trái mid
            }
        }
        return -1; // khoảng tìm kiếm rỗng (left > right), không có target
    }
}