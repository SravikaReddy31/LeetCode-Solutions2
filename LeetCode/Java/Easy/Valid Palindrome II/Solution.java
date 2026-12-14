class Solution {
    boolean palindrome(String s) {
        int i=0;
        int j=s.length()-1;
        while(i<=j) {
            if(s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        for(int i=0;i<s.length();i++) {
            String sub = s.substring(0, i)+s.substring(i+1,s.length());
            if(palindrome(sub)) return true;
        }
        return false;
    }
}