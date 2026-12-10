class Solution {
    public String longestPalindrome(String s) {
        String ans = s.substring(0, 1);
        for(int i=0;i<s.length();i++) {
            for(int j=i+1;j<s.length();j++) {
                if(s.charAt(i) == s.charAt(j)) {
                    StringBuilder sb = new StringBuilder(s.substring(i, j+1));
                    
                    StringBuilder rev = sb.reverse();
                    if(sb.equals(rev)) {
                        s = sb.toString();
                    }
                }
            }
        }
        return s;
    }
}