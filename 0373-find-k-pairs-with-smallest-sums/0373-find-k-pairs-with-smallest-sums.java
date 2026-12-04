class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        //Note :  this is kind of sliding window concept
        List<List<Integer>> ans = new ArrayList<>();
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b)->Integer.compare(a[0]+a[1] , b[0]+b[1]));

        // Array is already sorted you can do till min(k,nums1.length)
        for(int i=0;i<Math.min(k,nums1.length);i++){
            minHeap.offer(new int[]{nums1[i],nums2[0],0}); 
            //  last is the index of nums2
            // 1,2,0  7,2,0  11,2,0
        }


        while(k>0 && !minHeap.isEmpty()){
            int [] top = minHeap.poll();

            int a = top[0];
            int b = top[1];
            int j = top[2];

            // top will be smallest
            ans.add(Arrays.asList(a,b));

            if(j+1 < nums2.length){
                minHeap.offer(
                    new int[]{
                        a,
                        nums2[j+1],
                        j+1
                    }
                );
            }
            // 1,2 poll
            // here we are pushing 
            // 1,4   1,6  why this we are using minHeap

            k--;
        }

        return ans;
    }
}