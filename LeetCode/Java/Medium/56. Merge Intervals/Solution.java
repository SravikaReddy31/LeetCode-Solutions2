class Solution {
    public int[][] merge(int[][] nums) {
        Arrays.sort(nums, ((a,b) ->(a[0]-b[0])));
        ArrayList<int[]> al = new ArrayList<>();
        al.add(nums[0]);
        for(int i=1;i<nums.length;i++) {
            int start = nums[i][0];
            int end = nums[i][1];
            if(al.get(al.size()-1)[1] >= start) {
                al.get(al.size() - 1)[1] = Math.max(al.get(al.size() - 1)[1], end);
            } else {
                al.add(nums[i]);
            }
        }
        return al.toArray(new int[al.size()][]);
        //Arrays.sort(nums, (a,b)->Integer.compare(a[0], b[0]));
    }
}