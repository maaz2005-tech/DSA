class Solution {
    public int trap(int[] height) {
        int leftMax=0;
        int rightMax=0;
        int ans=0;
        int l=0,r=height.length-1;
        while(l<r){
            if(height[l]<=height[r]){
                if(leftMax<=height[l]){
                    leftMax=height[l];
                }
                else{
                    ans+=leftMax-height[l];
                }
                l++;
            }
            else{
                if(rightMax<=height[r]){
                    rightMax=height[r];
                }
                else{
                    ans+=rightMax-height[r];
                }
                r--;
            }
        }
        return ans;
    }
}