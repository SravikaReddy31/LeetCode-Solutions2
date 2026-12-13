class Solution {
    public int[] plusOne(int[] arr) {
        int carry = 1;
        int j=arr.length-1;
        while(j>=0) {
            arr[j] += carry;
            if(arr[j] < 10) {
                return arr;
            }
            arr[j]=0;
            carry = 1;
            j--;
        }
        int[] arr2 = new int[arr.length+1];
        arr2[0] = 1;
        return arr2;
    }
}