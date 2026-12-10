class Solution {
    public String longestPalindrome(String s) {
        Stri
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++) {
            for(int j=i+1;j<s.length();j++) {
                if(s.charAt(i) == s.charAt(j)) {
                    sb.append(s.substring(i, j+1));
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