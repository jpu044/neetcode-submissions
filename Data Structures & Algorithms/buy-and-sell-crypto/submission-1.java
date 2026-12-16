class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int n = prices.length;
        int[] suffixMax = new int[n];
        suffixMax[n-1] = prices[n-1];
        for (int i=n-2;i>=0;i--){
            suffixMax[i] = Math.max(suffixMax[i+1], prices[i]);
        }
        for (int i=0;i<n;i++) {
            profit = Math.max(profit, suffixMax[i]-prices[i]);
        }
        return profit;
    }
}
