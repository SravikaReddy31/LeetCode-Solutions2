class Solution {
    public int lastStoneWeight(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<arr.length;i++) {
            pq.offer(arr[i]);
        }
        while(pq.size() > 1) {
            int x = pq.poll();
            int y = pq.poll();
            if(x != y) {
                pq.offer(x-y);
            }
        }
        if(pq.isEmpty()) {
            return 0;
        }
        return pq.peek();
    }
}