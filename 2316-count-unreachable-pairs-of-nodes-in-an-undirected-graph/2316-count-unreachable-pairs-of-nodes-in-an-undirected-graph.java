class Solution {
    int [] parent;
    int [] size;
    public long countPairs(int n, int[][] edges) {
        parent = new int[n];
        size = new int[n];

        for(int i=0;i<n;i++){
            parent[i] = i;
            size[i] = 1;
        }


        // connect all the connected node
        for(int [] edge : edges){
            union(edge[0],edge[1]);
        }

        long ans = 0;
        long remaining = 0;

        for(int i=0;i<n;i++){
            // choose only parent

            if(parent[i] == i){
                ans +=(long) size[i] * remaining;

                remaining += size[i];
            }
        }
        return ans;

    }

    public int findParent(int x){
        if(x != parent[x]){
            parent[x] = findParent(parent[x]);
        }

        return parent[x];
    }

    public void union(int a,int b){
        int pa = findParent(a);
        int pb = findParent(b);

        if(pa == pb){
            return;
        }

        if(size[pa] < size[pb]){
            parent[pa] = pb;
            size[pb] += size[pa];
        }else{
            parent[pb] = pa;
            size[pa] += size[pb];
        }
    }
}