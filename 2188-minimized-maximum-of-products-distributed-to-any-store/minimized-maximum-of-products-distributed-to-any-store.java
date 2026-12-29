class Solution {

    boolean possibleToDistribute(int mid, int[] quantities, int shops){
        if(mid == 0) return false;
        for(int i: quantities){
            shops = shops -(int)Math.ceil((double)i/mid);
            if(shops < 0) return false;
        }
        return true;
    }

    public int minimizedMaximum(int n, int[] quantities) {
        int left = 1;
        int right = 0;

        for(int num: quantities){
            right = Math.max(right, num);
        }

        int result = 0;
        while(left <= right){
            int mid = left+(right-left)/2;
             
             if(possibleToDistribute(mid, quantities, n)){
                result = mid;
                right = mid-1;
             }
             else{
                left = mid+1;
             }
        }
        return result;
    }
}