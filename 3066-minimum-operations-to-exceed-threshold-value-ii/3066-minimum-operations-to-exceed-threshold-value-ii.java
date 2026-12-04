class Solution {
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Long> minHeap = new PriorityQueue<>((a,b)->Long.compare(a,b));

        for(int num : nums){
            minHeap.offer((long)num);
        }

        int operation = 0;

        while(minHeap.size() >=2 && minHeap.peek() < k){
            long x = minHeap.poll();
            long y = minHeap.poll();

            // long calculation = (min(x, y) * 2 + max(x, y));
            // we know x is smaller and y is bigger
            long calculation = (2 * x) + y;

            minHeap.offer(calculation);

            operation++;
        }

        return operation;
    }
}