class Solution {
    public int[] finalPrices(int[] arr) {
        int[] ans = new int[arr.length];
        for(int i=0;i<arr.length;i++) {
            for(int j=1;j<arr.length;j++) {
                if(j>i && arr[j] <= arr[i]) {
                    ans[i] = arr[i] - arr[j];
                    break;
                } else {
                    ans[i] = arr[i];
                }
            }
        }
        return ans;
    }
}