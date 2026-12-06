class WordDictionary {
    class Node{
        Node[] children = new Node[26];
        boolean isEnd = false;
    }

    Node root;

    public WordDictionary() {
        root = new Node();
    }
    
    public void addWord(String word) {
        Node temp = root;

        for(char ch : word.toCharArray()){
            int index = ch - 'a';

            if(temp.children[index] == null){
                temp.children[index] = new Node();
            }

            temp = temp.children[index];
        }

        temp.isEnd = true;
    }
    
    public boolean search(String word) {
       return dfs(root,word,0);
    }

    public boolean dfs(Node temp,String word,int index){
        if(index == word.length()){
            return temp.isEnd;
        }

        char ch = word.charAt(index);


        if(ch == '.'){
            // try all the 26 char

            for(int i=0;i<26;i++){
                if(temp.children[i] != null){
                    if(dfs(temp.children[i],word,index+1)){
                        return true;
                    }
                }
            }

            // all 26 char null
            return false;
        }


        int pos =  ch - 'a';

        if(temp.children[pos] == null){
            return false;
        }

        return dfs(temp.children[pos],word,index+1);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */