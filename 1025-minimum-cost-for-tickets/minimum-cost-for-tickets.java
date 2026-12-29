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
        this.days=new boolean[366];
        this.costs=costs;
        this.dp=new int[366];
        Arrays.fill(dp,-1);
        for(int i:da) days[i]=true;
        return solve(0);
    }
}