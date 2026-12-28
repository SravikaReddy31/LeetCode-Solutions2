class Solution {
    public int countPrimes(int n) {
        boolean isPrime = false;
        int count = 0;
        for(int i=2;i*i<=n;i++) {
            if(n % i != 0) {
                isPrime = true;
                count++;
            }
        }
        return count;
    }
}