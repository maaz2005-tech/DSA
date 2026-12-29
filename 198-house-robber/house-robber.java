class Solution {
    // int solve(int nums[],int i){
    //     if(i>=nums.length) return 0;
    //     return Math.max(solve(nums,i+1),solve(nums,i+2)+nums[i]);
    // }
    public int rob(int[] nums) {
        int dp1=0,dp2=0;
        for(int i=0;i<nums.length;i++){
            int curr=Math.max(dp1,dp2+nums[i]);
            dp2=dp1;
            dp1=curr;
        }
        return Math.max(dp1,dp2);
    }
}