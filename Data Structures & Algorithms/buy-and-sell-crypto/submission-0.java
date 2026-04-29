class Solution {
    public int maxProfit(int[] prices) {
        int buyIndex = 0;
        int maxProfit = 0;
        int lowestBuyPrice = prices[0];

        for(int sellIndex = 1; sellIndex < prices.length; sellIndex++){
            if(prices[buyIndex] < lowestBuyPrice){
                lowestBuyPrice = prices[buyIndex];
            }

            int profit = prices[sellIndex] - lowestBuyPrice;

            if(profit > maxProfit){
                maxProfit = profit;
            }

            buyIndex++;
        }

        return maxProfit;
    }
}
