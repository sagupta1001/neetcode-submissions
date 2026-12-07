class Solution {
    public int maxProfit(int[] prices) {
        // buy and sell on different days
        // buy on ith day
        // if sell on i+1th day is > 0 then currProfit updated
        // update maxProfit if needed

        int maxProfit = 0;
        int currProfit = 0;
        int buyIndex = 0;

        for (int i = 1; i < prices.length; i++) {
            currProfit = prices[i] - prices[buyIndex];
            if (currProfit < 0) buyIndex = i;
            maxProfit = Math.max(maxProfit, currProfit);
        } 
        return maxProfit;
    }
}
