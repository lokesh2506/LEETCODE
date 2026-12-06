class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        int n = costs.length;

        PriorityQueue<Integer> left = new PriorityQueue<>();
        PriorityQueue<Integer> right = new PriorityQueue<>();

        int i=0;
        int j= n-1;

        while(i<=j && left.size() < candidates){
            left.offer(costs[i]);
            i++;
        }

        while(i<=j && right.size() < candidates){
            right.offer(costs[j]);
            j--;
        }

        long totalCost = 0;

        while(k>0){
            // chhose form the left side
            if(right.isEmpty() || !left.isEmpty() && left.peek() <= right.peek()){
                totalCost += left.poll();

                if(i<=j){
                    left.offer(costs[i]);// in the while loop it self i is 1 incremneted
                    i++;
                }
            }else{
                totalCost += right.poll();

                if(i<=j){
                    right.offer(costs[j]);
                    j--;
                }
            }

            k--;
        }


        return totalCost;

    }
}