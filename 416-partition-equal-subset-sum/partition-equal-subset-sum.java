class Solution {
    // int solve(int nums[],int i,int sum,int dp[][]){
    //     if(sum==0) return 1;
    //     if(sum<0 || i==nums.length) return 0;
    //     if(dp[i][sum]!=-1) return dp[i][sum];
    //     return dp[i][sum]=(solve(nums,i+1,sum,dp)==1|solve(nums,i+1,sum-nums[i],dp)==1)?1:0;
    // }
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int x:nums) sum+=x;
        if(sum%2==1) return false;
        int n=nums.length;
        // recusion + memoization

        // int dp[][]=new int[n+1][sum/2+1];
        // for(int d[]:dp) Arrays.fill(d,-1);
        // solve(nums,0,sum/2,dp);
        // return dp[0][sum/2]==1;

        // tabulation
        boolean dp[]=new boolean[sum/2 +2];
        for(int i=0;i<=n;i++) dp[0]=true;
        for(int i=1;i<=n;i++){
            boolean curr[]=new boolean[sum/2+2];
            curr[0]=true;
            for(int j=1;j<=sum/2;j++){
                curr[j]=dp[j];
                if(j>=nums[i-1]){
                    curr[j]|=dp[j-nums[i-1]];
                }
            }
            dp=curr;
        }
        return dp[sum/2];
    }
}