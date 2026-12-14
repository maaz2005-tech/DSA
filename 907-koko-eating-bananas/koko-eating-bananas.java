class Solution {
    long check(int piles[],int k){
        long ans=0;
        for(int x:piles){
            if(x%k==0) ans+=(x/k);
            else ans+=(x/k)+1;
        }
        // System.out.println(ans+"|"+k);
        return ans;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int max=0;
        for(int x:piles) max=Math.max(max,x);
        int l=1,r=max;
        int ans=max;
        while(l<=r){
            int mid=l+(r-l)/2;

            if(check(piles,mid)<=(long)h){
                r=mid-1;
                ans=mid;
            }
            else{
                l=mid+1;
            }
        }
        return ans;
    }
}