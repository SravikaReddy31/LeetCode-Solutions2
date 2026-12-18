class Solution {
    public int romanToInt(String s) {
        int[] value = {1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000};
        String[] symbol = {"I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"};
        int ans = 0;
        int idx = 0; 
        for (int i = value.length - 1; i >= 0; i--) {
            while (s.startsWith(symbol[i], idx)) {
                ans += value[i];
                idx += symbol[i].length();
            }
        }
        return ans;
    }
}