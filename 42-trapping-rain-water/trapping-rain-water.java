class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int pref[]= new int[n];
        int suff[]=new int[n];
        for(int i=1;i<n;i++){
            pref[i]=Math.max(pref[i-1],height[i-1]);
        }
        for(int i=n-2;i>=0;i--){
            suff[i]=Math.max(suff[i+1],height[i+1]);
        }
        int ans=0;
        for(int i=1;i<n-1;i++){
            int max=Math.min(suff[i],pref[i]);
            if(max>height[i]) ans+=(max-height[i]);
        }
        return ans;
    }
}