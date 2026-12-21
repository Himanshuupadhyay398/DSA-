class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int max=0;
        int buy=10001;
        for(int i=0;i<n;i++){
            buy=Math.min(buy,prices[i]);
            if(prices[i]>buy){
                max=Math.max(max,prices[i]-buy);
            }
        }
    return max;
    }
}