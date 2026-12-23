class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] dist = new int[m][n];
        for(int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        pq.add(new int[]{0, 0, 0});
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currWt = curr[0];
            int row = curr[1];
            int col = curr[2];
            if(currWt > dist[row][col]) {
                continue;
            }
            for(int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                if(newRow >= 0 && newRow < m && newCol >= 0 && newCol < n) {
                    int adjWt = Math.abs(
                        heights[row][col] -
                        heights[newRow][newCol]
                    );
                    int newWt = Math.max(currWt, adjWt);
                    if(newWt < dist[newRow][newCol]) {
                        dist[newRow][newCol] = newWt;
                        pq.add(new int[]{
                            newWt, newRow, newCol
                        });
                    }
                }
            }
        }
        return dist[m-1][n-1];
    }
}