class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                heap.add(matrix[i][j]);

                if(heap.size() > k){
                    heap.poll();
                }
            }
        }
        return heap.peek();
    }
}