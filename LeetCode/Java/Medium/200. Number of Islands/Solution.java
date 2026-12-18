class Solution {
    void dfs (char[][] grid, int row, int col) {
        if(row<0 || col<0 || row>=grid.length || col>=grid[0].length) {
            return;
        }
        if(grid[row][col]=='0') {
            return;
        }
        grid[row][col] = '0';
        dfs(grid, row+1, col);
        dfs(grid, row, col+1);
        dfs(grid, row, col-1);
        dfs(grid, row-1, col);
    }
    public int numIslands(char[][] grid) {
        int land = 0;
        int n = grid.length;
        int m = grid[0].length;
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(grid[i][j] == '1'){
                dfs(grid, i, j);
                land++;}
            }
        }
        return land;
    }
}