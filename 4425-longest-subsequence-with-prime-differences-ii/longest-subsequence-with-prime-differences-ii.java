class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        int m=0;
        int min=nums[0];
        for(int x:nums){
            m=Math.max(m,x);
            min=Math.min(min,x);
        }
        m-=min;
        boolean isPrime[]=new boolean[m+1];
        Arrays.fill(isPrime,true);
        isPrime[0]=false;
        if(m>=1){
            isPrime[1]=false;
        }
        for(int i=2;i<=m;i++){
            if(isPrime[i]){
                for(int j=i+i;j<=m;j+=i){
                    isPrime[j]=false;
                }
            }
        }
        
        int ans=1;
        int len[]=new int[n];
        Arrays.fill(len,1);
        for(int i=n-1;i>=0;i--){
            for(int j=i+1;j<n;j++){
                if(isPrime[Math.abs(nums[j]-nums[i])]){
                    len[i]=Math.max(len[i],1+len[j]);
                    ans=Math.max(ans,len[i]);
                }
            }
        }


        return ans;
    }
}