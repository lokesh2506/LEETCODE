class Solution {
    int parent[];
    int size[];

    public boolean equationsPossible(String[] equations) {
        parent = new int[26]; // 26 alphabets
        size = new int[26];

        // initialize the DSU
        for(int i=0;i<26;i++){
            parent[i] = i;
            size[i] = 1;
        }

        // step1 check == and form a relation like a == b   b==a 
        // which means a == c also

        for(String  eq : equations){
            if(eq.charAt(1) == '='){
                int ch1 = eq.charAt(0) - 'a';
                int ch2 = eq.charAt(3) - 'a';

                union(ch1,ch2);
            }
        }

        // Step 2 : check for !=
        // if "a!=c" means it will false bcox a = b = c;
        for(String  eq : equations){
            if(eq.charAt(1) == '!'){
                int ch1 = eq.charAt(0) - 'a';
                int ch2 = eq.charAt(3) - 'a';

                if(findParent(ch1) == findParent(ch2)){
                    return false;
                }
            }
        }



        return true;
    }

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
}