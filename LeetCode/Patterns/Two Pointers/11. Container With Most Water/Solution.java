class Solution {
    public int maxArea(int[] height) {
        int i=0;
        int j=height.length - 1;
        int max = 0;
        while(i<j) {
            int len = Math.min(height[i], height[j]);
            int breadth = j-i;
            int area = len*breadth;
            max = Math.max(max, area);
            if(height[i]>height[j]) {
                j--;
            } else {
                i++;
            }
        }
        return max;
    }
}