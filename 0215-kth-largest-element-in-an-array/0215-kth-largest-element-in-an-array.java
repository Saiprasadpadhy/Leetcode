class Solution {
    public int findKthLargest(int[] arr, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for(int i=0; i < arr.length;i++){
            heap.add(arr[i]);
            //GANDI MARA BUDHA

            if(k < heap.size()){
                heap.poll();
            }
        }
        return heap.peek();
    }
}