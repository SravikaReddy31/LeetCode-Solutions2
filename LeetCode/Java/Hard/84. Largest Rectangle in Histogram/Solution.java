class Solution {
    void nse(int[] arr, int[] ans) {
        Stack<Integer> st = new Stack<>();
        int idx = arr.length-1;
        for(int i=arr.length-1;i>=0;i--) {
            while(!st.isEmpty() && arr[i]<=arr[st.peek()]) {
                st.pop();
            }
            if(st.isEmpty()) {
                ans[idx] = arr.length;
            } else {
                ans[idx] = st.peek();
            }
            idx--;
            st.push(i);
        }
    }
    void pse(int[] arr, int[] ans) {
        int idx = 0;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++) {
            while(!st.isEmpty() && arr[i]<=arr[st.peek()]) {
                st.pop();
            }
            if(st.isEmpty()) {
                ans[idx] = arr.length;
            } else {
                ans[idx] = st.peek();
            }
            idx++;
            st.push(i);
        }
    }
    public int largestRectangleArea(int[] arr) {
        int[] nse = new int[arr.length];
        int[] pse = new int[arr.length];
        nse(arr, nse);
        pse(arr, pse);
        int max = 0;
        for(int i=0;i<nse.length;i++) {
            int width = nse[i] - pse[i] - 1;
            int area = width * arr[i];
            max = Math.max(max, area);
        } 
        return max;
    }
}