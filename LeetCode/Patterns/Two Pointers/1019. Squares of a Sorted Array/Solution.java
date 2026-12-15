class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] ans = new int[nums.length];
        int pos = nums.length-1;
        int right = nums.length-1;
        int left = 0;
        while(left<=right) {
            if(Math.abs(nums[left]) > Math.abs(nums[right])) {
                ans[pos] = nums[left]*nums[left];
                left++;
            } else {
                ans[pos] = nums[right]*nums[right];
                right--;
            }
            pos--;
        }
        return ans;
        /* for(int i=0;i<nums.length;i++) {
            ans[i] = nums[i]*nums[i];
        }
        Arrays.sort(ans);
        return ans; */
    }
}