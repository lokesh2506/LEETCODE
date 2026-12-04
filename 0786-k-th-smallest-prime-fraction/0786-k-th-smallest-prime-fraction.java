class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {

        PriorityQueue<int[]> minHeap =  new PriorityQueue<>(
                (a,b) -> Double.compare(
                    (double) arr[a[0]] / arr[a[1]],
                    (double) arr[b[0]] / arr[b[1]]
                )
            );

        int n = arr.length;

        // insert the pair of 0 and other index 1-n with 0
        for(int j = 1;j<n;j++){
            minHeap.offer(new int[]{0,j});
        } 


        while( k > 1 && !minHeap.isEmpty()){
            int[] curr = minHeap.poll();

            int i = curr[0];
            int j = curr[1];

            if(i+1 < j){
                minHeap.offer(new int[]{
                    i+1,
                    j
                });
            }

            k--;
        }

        int[] top = minHeap.poll();

        return new int[]{
            arr[top[0]],
            arr[top[1]]
        };
    }
}