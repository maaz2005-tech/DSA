class Solution {
    // int solve(int coins[],int amount,int i){
    //     if(amount==0) return 0;
    //     if(amount<0 || i==coins.length) return 100000;
    //     if(dp[i][amount]!=-1) return dp[i][amount];
    //     return dp[i][amount]=Math.min(1+solve(coins,amount-coins[i],i),solve(coins,amount,i+1));
    // }
    // int dp[][];
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        // this.dp=new int[n][amount+1];
        // for(int d[]:dp) Arrays.fill(d,-1);
        // int ans=solve(coins,amount,0);
        // return ans>=100000?-1:ans;
        int dp[]=new int[amount+1];
        int INF=100000;
        Arrays.fill(dp,INF);
        dp[0]=0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=amount;j++){
                if(j>=coins[i-1]) dp[j]=Math.min(1+dp[j-coins[i-1]],dp[j]);
            }
        }
        return dp[amount]==INF?-1:dp[amount];
    }
}