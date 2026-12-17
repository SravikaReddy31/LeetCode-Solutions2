
class Solution {
    public int[] findOrder(int n, int[][] mat) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < mat.length; i++) {
            adj.get(mat[i][1]).add(mat[i][0]);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        int in_deg[] = new int[adj.size()];
        for(ArrayList<Integer> al : adj) {
            for(int i : al) {
                in_deg[i]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < adj.size(); i++) {
            if(in_deg[i] == 0) {
                q.add(i);
            }
        }
        while(!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);
            for(int i : adj.get(node)) {
                in_deg[i]--;
                if(in_deg[i] == 0) {
                    q.add(i);
                }
            }
        }
        if(ans.size() != n) {
            return new int[0];
        }
        int res[] = new int[n];
        for(int i = 0; i < n; i++) {
            res[i] = ans.get(i);
        }
        return res;
    }
}
