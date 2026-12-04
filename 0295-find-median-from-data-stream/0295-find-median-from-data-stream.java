class MedianFinder {

    // left maintain all the smaller half
    PriorityQueue<Integer> left;

    // right maintain all the greater half
    PriorityQueue<Integer> right;

    public MedianFinder() {
        left = new PriorityQueue<>(Collections.reverseOrder());
        right = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        // Add first in the left
        left.offer(num);

        // remove the top element in the laft add it in right
        right.offer(left.poll());


        if(left.size() < right.size()){
            left.offer(right.poll());
        }
    }
    
    public double findMedian() {
        if(left.size() > right.size()){
            return left.peek();
        }

        return (left.peek() + right.peek()) / 2.0;
    }
}


/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */