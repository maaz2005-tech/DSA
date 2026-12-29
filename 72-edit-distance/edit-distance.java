class Solution {
    // int solve(String s,String t,int i,int j){
    //     if(i==0 && j==0) return 0;
    //     if(dp[i][j]!=-1) return dp[i][j];
    //     if(i==0){
    //         return dp[i][j]=1+solve(s,t,i,j-1);
    //     }
    //     if(j==0){
    //         return dp[i][j]=1+solve(s,t,i-1,j);
    //     }
    //     if(s.charAt(i-1)==t.charAt(j-1)) {
    //         return dp[i][j]=solve(s,t,i-1,j-1);
    //     }
    //     return dp[i][j]=Math.min(solve(s,t,i-1,j-1),Math.min(solve(s,t,i-1,j),solve(s,t,i,j-1)))+1;
    // }
    
    public int minDistance(String word1, String word2) {
        int n=word1.length(),m=word2.length();
        int dp[][]=new int[n+1][m+1];
        for(int i=0;i<=m;i++){
            dp[0][i]=i;
        }
        // return solve(word1,word2,n,m); // recur + memo 
        for(int i=0;i<=n;i++){
            dp[i][0]=i;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }
                else{
                    dp[i][j]=1+Math.min(dp[i-1][j],Math.min(dp[i-1][j-1],dp[i][j-1]));
                }
            }
        }
        return dp[n][m];
    }
}