class Solution {
    public int minStoneSum(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<arr.length;i++) {
            pq.offer(arr[i]);
        }
        while(k>0) {
            int x = pq.poll();
            int remaining = x - x/2;
            pq.offer(remaining);
            k--;
        }
        int sum = 0;
        for(int num : pq) {
            sum += num;
        }
        return sum;
    }
}