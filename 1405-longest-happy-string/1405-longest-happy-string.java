class Solution {
    public String longestDiverseString(int a, int b, int c) {
        Map<Character,Integer> freq = new HashMap<>();
        freq.put('a',a);
        freq.put('b',b);
        freq.put('c',c);

        PriorityQueue<Character> maxHeap = new PriorityQueue<>((m,n) -> Integer.compare(freq.get(n),freq.get(m)));

        for (char ch : new char[]{'a', 'b', 'c'}) {
            if (freq.get(ch) > 0) {
                maxHeap.offer(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        while(!maxHeap.isEmpty()){
            char curr = maxHeap.poll();
            
            String check = ""+curr + curr; //'a' + 'a' = "aa"
            String lastTwoChar = ans.length() >=2 ? ans.substring(ans.length() - 2) : "";
            if(ans.length() >=2 && lastTwoChar.equals(check)){

                if(maxHeap.isEmpty()){
                    return ans.toString();
                    // "aa" is present 'a' is comming means invalid we need to ans "aa" is valid one
                }

                char next = maxHeap.poll();

                ans.append(next);
                freq.put(next,freq.get(next)-1);

                if(freq.get(next) > 0){
                    maxHeap.offer(next);
                }

                maxHeap.offer(curr);

            }else{
                ans.append(curr);
                freq.put(curr,freq.get(curr)-1);

                if(freq.get(curr) > 0){
                    maxHeap.offer(curr);
                }
            }
        }


        return ans.toString();
    }
}