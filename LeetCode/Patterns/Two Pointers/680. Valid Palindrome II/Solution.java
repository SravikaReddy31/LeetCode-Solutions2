class Solution {
    boolean palindrome(String s, int left, int right) {
        while(left<right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int i=0; 
        int j=s.length()-1;
        while(i<j) {
            if(s.charAt(i) != s.charAt(j)) {
                return palindrome(s, i+1, j) || palindrome(s, i, j-1);
            }
            i++;
            j--;
        }
        return true;
    }
}