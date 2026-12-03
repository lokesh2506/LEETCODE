class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(map.get(b), map.get(a)));
        // PriorityQueue<Character> maxHeap = new PriorityQueue<>((a,b)-> map.get(b) - map.get(a));
        // this work but we need to compare for safer version

        for(char ch : map.keySet()){
            maxHeap.offer(ch);
        }

        StringBuilder sb = new StringBuilder();

        while(!maxHeap.isEmpty()){
            char ch = maxHeap.poll();
            int size = map.get(ch);

            for(int i=0;i<size;i++){
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}