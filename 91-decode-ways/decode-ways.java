class Solution {
    int solve(String s,int i,boolean[] can){
        if(i==s.length()) return 1;
        if(dp[i]!=-1) return dp[i];
        int ans=0;
        if(can[i]){
            ans+=solve(s,i+1,can);
        }
        if(i<s.length()-1 && s.charAt(i)<='2'){
            if((s.charAt(i)=='1' || s.charAt(i+1)<='6')&&can[i+1]){
                ans+=solve(s,i+2,can);
            }
        }
        return dp[i]=ans;
    }
    int dp[];
    boolean can(int i,String s){
        if(i+1<s.length() && s.charAt(i+1)=='0') return false;
        return true;
    }
    public int numDecodings(String s) {
        int n=s.length();
        boolean flag=false;
        for(char i='3';i<='9';i++){
            if(s.contains(i+"0")) flag=true;
        }
        // System.out.println(flag);
        if(s.charAt(0)=='0' || s.contains("00") || flag) return 0;
        // boolean can[]=new boolean[n];
        // Arrays.fill(can,true);
        // for(int i=n-1;i>0;i--){
        //     if(s.charAt(i)=='0'){
        //         can[i-1]=false;
        //     }
        // }
        // memoization
        // this.dp=new int[s.length()];
        // Arrays.fill(dp,-1);
        // return solve(s,0,can); 

        // tabulation 
        this.dp=new int[n+1];
        dp[n]=1;
        for(int i=n-1;i>=0;i--){
            int ans=0;
            if(can(i,s)){
                ans+=dp[i+1];
            }
            if(i<n-1 && s.charAt(i)<='2'){
                if((s.charAt(i)=='1' || s.charAt(i+1)<='6')&&can(i+1,s)){
                    ans+=dp[i+2];
                }
            }
            dp[i]=ans;
        }
        return dp[0];
    }
}