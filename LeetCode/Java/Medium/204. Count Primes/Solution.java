class Solution {
    public int countPrimes(int n) {
        int count = 0;
        boolean p = true;
        if(n == 0 || n == 1 || n == 2) {
            return 0;
        }
        for(int i=2;i*i<=n;i++) {
            if(n % i == 0) {
                p=false;
            }
        }
        if(p) {
            count++;
        }
        return count;
    }
}