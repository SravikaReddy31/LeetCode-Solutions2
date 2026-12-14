class Solution {
    public String orderlyQueue(String s, int k) {
        if(k>1) {
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            return new String(arr);
        }
        String ans = s;
        int n = s.length();
        s = s+s;
        int i=1;
        while(i<n) {
            String s2 = s.substring(i, i+n);
            int cmp = s.compareTo(s2);
            if(cmp>0) {
                ans = s2;
            }
            i++;
        }
        return ans;
    }
}