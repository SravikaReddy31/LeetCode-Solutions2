class Solution {
    public String customSortString(String order, String s) {
        StringBuilder sb = new StringBuilder();
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++) {
            freq[s.charAt(i)-'a']++;
        }
        for(int i=0;i<order.length();i++) {
            char ch = order.charAt(i);
            int c = freq[ch-'a'];
            for(int j=0;j<c;j++) {
                sb.append(ch);
            }
            freq[ch-'a'] = 0;
        }
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if(freq[ch-'a'] > 0) {
                sb.append(ch);
                freq[ch-'a']--;
            }
        }
        return sb.toString();
    }
}