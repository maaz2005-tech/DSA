class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int max=0;
        boolean flag=true;
        int min=Integer.MIN_VALUE;
        for(int x:nums){
            sum+=x;
            if(sum<0) sum=0;
            max=sum>max?sum:max;
            if(x<0){
                min=min>x?min:x;
            }
            else{
                flag=false;
            }
        }
        if(flag) return min;
        return max;
    }
}