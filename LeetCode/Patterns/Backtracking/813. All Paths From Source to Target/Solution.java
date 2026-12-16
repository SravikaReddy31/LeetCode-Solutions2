class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    boolean vis[];
    void dfs(int node,  ArrayList<ArrayList<Integer>> adj, int dest, ArrayList<Integer> al) {
        al.add(node);
        if(vis[node]) {
            return;
        }
        if(node == dest) {
            ans.add(new ArrayList<>(al));
        }
        vis[node] = true;
        for(int i : adj.get(node)) {
            if(!vis[i]) {
                dfs(i, adj, dest, al);
            }
        }
        al.remove(al.size()-1);
        vis[node] = false;
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int source = 0;
        int destination = graph.length-1;
        int n = graph.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<Integer> al = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }
        vis = new boolean[n];
        for(int i=0; i<n; i++) {
            for(int j : graph[i]) {
                adj.get(i).add(j);
            }
        }
        dfs(source, adj, destination, al);
        return ans;
    }
}