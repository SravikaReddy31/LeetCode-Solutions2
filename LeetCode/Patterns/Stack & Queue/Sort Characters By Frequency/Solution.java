class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1); //accessing each and every character and put into hashmap
        }
        ArrayList<Character> al = new ArrayList<>(map.keySet());
        Collections.sort(al, (a, b)->(map.get(b)-map.get(a)));
        String ans = "";
        for(Character ch : al) {
            int freq = map.get(ch);
            for(int i=0;i<freq;i++) {
                ans += ch;
            }
        }
        return ans;
    }
}

















/* for(int i=0;i<s.length();i++) {
            ch = s.charAt(i);
            if(map.containsKey(ch)) {
                int freq = map.get(ch);
                freq+=1;
                map.put(ch, freq);
            }
            map.put(ch,1);
        } */