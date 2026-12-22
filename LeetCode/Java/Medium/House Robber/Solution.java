class Solution {
    int[]
    int find(int[] nums, int idx) {
        if(idx >= nums.length) {
            return 0;
        }
        int pick = nums[idx] + find(nums, idx+2);
        int not_pick = find(nums, idx+1);
        return Math.max(pick, not_pick);
    }
    public int rob(int[] nums) {
        return find(nums, 0);
    }
}