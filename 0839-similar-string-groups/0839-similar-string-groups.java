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

    public boolean isSimilar(String str1,String str2){
        int diff = 0;

        for(int i=0;i<str1.length();i++){
            if(str1.charAt(i) != str2.charAt(i)){
                diff++;
            }

            if(diff > 2){
                return false;
            }
        }

        return diff == 0 || diff == 2; 
        // only we need to switch 0 or 2 elemnts only 
    }

    public int numSimilarGroups(String[] strs) {
        int n = strs.length;

        parent = new int[n];
        size = new int[n];

        for(int i=0;i<n;i++){
            parent[i] = i;
            size[i] = 1;
        }

         // Step 2: Compare every pair
        for(int i=0;i<n;i++){
            for(int j =0;j<n;j++){
                if(isSimilar(strs[i],strs[j])){
                    union(i,j);
                }
            }
        }
        // parent = [0, 0, 0, 3]

        // Step 3: Count unique components
        int group = 0;

        for(int i=0;i<n;i++){
            if( i == findParent(i)){
                group++;
            }
        }

        return group++;
    }
}