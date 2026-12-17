class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()); //max heap
        for(int i : nums) {
            pq.add(i);
        }
        while(k!=0) {
            k--;
            pq.poll();
            if(k==1) {
                return pq.peek();
            }
        }
        return pq.peek();
        /* Arrays.sort(nums);
        return nums[nums.length-k]; */
    }
}