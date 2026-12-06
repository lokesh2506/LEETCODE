class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        int arr[][] = new int [n][3];
        // Store enqueue time, processing time, original index [1,2,0]
        for (int i = 0; i < n; i++) {
            arr[i][0] = tasks[i][0]; // enqueue time
            arr[i][1] = tasks[i][1]; // processing time
            arr[i][2] = i;           // original index
        }

        Arrays.sort(arr,(a,b) -> a[0] -b[0]);
        // sort based on the execution time

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b)->{
            if(a[1] != b[1]){
                return a[1] - b[1];
            }
            // Min Heap: processing time, then original index
            return a[2] - b[2];
        });


        int time = 0;

        int count = 0; // no of process done
        int index = 0; // iterarte through arr

        int[] result = new int[n];

        while(count < n){
            while(index < n && arr[index][0] <= time){
                minHeap.offer(arr[index]);
                index++;
            }

            if(minHeap.isEmpty()){
                time = Math.max(time,arr[index][0]);
                continue;
            }

            // Pick task with smallest processing time
            int[] task = minHeap.poll();

            // Store original index
            result[count] = task[2];
            count++;

            // CPU finishes this task
            time += task[1];
        }

        return result;

    }
}