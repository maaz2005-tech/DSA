class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        boolean onepres=false;
        for(int i=0;i<n;i++){
            if(nums[i]==1) onepres=true;
            if(nums[i]<=0 || nums[i]>n) nums[i]=1;
        }
        if(!onepres) return 1;
        // we have elems in range [1,n]
        for(int i=0;i<n;i++){
            int index= Math.abs(nums[i])-1;
            if(nums[index]>0){
                nums[index]=-nums[index];
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i]>0) return i+1;
        }
        return n+1;
    }
}