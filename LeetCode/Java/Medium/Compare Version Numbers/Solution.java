class Solution {
    public int compareVersion(String v1, String v2) {
        int i = 0;
        int j = 0;
        while(i<v1.length() || j<v2.length()) {
            int s1 = i;
            int s2 = j;
            while(i<v1.length() && v1.charAt(i) != '.') {
                i++;
            }
            while(j<v2.length() && v2.charAt(j) != '.') {
                j++;
            }
            int a;
            int b;
            if(s1 == i) {
                a = 0;
            } else 
                a = Integer.parseInt(v1.substring(s1, i));
            if(s2 == j) {
                b = 0;
            } else 
                b = Integer.parseInt(v2.substring(s2, j));
            if(a > b) {
                return 1;
            } else if(a < b) {
                return -1;
            }
            i++;
            j++;
        }
        return 0;
    }
}