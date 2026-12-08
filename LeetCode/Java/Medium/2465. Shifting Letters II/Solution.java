class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int[] arr = new int[s.length()];
        for(int i=0;i<shifts.length;i++) {
            int start = shifts[i][0];
            int end = shifts[i][1];
            int dir = shifts[i][2];
            if(dir == 0) {
                dir = -1;
            }
            for(int j=start;j<=end;j++) {
                arr[j] += dir;
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++) {
            int val = s.charAt(i)-'a';
            arr[i] = arr[i] % 26;
            int shift = arr[i];
            if(shift < 0) {
                shift += 26;
            }
            val = (val+shift) % 26;
            sb.append((char)('a' + val));
        }
        return sb.toString();
    }
}