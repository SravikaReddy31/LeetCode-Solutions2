class Solution {
    public String longestPrefix(String s) {
        int[] arr = new int[s.length()];
        int i=1;
        int j=0;
        while(i<s.length()) {
            if(s.charAt(i) == s.charAt(j)) {
                j++;
                arr[i] = j;
                i++;
            } else {
                if(j == 0) {
                    arr[i] = 0;
                    i++;
                } else {
                    j = arr[j-1];
                }
            }
        }
        return s.substring(0, arr[arr.length-1]);
    }
}