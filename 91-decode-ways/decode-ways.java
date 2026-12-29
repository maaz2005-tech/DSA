class Solution {
    int solve(String s,int i){
        if(s.length()==i) return 1;
        if(s.charAt(i)=='0') return 0;
        if(dp[i]!=-1) return dp[i];
        int ans=solve(s,i+1);
        if(i+1<s.length()&& (s.charAt(i)=='1' || (s.charAt(i)=='2' && i+1<s.length() && s.charAt(i+1)<='6'))){
            ans+=solve(s,i+2);
        }
        return dp[i]=ans;
    }
    int dp[];
    public int numDecodings(String s) {
        this.dp=new int[s.length()];
        Arrays.fill(dp,-1);
        return solve(s,0);
    }
}