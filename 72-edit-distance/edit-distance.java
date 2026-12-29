class Solution {
    int solve(String s,String t,int i,int j){
        if(i==0 && j==0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(i==0){
            return dp[i][j]=1+solve(s,t,i,j-1);
        }
        if(j==0){
            return dp[i][j]=1+solve(s,t,i-1,j);
        }
        if(s.charAt(i-1)==t.charAt(j-1)) {
            return dp[i][j]=solve(s,t,i-1,j-1);
        }
        return dp[i][j]=Math.min(solve(s,t,i-1,j-1),Math.min(solve(s,t,i-1,j),solve(s,t,i,j-1)))+1;
    }
    int dp[][];
    public int minDistance(String word1, String word2) {
        int n=word1.length(),m=word2.length();
        this.dp=new int[n+1][m+1];
        for(int i[]:dp) Arrays.fill(i,-1);
        return solve(word1,word2,n,m);
    }
}