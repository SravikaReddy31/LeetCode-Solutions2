class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<int []>> al = new ArrayList<>();
        for(int i=0;i<=n;i++) {
            al.add(new ArrayList<>());
        }
        for(int[] e : times) {
            int u = e[0];
            int v = e[1];
            int wt = e[2];
            al.get(u).add(new int[]{v, wt});
        }
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.add(new int[] {0, k});
        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            int curWt = cur[0];
            int curNode = cur[1];
            if(curWt > dist[curNode]) {
                continue;
            }
            for(int[] nei : al.get(curNode)) {
                int adjWt = nei[1];
                int adjNode = nei[0];
                if(curWt + adjWt < dist[adjNode]) {
                    dist[adjNode] = curWt + adjWt;
                    pq.add(new int[] {dist[adjNode], adjNode});
                }
            }
        }
        int max = 0;
        for(int i=1;i<=n;i++) {
            if(dist[i] == Integer.MAX_VALUE) {
                return -1;
            } else {
                max = Math.max(max, dist[i]);
            }
        }
        return max;
    }
}