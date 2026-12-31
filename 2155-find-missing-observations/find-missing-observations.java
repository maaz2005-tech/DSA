class Solution {
    public int[] missingRolls(int[] rolls, int mean, int n) {
        int m=rolls.length;
        int sum1=0;
        for(int x:rolls) sum1+=x;
        int sum2=mean*(n+m)-sum1;
        if(sum2>n*6 || sum2<n) return new int[0];
        int x=sum2/n;
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=x;
            sum2-=x;
        }
        int i=0;
        while(sum2>0){
            int maxGive=6-ans[i];
            maxGive=Math.min(maxGive,sum2);
            ans[i]=maxGive+ans[i++];
            sum2-=maxGive;
        }
        return ans;
    }
}