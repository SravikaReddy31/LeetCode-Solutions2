class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] arr = new int[n];
        for(int i=0;i<bookings.length;i++) {
            int st = bookings[i][0];
            int en = bookings[i][1];
            int val = bookings[i][2];
            arr[st - 1] += val;
            if(en < n) {
                arr[en] -= val;
            }
        }
        for(int i=1;i<n;i++) {
            arr[i] += arr[i-1];
        }
        return arr;
    }
}