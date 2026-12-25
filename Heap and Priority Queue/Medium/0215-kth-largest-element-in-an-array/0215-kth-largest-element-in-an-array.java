class Solution {
    public int findKthLargest(int[] nums, int k) {
        if (nums.length < k) {
            return -1;
        }
        Arrays.sort(nums);
        return nums[nums.length-k];
    }
}
