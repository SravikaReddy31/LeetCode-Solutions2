class Solution {
    public String reverseStr(String s, int k) {
        if(s.length() == 1 || k > s.length()) {
            return s;
        }
        int i=0;
        int j=k-1;
        int len = 2*k;
        char[] arr = s.toCharArray();
        while(i<j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            if(s.length()-1 > len) {
                i=len;
                j=len+1;
                char temp2 = arr[i];
                arr[i] = arr[j];
                arr[j] = temp2;
            }
            i++;
            j--;
        }
        return new String(arr);
    }
}