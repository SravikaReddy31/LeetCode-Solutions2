class Solution {
    public String countAndSay(int n) {
        String s = "1";
        if(n == 1) {
            return "1";
        }
        for(int i=1;i<n;i++) {
            int left = 0;
            int right = 0;
            int count = 0;
            String ans = "";
            while(right<s.length()) {
                if(s.charAt(right) == s.charAt(left)) {
                    count++;
                    right++;
                } else {
                    ans = ans + count + s.charAt(left);
                    count = 0;
                    left = right;
                }
            }
            ans = ans + count + s.charAt(left);
            s = ans;
        }
        return s;


























        /* for (int i = 1; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            int count = 1;
            for (int j = 1; j < s.length(); j++) {
                if (s.charAt(j) == s.charAt(j - 1)) {
                    count++;
                } 
                else {
                    sb.append(count);
                    sb.append(s.charAt(j - 1));
                    count = 1;
                }
            }
            sb.append(count);
            sb.append(s.charAt(s.length() - 1));
            s = sb.toString();
        } */
        
    }
}
