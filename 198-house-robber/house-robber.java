class Solution {
    public int rob(int[] nums) {
        int dp1=0,dp2=0;
        for(int i=0;i<nums.length;i++){
            int curr=Math.max(dp1,dp2+nums[i]);
            dp2=dp1;
            dp1=curr;
        }
        return dp1>dp2?dp1:dp2;
    }
}