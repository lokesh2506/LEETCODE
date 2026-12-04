class Solution {
    public String reorganizeString(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        for(char ch : s.toCharArray()){
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }

        PriorityQueue<Character> maxHeap = 
            new PriorityQueue<>((a,b) ->
                Integer.compare(freq.get(b),freq.get(a))
            );

        for(char ch : freq.keySet()){
            maxHeap.offer(ch);
        }



        StringBuilder ans = new StringBuilder();

        while(!maxHeap.isEmpty()){
            char curr = maxHeap.poll();

            if(ans.length() > 0 && 
                ans.charAt(ans.length() -1) ==  curr){
                    // "ab" -> curr is also b means it not valid
                    if(maxHeap.isEmpty()){
                        return "";
                    }

                    char next = maxHeap.poll();

                    ans.append(next);
                    freq.put(next,freq.getOrDefault(next,0)-1);

                    if(freq.get(next) > 0){
                        maxHeap.offer(next);
                    }

                    // you need to add a curr also it will help to create a other possible combination;
                    maxHeap.offer(curr);
            }else{
                ans.append(curr);
                freq.put(curr,freq.getOrDefault(curr,0)-1);
                // reduce 1 bcox we append it

                if(freq.get(curr) > 0){
                    maxHeap.offer(curr);
                }
            }
        }

        return ans.toString();
    }
}