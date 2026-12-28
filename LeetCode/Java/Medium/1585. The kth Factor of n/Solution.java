class Solution {
    public int kthFactor(int n, int k) {
        ArrayList<Integer> al = new ArrayList<>();
        for(int i=1;i<=n;i++) {
            if(n % i == 0) {
                al.add(i);
            }
        }
        Collections.sort(al);
        for(int i=0;i<al.size();i++) {
            if(i == k-1) {
                return al.get(i);
            }
        }
        return -1;
    }
}