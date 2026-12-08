class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] arr = new int[1001];
        for(int i=0;i<trips.length;i++) {
            int start = trips[i][1];
            int end = trips[i][2];
            int inc = trips[i][0];
            arr[start] += inc;
            arr[end] -= inc;
        }
        int sum = 0;
        for(int i=0;i<arr.length;i++) {
            sum += arr[i];
            if(sum > capacity) {
                return false;
            }
        }
        return true;
    }
}