class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character,Integer> freq = new HashMap<>();

        for(char ch : tasks){
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }

        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a,b) -> Integer.compare(freq.get(b),freq.get(a)));

        for(char key : freq.keySet()){
            maxHeap.offer(key);
        }

        Queue<int[]> queue = new LinkedList<>();
        int time = 0;

        while(!maxHeap.isEmpty() || !queue.isEmpty()){
            // pick from the maxheap set the next timing send to the queue
            // once that queue peek equal to time send again to the maxheap
            time++;

            if(!maxHeap.isEmpty()){
                char curr = maxHeap.poll();

                freq.put(curr,freq.getOrDefault(curr,0)-1);

                if(freq.get(curr) > 0){
                    // push in the queue
                    queue.offer(new int[]{curr,time + n});
                    // time + n +   
                    // 1 + 2  for A-> 3 it will come only in the 3th step
                }
            }


            if(!queue.isEmpty() && queue.peek()[1] == time){
                char task = (char) queue.poll()[0];

                maxHeap.offer(task);
            }
        }

        return time;

    }
}