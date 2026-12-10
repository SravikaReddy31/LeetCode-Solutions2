class Solution {
    public String reverseWords(String s) {
        int start = 0;
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<=s.length();i++) {
            if(i == s.length() || s.charAt(i) == ' ') {
                StringBuilder sb2 = new StringBuilder(s.substring(start, i));
                sb.append(sb2.reverse());
                if(i<s.length()) {
                    sb.append(" ");
                }
                start = i+1;
            }
        }
        return sb.toString();
    }
}