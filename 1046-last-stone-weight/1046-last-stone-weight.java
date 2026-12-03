class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for(int num : stones){
            pq.offer(num);
        }


        while(pq.size() >= 2){
            int first = pq.poll();
            int second = pq.poll();

            if(first != second){
                pq.offer(first - second);
            }

        }

        return pq.size() >= 1 ? pq.poll() : 0;
    }
}