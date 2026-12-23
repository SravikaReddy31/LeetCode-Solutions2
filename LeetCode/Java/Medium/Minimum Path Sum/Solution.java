class Solution {
    int[][] dp;
    int find(int[][] mat, int m, int n, int i, int j) {
        if(i >= m || j >= n) {
            return Integer.MAX_VALUE;
        }
        if(i == m-1 && j == n-1) {
            return mat[i][j];
        }
        if(dp[i][j] != -1) {
            return dp[i][j];
        }
        int down = find(mat, m, n, i+1, j);
        int right = find(mat, m, n, i, j+1);
        return dp[i][j] = mat[i][j] + Math.min(down, right);
    }
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        dp = new int[m][n];
        for(int[] arr : dp) {
            Arrays.fill(arr, -1);
        }
        return find(grid, m, n, 0, 0);
    }
}