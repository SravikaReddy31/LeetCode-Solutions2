class Solution {
    public String decodeString(String s) {
        Stack<Integer> count = new Stack<>();
        Stack<StringBuilder> str = new Stack<>();
        int num = 0;
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            } else if(ch == '[') {
                count.push(num);
                str.push(sb);
                num = 0;
                sb = new StringBuilder();
            } else if(ch == ']') {
                int n = count.pop();
                StringBuilder prev = str.pop();
                for(int i=0;i<n;i++) {
                    prev.append(sb);
                }
                sb = prev;
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}