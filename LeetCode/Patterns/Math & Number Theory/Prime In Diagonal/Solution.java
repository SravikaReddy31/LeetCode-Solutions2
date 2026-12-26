class Solution {
    public int diagonalPrime(int[][] nums) {
        int max = 0;
        for(int i=0;i<nums.length;i++) {
            for(int j=0;j<nums[0].length;j++) {
                if(i==j) {
                    if(nums[i][j] > 1 && )
                    max = Math.max(max, nums[i][j]);
                }
            }
        }
        return max;
    }
}