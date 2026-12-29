class Solution {
    int solve(int[] days,int[] cost,int i,int day){
        if(i==days.length) return 0;
        if(dp[i][day]!=-1) return dp[i][day];
        if(days[i]<=day) return dp[i][day]=solve(days,cost,i+1,day);
        return dp[i][day]=Math.min(cost[0]+solve(days,cost,i+1,days[i]),Math.min(cost[1]+solve(days,cost,i+1,days[i]+6),cost[2]+solve(days,cost,i+1,days[i]+29)));
    }
    int dp[][];
    public int mincostTickets(int[] days, int[] costs) {
        this.dp=new int[days.length][400];
        for(int i[]:dp) Arrays.fill(i,-1);
        return solve(days,costs,0,0);
    }
}