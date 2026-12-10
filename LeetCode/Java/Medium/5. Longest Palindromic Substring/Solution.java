class Solution {
    public String longestPalindrome(String s) {
        String ans = s.substring(0, 1);
        for(int i=0;i<s.length();i++) {
            for(int j=i+1;j<s.length();j++) {
                if(s.charAt(i) == s.charAt(j)) {
                    StringBuilder sb = new StringBuilder(s.substring(i, j+1));
                    String s2 = sb.toString();
                    StringBuilder rev = sb.reverse();
                    if(s2.equals(rev.toString()) && s2.length() > ans.length()) {
                        ans = s2;
                    }
                }
            }
        }
        return ans;
    }
}