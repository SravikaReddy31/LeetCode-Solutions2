class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n-k+1];
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (!dq.isEmpty() && dq.peekFirst() <= i-k) {
                dq.pollFirst();
            }
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            if (i >= k-1) {
                ans[i-k+1] = nums[dq.peekFirst()];
            }
        }
        return ans;
    }
}
/* int max(int[] arr, int start, int end) {
        int high = Integer.MIN_VALUE;
        for(int i=start;i<end;i++) {
            high = Math.max(arr[i], high);
        }
        return high;
    } */
/*  int ans[] = new int[arr.length-k+1];
        int start = 0;
        int end = k;
        int idx = 0;
        while(end <= arr.length) {
            ans[idx] = max(arr, start, end);
            start++;
            end++;
            idx++;
        }
        return ans; */
 /* PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<k;i++) {
            pq.add(arr[i]);
        }
        int[] ans = new int[arr.length-k+1];
        for(int i=0;i<=arr.length-k;i++) {
            ans[i] = pq.peek();
            pq.remove(arr[i]);
            if(i+k<arr.length)
            pq.add(arr[i+k]);
        }
        return ans; */