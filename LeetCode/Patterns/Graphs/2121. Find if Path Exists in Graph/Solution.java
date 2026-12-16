
class Solution {
    boolean[] vis;
    boolean ans = false;
    void dfs(int node, ArrayList<ArrayList<Integer>> al, int dest) {
        if(vis[node]) {
            return;
        }
        if(ans == true) {
            return;
        }
        if(node == dest) {
            ans = true;
            return;
        }
        vis[node] = true;
        for(int i : al.get(node)) {
            if(!vis[i]) {
                dfs(i, al, dest);
            }
        }
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        vis = new boolean[n];
        for(int arr[] : edges) {
            int u = arr[0];
            int v = arr[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        dfs(source, adj, destination);
        return ans;
    }
}
