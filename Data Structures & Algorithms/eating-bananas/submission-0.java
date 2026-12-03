class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // Khoảng đáp án: [1, max(piles)]
        int left = 1;
        int right = 0;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        // Template "tìm biên": thu hẹp đến khi left == right
        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canFinish(piles, h, mid)) {
                right = mid;        // mid kịp → thử tốc độ nhỏ hơn, nhưng GIỮ mid
            } else {
                left = mid + 1;     // mid quá chậm → bỏ mid và mọi tốc độ nhỏ hơn
            }
        }
        return left;
    }

    // Với tốc độ k, có ăn hết trong h giờ không?
    private boolean canFinish(int[] piles, int h, int k) {
        long hours = 0;   // long: tổng giờ có thể tới 10^13, tràn int
        for (int pile : piles) {
            // Làm tròn lên ⌈pile / k⌉ bằng số nguyên, không dùng double
            hours += (pile + k - 1) / k;
            if (hours > h) {
                return false; // dừng sớm, không cần cộng tiếp
            }
        }
        return true;
    }
}