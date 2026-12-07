class Solution {
    public int findMin(int[] nums) {
        // find min in rotated sorted array
        // find mid
        // look at the half where end < mid
        // eventually, end > mid, and start > mid

        // if mid is zero then return mid
        if (nums.length < 2) return nums[0];
        int left = 0, right = nums.length - 1;
        int mid = left + (right - left) / 2; //(left + right) / 2;

        while (left < right) {
            mid = (left + right) / 2;
            if (nums[right] < nums[mid]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return nums[left];
    }
}
