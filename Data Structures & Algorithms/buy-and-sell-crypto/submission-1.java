class Solution {
    public int maxProfit(int[] prices) {
        int l=0;
        int sum=0;
        int r=1;
        while(r <prices.length){
            if(prices[r]>prices[l]){
                int profit = prices[r]-prices[l];
                sum=Math.max(sum,profit);
            }else{
                l=r;
            }
            r++;
        }
        return sum;
       
    }
}
