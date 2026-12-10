class Solution {
    int expand (String s, int i, int j) {
        while(i>=0 && j<s.length()) {
            if(s.charAt(i) != s.charAt(j)) {
                break;
            }
            i--;j++;
        }
        return j-i-1;
    } 
    public String longestPalindrome(String s) {
        int start = 0;
        int max = 0;
        for(int i=0;i<s.length();i++) {
            int even = expand(s,i,i+1);
            int odd = expand(s, i, i);
            int cur_max = Math.max(even, odd);
            if(cur_max>max) {
                max = cur_max;
                start = i -(cur_max-1)/2;
            }
        }
        return s.substring(start, start+max);
    }
}
 /* String ans = s.substring(0, 1); // for length 1 it is the answer 
        for(int i=0;i<s.length();i++) {
            for(int j=i+1;j<s.length();j++) {
                if(s.charAt(i) == s.charAt(j)) { // checking 2 chars 
                    StringBuilder sb = new StringBuilder(s.substring(i, j+1)); // if equal taking chars using substring
                    String s2 = sb.toString(); //converting sb to string because sb modifies original string so if we convert original can be same.
                    StringBuilder rev = sb.reverse(); //storing reversed sb
                    if(s2.equals(rev.toString()) && s2.length() > ans.length()) { // now comparing both original and reversed and checking if they are greater length than ans then s2 = ans
                        ans = s2;
                    }
                }
            }
        }
        return ans; */