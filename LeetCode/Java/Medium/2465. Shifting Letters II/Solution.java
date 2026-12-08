class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] prefix_diff = new int[n + 1];
        for (int[] shift : shifts) {
            int left = shift[0], right = shift[1], d = shift[2];
            int val = d == 1 ? 1 : -1;
            prefix_diff[left] += val;
            prefix_diff[right + 1] -= val;
        }
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = s.charAt(i) - 'a';
        }
        int diff = 0;
        for (int i = 0; i < n; i++) {
            diff += prefix_diff[i];
            res[i] = (res[i] + diff % 26 + 26) % 26;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append((char) ('a' + res[i]));
        }
        return sb.toString();
    }
}