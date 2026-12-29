class Solution {
    public int rob(int[] nums) {
        int dp1=0,dp2=0;
        for(int i=0;i<nums.length;i++){
            int temp=dp1;
            dp1=dp1>dp2+nums[i]?dp1:dp2+nums[i];
            dp2=temp;
        }
        return dp1>dp2?dp1:dp2;
    }
}