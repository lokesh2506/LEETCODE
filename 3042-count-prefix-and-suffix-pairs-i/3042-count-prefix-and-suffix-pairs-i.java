class Node{
    Node [][] children = new Node[26][26];
    int count =0;
}

class Solution {
    public int countPrefixSuffixPairs(String[] words) {
        Node root = new Node();
        long ans  = 0;

        for(String word : words){
            Node temp = root;

            for(int i=0;i<word.length();i++){

                int prefix = word.charAt(i) - 'a';
                int suffix = word.charAt(word.length() - 1 - i) - 'a';

                if(temp.children[prefix][suffix] == null){
                    temp.children[prefix][suffix] = new Node();
                }

                temp = temp.children[prefix][suffix];


                ans += temp.count;
            }

            temp.count++;
        }

        return (int) ans;
    }
}