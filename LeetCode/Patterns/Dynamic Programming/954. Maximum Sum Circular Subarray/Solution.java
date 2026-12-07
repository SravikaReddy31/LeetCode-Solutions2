class Solution {
    public int maxSubarraySumCircular(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int maxcurr = 0;
        int minSum = Integer.MAX_VALUE;;
        int mincurr = 0;
        int total = 0;
        for(int i=0;i<arr.length;i++) {
            total += arr[i];
            maxcurr = Math.max(arr[i], maxcurr+arr[i]);
            maxSum = Math.max(maxcurr, maxSum);
            mincurr = Math.min(arr[i], mincurr+arr[i]);
            minSum = Math.min(mincurr, minSum);
        }
        if(maxSum < 0) {
            return maxSum;
        }
        return Math.max(maxSum, total-minSum);
    }
}