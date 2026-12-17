class Solution {
    int max(int[] arr, int start, int end) {
        int high = Integer.MIN_VALUE;
        for(int i=start;i<end;i++) {
            high = Math.max(arr[i], high);
        }
        return high;
    }
    public int[] maxSlidingWindow(int[] arr, int k) {
        int ans[] = new int[arr.length-k+1];
        int start = 0;
        int end = k;
        int idx = 0;
        while(end <= arr.length) {
            ans[idx] = max(arr, start, end);
            start++;
            end++;
            idx++;
        }
        return ans;
    }
}