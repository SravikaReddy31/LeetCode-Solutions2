class Solution {
    int[] parent;
    public int find(int x) {
        if(x != parent[x]) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    public void unionSet(int x, int y) {
        int rootx = find(x);
        int rooty = find(y);
        if(rootx != rooty) {
            parent[rootx] = rooty;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int ans = -1;
        parent = new int[edges.length + 1];
        for(int i = 1; i <= edges.length; i++) {
            parent[i] = i;
        }
        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int rootx = find(u);
            int rooty = find(v);
            if(rootx == rooty) {
                ans = i;
                break;
            }
            unionSet(u, v);
        }
        return edges[ans];
    }
}
