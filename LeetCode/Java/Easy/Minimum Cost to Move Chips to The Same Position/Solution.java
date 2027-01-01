class Solution {
    public int minCostToMoveChips(int[] position) {
        int min = Integer.MAX_VALUE;
        for(int i=0;i<position.length;i++) {
            if(position[i] < min) {
                min = position[i];
            }
        }
        return min;
    }
}