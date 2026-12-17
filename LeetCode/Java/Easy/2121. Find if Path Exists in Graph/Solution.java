class Solution {
    boolean[] vis;
    boolean ans = false;
    void dfs(int node, ArrayList<ArrayList<Integer>> adj, int dest) {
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
        for(int x : adj.get(node)) {
            if(!vis[x]) {
                dfs(x, adj, dest);
            }
        }
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        vis = new boolean[n];
        for(int i=0;i<n;i++) {
            al.add(new ArrayList<>());
        }
        for(int arr[] : edges) {
            int u = arr[0];
            int v = arr[1];
            al.get(u).add(v);
            al.get(v).add(u);
        }
        dfs(source, al, destination);
        return ans;
    }
}
