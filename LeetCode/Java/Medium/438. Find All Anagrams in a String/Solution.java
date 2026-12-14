class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> al = new ArrayList<>();
        if(s.length()<p.length()) {
            return al;
        }
        int[] freq = new int[26];
        int[] s_freq = new int[26];
        for(int i=0;i<p.length();i++) {
            s_freq[s.charAt(i) - 'a']++;
            freq[p.charAt(i) - 'a']++;
        }
        for(int i=0;i<=s.length()-p.length();i++) {
           if(Arrays.equals(s_freq, freq)) {
                al.add(i);
           }
           if(i<s.length()-p.length()) {
           s_freq[s.charAt(i+p.length())-'a']++;
           s_freq[s.charAt(i)-'a']--;}
        }
        return al;
    }
}