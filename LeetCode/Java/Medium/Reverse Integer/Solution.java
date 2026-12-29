class Solution {
    public int reverse(int x) {
        int temp = x;
        int rev = 0;
        while(x != 0) {
            int rem = x % 10;
            rev = rev * 10 + rem;
            x /= 10;
        }
        if(temp < 0) {
            return -(-rev);
        }
        return rev;
    }
}