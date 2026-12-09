class Solution {
    public String breakPalindrome(String palindrome) {
        int n = palindrome.length();
        if(n == 1 || n == 0) {
            return "";
        }
        char[] arr = s.toCharArray();
        for(int i=0;i<n/2;i++) {
            if(arr[i] != 'a') {
                arr[i] = 'a';
                return new String(arr);
            }
        }
        arr[arr.length-1] = 'b';
        return new String(arr);
       /*  StringBuilder sb = new StringBuilder(palindrome);
        for(int i=0;i<n/2;i++) {
            if(sb.charAt(i) != 'a') {
                sb.setCharAt(i, 'a');
                return sb.toString();
            }
        }
        sb.
        return sb.toString(); */
    }
}