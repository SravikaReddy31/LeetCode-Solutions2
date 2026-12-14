class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] arr = new int[nums.length];
        int i=0;
        for(int k=0;k<nums.length;k++) {
            if(nums[k] < pivot) {
                arr[i] = nums[k];
                i++;
            }
        }
        for(int p=0;p<nums.length;p++) {
            if(nums[p] == pivot) {
                arr[i] = nums[p];
                i++;
            }
        }
        for(int q=0;q<nums.length;q++) {
            if(nums[q] > pivot) {
                arr[i] = nums[q];
                i++;
            }
        }
        return arr;
    }
}