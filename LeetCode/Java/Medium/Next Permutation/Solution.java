class Solution {
    public void nextPermutation(int[] arr) {
        int idx = -1;
        for(int i=arr.length-1;i>0;i--) {
            if(arr[i] > arr[i-1]) {
                idx = i-1;
                int val = arr[i-1];
                for(int j=arr.length-1;j>=0;j--) {
                    if(arr[j] > val) {
                        int temp = arr[j];
                        arr[j] = val;
                        arr[idx] = temp;
                        break;
                    }
                }
                break;
            }
        }
        int j = arr.length-1;
        idx++;
        while(idx < j) {
            int temp = arr[j];
            arr[j] = arr[idx];
            arr[idx] = temp;
            idx++;j--;
        }
    }
}