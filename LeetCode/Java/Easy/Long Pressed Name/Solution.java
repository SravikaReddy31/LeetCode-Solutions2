class Solution {
    public boolean isLongPressedName(String name, String typed) {
        int i=0;
        int j=1;
        while(i < name.length() && j<typed.length()) {
            if(name.charAt(i) == typed.charAt(j)) {
                i++;
                j++;
            } else if(typed.charAt(j) == typed.charAt(j-1)) {
                j++;
            } else {
                return false;
            }
        }
        return true;
    }
}