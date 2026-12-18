class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        Arrays.sort(buses);
        Arrays.sort(passengers);
        int j = 0;
        int count = 0;
        for (int bus : buses) {
            count = 0;
            while (j < passengers.length && passengers[j] <= bus && count < capacity) {
                j++;
                count++;
            }
        }
        int ans;
        if (count < capacity) {
            ans = buses[buses.length - 1];
        } else {
            ans = passengers[j - 1] - 1;
        }
        boolean found = true;
        while (found) {
            found = false;
            for (int i = 0; i < passengers.length; i++) {
                if (passengers[i] == ans) {
                    ans--;
                    found = true;
                    break;
                }
            }
        }
        return ans;
    }
}