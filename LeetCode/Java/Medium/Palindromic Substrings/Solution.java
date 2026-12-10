class Solution {
     int expand (String s, int i, int j) {
        int count = 0;
        while(i>=0 && j<s.length()) {
            if(s.charAt(i) == s.charAt(j)) {
                count++;
            }
            i--;j++;
        }
        return count;
    } 
    public int countSubstrings(String s) {
        int count = 0;
        for(int i=0;i<s.length();i++) {
            count += expand(s, i, i+1);
            count += expand(s, i, i);
        }
        return count;
    }
}