class Solution {
    public int maxProfit(int[] prices) {
        // Code here
        int minPrice=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i:prices){
            minPrice=Math.min(i,minPrice);
            int profit = i - minPrice;
            maxProfit = Math.max(profit,maxProfit);
        }
        return maxProfit;
    }
}