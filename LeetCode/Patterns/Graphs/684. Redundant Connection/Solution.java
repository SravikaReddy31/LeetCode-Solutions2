class Solution {
    int[] parent;
    public int find(int x) {
        if(x == parent[x]) {
            return x;
        }
        return find(parent[x]);
    }
    public void unionSet(int x, int y) {
        int rootx = find(x);
        int rooty = find(y);
        if(rootx != rooty) {
            parent[rootx] = rooty;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        parent = new int[edges.length+1];
        for(int i = 1; i < parent.length; i++) {
            parent[i] = i;
        }
        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int rootx = find(u);
            int rooty = find(v);
            if(rootx == rooty) {
                return edges[i];
            }
            unionSet(u, v);
        }
        return new int[0];
    }
}