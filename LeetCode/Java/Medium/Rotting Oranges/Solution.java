class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int minutes = 0;
        int fresh = 0;
        int m = grid.length;
        int n = grid[0].length;
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(grid[i][j] == 2) {
                    int[] arr = {i,j};
                    q.add(arr);
                }
                if(grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        if(fresh == 0) {
            return 0;
        }
        if(q.isEmpty()) {
            return -1;
        }
        int[][] dir = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i=0;i<size;i++) {
                int[] curr = q.poll();
                for(int d_arr[] : dir) {
                    int new_i = curr[0]+d_arr[0];
                    int new_j = curr[1]+d_arr[1];
                    if(new_i >= 0 && new_i < grid.length 
                        && new_j >= 0 && new_j < grid.length
                        && grid[new_i][new_j] == 1) {
                            grid[new_i][new_j] = 2;
                            fresh--;
                            q.add(new int[]{new_i, new_j});
                     }
                }
            }
            minutes++;
        }
        if(fresh > 0) {
            return -1;
        }
        return minutes-1;
    }
}