class Solution {
    public boolean backspaceCompare(String s, String t) {
        int c1 = 0, c2=0;
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for(int i=s.length()-1;i>=0;i--) {
            if(s.charAt(i)=='#') {
                c1++;
            } else {
                if(c1>0) {
                    c1--;
                    continue;
                }
                    sb1.append(s.charAt(i));
            }
        }
        for(int i=t.length()-1;i>=0;i--) {
            if(t.charAt(i)=='#') {
                c2++;
            } else {
                if(c2>0) {
                    c2--;
                    continue;
                }
                    sb2.append(t.charAt(i));
            }
        }
        return sb1.toString().equals(sb2.toString());
    }
}