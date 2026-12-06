class TrieNode {
    TrieNode[][] children = new TrieNode[26][26];
    long count = 0;
}

class Solution {

    public int countPrefixSuffixPairs(String[] words) {

        TrieNode root = new TrieNode();
        long ans = 0;

        for (String word : words) {

            TrieNode current = root;

            for (int i = 0; i < word.length(); i++) {

                int prefix = word.charAt(i) - 'a';
                int suffix = word.charAt(word.length() - 1 - i) - 'a';

                if (current.children[prefix][suffix] == null) {
                    current.children[prefix][suffix] = new TrieNode();
                }

                current = current.children[prefix][suffix];

                ans += current.count;
            }

            current.count++;
        }

        return (int)ans;
    }
}