class Solution {
    int parent[] = new int[26];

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

        // Always make the smaller character the parent
        if(pa < pb){
            parent[pb] = pa;
        }else{
            parent[pa] = pb;
        }
    }

    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        // initialize the DSU
        for(int i=0;i<26;i++){
            parent[i] = i;
        }

        for(int i=0;i<s1.length();i++){
            int a = s1.charAt(i) - 'a';
            int b = s2.charAt(i) - 'a';

            union(a,b);
        }

        StringBuilder ans = new StringBuilder();

        for(char base : baseStr.toCharArray()){
            int root = findParent(base - 'a');

            ans.append((char)(root + 'a'));
        }


        return ans.toString();
    }
}