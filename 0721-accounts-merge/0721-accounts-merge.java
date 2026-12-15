class Solution {
    int parent[];
    int size[];
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();

        parent = new int[n];
        size = new int[n];

        //Step 1: Initialize DSU

        for(int i=0;i<n;i++){
            parent[i] = i;
            size[i] = 1;
        }

        // Email -> Account index
        Map<String, Integer> emailToId = new HashMap<>();

        // Step 2: Connect accounts having common emails

        for(int i=0;i<accounts.size();i++){
            for(int j = 1;j<accounts.get(i).size();j++){
                String email = accounts.get(i).get(j);

                if(emailToId.containsKey(email)){
                    union(i,emailToId.get(email));
                }else{
                    emailToId.put(email,i);
                }
            }
        }

        // Step 3: Group emails according to their DSU root
        HashMap<Integer,List<String>> groups = new HashMap<>();

        for(String email : emailToId.keySet()){
            int root = findParent(emailToId.get(email));

            groups.computeIfAbsent(root,k->new ArrayList<>()).add(email);
        }

        // Step 4: Build final answer
        List<List<String>> ans = new ArrayList<>();

        for(int key : groups.keySet()){
            String name = accounts.get(key).get(0);

            List<String> emails = groups.get(key);
            Collections.sort(emails);

            List<String> acc = new ArrayList<>();

            acc.add(name);
            acc.addAll(emails);

            ans.add(acc);
        }

        return ans;

    }

    // Find ultimate parent

    public int findParent(int x){
        if(parent[x] != x){
            parent[x] = findParent(parent[x]);
        }

        return parent[x];
    }

    // Union by size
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