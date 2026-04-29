class MedianFinder {
    PriorityQueue<Integer> leftHeap; // max-heap
    PriorityQueue<Integer> rightHeap; // min-heap

    public MedianFinder() {
        this.leftHeap = new PriorityQueue<>(Collections.reverseOrder());
        this.rightHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        // Add num to correct heap
        if(leftHeap.size() == 0 || num <= leftHeap.peek()){
            leftHeap.offer(num);
        } else {
            rightHeap.offer(num);
        }
        
        // Balance if needed
        if(Math.abs(leftHeap.size() - rightHeap.size()) > 1){
            if(leftHeap.size() > rightHeap.size()){
                int valueToMove = leftHeap.poll();
                rightHeap.offer(valueToMove);
            } else {
                int valueToMove = rightHeap.poll();
                leftHeap.offer(valueToMove);
            }
        }
    }
    
    public double findMedian() {
        int totalSize = leftHeap.size() + rightHeap.size();

        if(totalSize % 2 == 0){
            int maxLeft = leftHeap.peek();
            int minRight = rightHeap.peek();

            return (maxLeft + minRight) / 2.0;
        } else {
            if(leftHeap.size() > rightHeap.size()){
                return leftHeap.peek();
            } else {
                return rightHeap.peek();
            }
        }
    }
}
