class Solution {
    public int timeRequiredToBuy(int[] arr, int k) {
        Queue<Integer> q = new LinkedList<>();
        int count = 0;
        for(int i=0;i<arr.length;i++) {
            q.add(i);
        }
        while(!q.isEmpty()) {
            int n = q.poll();
            arr[n]--;
            count++;
            if(n == k && arr[n] == 0) {
                return count;
            }
            if(arr[n] > 0) {
                q.add(n);
            }
        }
        return count;
    }
}