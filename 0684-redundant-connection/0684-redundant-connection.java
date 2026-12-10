class Solution {
    int [] parent;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n + 1];

        for(int i = 1;i<=n;i++){
            parent[i] = i;
        }

        for(int [] edge : edges){
            int u = edge[0];
            int v = edge[1];

            int pu = findParent(u);
            int pv = findParent(v);

            // if connected means cycle
            if(pu == pv){
                return edge;
            }

            // connect the two nodes
            parent[pu] = pv;
        }

        return new int[0];
    }

    public int findParent(int x){
        if(x != parent[x]){
            parent[x] = findParent(parent[x]);
        }

        return parent[x];
    }
}