class Solution {
    final int MOD=1_000_000_007;
    int dp[][];
    int nums[];
    int solve(int nums[],int i,int prev){
        if(i==nums.length) return 1;
        if(dp[i][prev]!=-1) return dp[i][prev];
        int ans=0;
        for(int a=-1;a<=1;a++){
            if(prev+a >=1 && prev+a<=nums[i]){
                ans=(ans+solve(nums,i+1,prev+a)%MOD)%MOD;
            }
        }
        return dp[i][prev]=ans;
    }
    public int countGoodArrays(int[] nums) {
        int n=nums.length;
        this.dp=new int[n][101];
        for(int d[]:dp) Arrays.fill(d,-1);
        int ans=0;
        for(int a=1;a<=nums[0];a++){
            ans=(ans+solve(nums,1,a)%MOD)%MOD;
        }
        return ans;
    }
}