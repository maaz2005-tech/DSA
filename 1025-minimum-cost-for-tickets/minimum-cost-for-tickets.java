class Solution {
    boolean days[];
    int costs[];
    int solve(int i){
        if(i>=366) return 0;
        if(!days[i]) return dp[i]=solve(i+1);
        if(dp[i]!=-1) return dp[i];
        return dp[i]=Math.min(solve(i+1)+costs[0],Math.min(solve(i+7)+costs[1],solve(i+30)+costs[2]));
    }
    int dp[];
    public int mincostTickets(int[] da, int[] costs) {
        int lastday=da[da.length-1];
        this.days=new boolean[lastday+1];
        this.costs=costs;
        this.dp=new int[lastday+1];
        // Arrays.fill(dp,-1); // for memoization
        // return solve(0);
        for(int i:da) days[i]=true;
        for(int i=1;i<=lastday;i++){
            if(!days[i]){
                dp[i]=dp[i-1];
            }
            else{
                dp[i]=Math.min(costs[0]+dp[i-1],Math.min(costs[1]+dp[Math.max(0,i-7)],costs[2]+dp[Math.max(0,i-30)]));
            }
        }
        return dp[lastday];
    }
}