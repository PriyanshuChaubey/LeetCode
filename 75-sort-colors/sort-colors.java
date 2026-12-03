class Solution {
    public void sortColors(int[] nums) {
        
        int endidx = nums.length-1;
        quickSort(nums, 0, endidx);
    }
    int partition(int arr[], int st, int end){
        int idx = st-1;
        int pivot = arr[end];

        for(int j=st; j<end; j++){
            if(arr[j] <= pivot){
                idx++;
                swap(arr, j, idx);
            }
        }
        idx++;
        swap(arr, end, idx);

        return idx;
    }

    void swap(int arr[],int num1, int num2){
        int temp = arr[num1];
        arr[num1] = arr[num2];
        arr[num2] = temp;
    }

    public void quickSort(int arr[], int start, int end){
        
        if(start < end){
            int pivotidx = partition(arr, start, end);
            quickSort(arr, start, pivotidx-1);
            quickSort(arr, pivotidx+1, end);
        }
    }
}