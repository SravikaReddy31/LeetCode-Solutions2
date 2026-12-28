class Solution {
    public int kthFactor(int n, int k) {
        ArrayList<Integer> al = new ArrayList<>();
        for(int i=1;i<=n/i;i++) {
            if(n % i == 0) {
                al.add(i);
                if( i != n/i) {
                    al.add(n / i);
                }
            }
        }
        Collections.sort(al);
        if(al.size() < k) return -1;
        return al.get(k-1);
    }
}