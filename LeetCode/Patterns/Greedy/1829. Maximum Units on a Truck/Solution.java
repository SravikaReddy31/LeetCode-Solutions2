class Solution {
    public int maximumUnits(int[][] boxtypes, int trucksize) {
        Arrays.sort(boxtypes, (a,b)->(b[1]-a[1]));
        int ans = 0;
        for(int i=0;i<boxtypes.length;i++) {
            if(boxtypes[i][0] <= trucksize) {
                ans += boxtypes[i][1] * boxtypes[i][0];
                trucksize -= boxtypes[i][0];
            } else {
                ans += trucksize * boxtypes[i][1];
                return ans;
            }
        }
        return ans;
    }
}