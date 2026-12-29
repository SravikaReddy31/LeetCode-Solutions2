class Solution {
    public int reverse(int x) {
        int temp = x;
        int rev = 0;
        while(x != 0) {
            int rem = x % 10;
            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && rem > 7)) {
                return 0;
            }
            // Check for negative overflow before multiplying by 10
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && rem < -8)) {
                return 0;
            }
            rev = rev * 10 + rem;
            x /= 10;
        }
        if(temp < 0) {
            return -(-rev);
        }
        return rev;
    }
}