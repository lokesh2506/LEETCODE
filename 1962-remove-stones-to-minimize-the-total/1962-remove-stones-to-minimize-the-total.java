class Solution {
    public int minStoneSum(int[] piles, int k) {
        int sum = 0;

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b,a));

        for (int pile : piles) {
            maxHeap.offer(pile);
        }

        while(k>0 && !maxHeap.isEmpty()){
            int largest = maxHeap.poll();

            // Remove half of the stones
            int remaining = largest - (largest / 2);

            // Insert remaining stones back
            maxHeap.offer(remaining);

            k--;
        }

        while(!maxHeap.isEmpty()){
            sum += maxHeap.poll();
        }

        return sum;
    }
}