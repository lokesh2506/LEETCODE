class Trie {
    class Node{
        Node [] children = new Node[26];
        boolean isEnd = false;
    }

    Node root;

    public Trie() {
        root  = new Node();
    }
    
    public void insert(String word) {
        Node temp = root;

        for(char ch: word.toCharArray()){
            int index  = ch - 'a';
            
            if(temp.children[index] == null){
                temp.children[index] = new Node();
            }

            temp = temp.children[index];
        }

        temp.isEnd = true;
    }
    
    public boolean search(String word) {
        Node temp = root;

        for(char ch : word.toCharArray()){
            int index = ch - 'a';

            if(temp.children[index] == null){
                return false;
            }

            temp = temp.children[index];
        }

        return temp.isEnd;
    }
    
    public boolean startsWith(String prefix) {
        Node temp = root;

        for(char ch : prefix.toCharArray()){
            int index = ch - 'a';

            if(temp.children[index] == null){
                return false;
            }

            temp = temp.children[index];
        }

        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */