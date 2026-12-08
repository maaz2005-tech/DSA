class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long pref[]=new long[n];
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            pref[i]=sum;
        }
        sum=nums[n-1];
        long diff=pref[n-1]/n;
        int ind=n-1;
        for(int i=n-2;i>=0;i--){
            long d=Math.abs(sum/(n-i-1)-pref[i]/(i+1));
            if(d<=diff){
                diff=d;
                ind=i;
            }
            sum+=nums[i];
        }
        return ind;
    }
}