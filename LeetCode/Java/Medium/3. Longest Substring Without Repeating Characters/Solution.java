class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int right = 0;
        int max = 0;
        while(right<s.length()) {
            if(map.containsKey(s.charAt(right))) {
                int prev = map.get(s.charAt(right));
                if(prev >= left) {
                    left = prev+1;
                }
                map.put(s.charAt(right), right);
            } else {
                map.put(s.charAt(right), right);
            }
            max = Math.max(right-left+1, max);
            right++;
        }
        return max;
        /* HashSet<Character> set = new HashSet<>();
        int left = 0;
        int right = 0;
        int max = 0;
        while(right<s.length()) {
            while(set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            max = Math.max(max, right-left+1);
            right++;
        }
        return max; */
    }
}