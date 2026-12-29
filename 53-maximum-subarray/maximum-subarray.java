class Solution {
    public int maxSubArray(int[] nums) {
        int curr=0;
        int max=Integer.MIN_VALUE;
        for(int x:nums){
            curr=Math.max(x,curr+x);
            max=Math.max(max,curr);
        }
        return max;
    }
}