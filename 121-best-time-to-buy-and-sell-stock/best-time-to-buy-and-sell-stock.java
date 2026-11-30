class Solution {
     public int max(int a, int b){
            if(a > b){
                return a;
            }
            return b;
        }
        public int min(int a, int b){
            if(a > b){
                return b;
            }
            return a;
        }
    public int maxProfit(int[] prices) {

        int maxprofit = 0;
        int bestbuy = prices[0];

        for(int i=0; i<prices.length; i++){
            if(prices[i] > bestbuy){
                maxprofit = max(maxprofit, prices[i]-bestbuy);
            }
            bestbuy = min(bestbuy,prices[i]);
        }
        return maxprofit;
    }
}