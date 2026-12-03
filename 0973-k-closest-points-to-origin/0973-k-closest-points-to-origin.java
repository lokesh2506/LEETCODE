class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // Map<int [] ,Double> map = new HashMap<>();

        // for(int [] point : points){
        //     int x = point[0];
        //     int y = point[1];

        //     double distance = Math.sqrt(x * x + y * y);

        //     map.put(point, distance);
        // }

        // PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Double.compare(map.get(a),map.get(b)) );

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(
                (a[0] * a[0] + a[1] * a[1]),
                (b[0] * b[0] + b[1] * b[1])
            )
        );

        for(int [] point : points){
            minHeap.offer(point);

            // you can filter also size > k and poll
        }

        int ans [][] = new int[k][2];
        for(int i=0;i<k;i++){
            ans[i] = minHeap.poll();
        }


        return ans;
    }
}