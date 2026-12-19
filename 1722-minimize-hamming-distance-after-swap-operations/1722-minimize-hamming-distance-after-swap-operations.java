class Solution {
    int parent[];
    int size[];

    public int findParent(int x){
        if(x != parent[x]){
            parent[x] = findParent(parent[x]);
        }

        return parent[x];
    }

    public void union(int a, int b){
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

    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        int n = source.length;

        parent = new int[n];
        size = new int[n];

        for(int i=0;i<n;i++){
            parent[i] = i;
            size[i] = 1;
        }


        // connect
        for(int[] swap : allowedSwaps){
            union(swap[0],swap[1]);
        }


        // step2 : Frequency update based on the sourse array with the help of parent
        HashMap<Integer,HashMap<Integer,Integer>> map = new HashMap<>();
        for(int i=0;i<n;i++){
            int root = findParent(i);

            map.putIfAbsent(root,new HashMap<>());

            HashMap<Integer,Integer> freq = map.get(root);

            freq.put(source[i],freq.getOrDefault(source[i],0)+1);
        }

        int ans = 0;

        for(int i=0;i<n;i++){
            int root = findParent(i);

            HashMap<Integer,Integer> freq = map.get(root);
            int val = target[i];

            if(freq.getOrDefault(val,0) > 0){
                // Value matched, consume it
                freq.put(val,freq.get(val)-1);
            }else{
                // value is not available
                ans++;
            }
            
        }

        return ans;
    }
}