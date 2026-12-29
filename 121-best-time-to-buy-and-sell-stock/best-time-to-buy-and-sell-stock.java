class Solution {
    public int maxProfit(int[] prices) {
        int min=prices[0];
        int ans=0;
        for(int x:prices){
            ans=Math.max(x-min,ans);
            min=Math.min(min,x);
        }
        return ans;
    }
}