class Solution {
    int find(String s1, String s2, int i, int j) {
        if(i == s1.length()) {
            return s2.length() - j;
        }
        if(j == s2.length()) {
            return s1.length() - i;
        }
        if(s1.charAt(i) == s2.charAt(j)) {
            return find(s1, s2, i + 1, j + 1);
        }
        int d1 = 1 + find(s1, s2, i + 1, j);
        int d2 = 1 + find(s1, s2, i, j + 1);
        return Math.min(d1, d2);
    }
    public int minDistance(String word1, String word2) {
        return find(word1, word2, 0, 0);
    }
}