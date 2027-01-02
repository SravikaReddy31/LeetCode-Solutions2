class Solution {
    public int findDuplicate(int[] nums) {
        int i=0;
        int ans = 0;
        for(int j=0;j<nums.length;j++) {
            if(nums[i] != nums[j]) {
                i++;
            } else {
                ans = nums[j];
            }
        }
        return ans;
    }
}