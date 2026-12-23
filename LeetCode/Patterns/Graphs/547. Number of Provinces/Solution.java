class Solution {
    boolean[] vis;
    void dfs(int node, ArrayList<ArrayList<Integer>> graph) {
        vis[node] = true;
        for (int neighbor : graph.get(node)) {
            if (!vis[neighbor]) {
                dfs(neighbor, graph);
            }
        }
    }
    public int findCircleNum(int[][] mat) {
        int n = mat.length;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1 && i != j) {
                    graph.get(i).add(j);
                }
            }
        }
        int c = 0;
        vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                c++;
                dfs(i, graph);
            }
        }
        return c;
    }
}
