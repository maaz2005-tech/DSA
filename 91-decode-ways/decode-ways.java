class Solution {
    public int numDecodings(String s) {
        int n=s.length();
        int dp1=1,dp2=0;
        for(int i=n-1;i>=0;i--){
            int curr=0;
            if(s.charAt(i)!='0'){
                curr+=dp1;
                if(i+1<s.length()&& (s.charAt(i)=='1' || (s.charAt(i)=='2' && i+1<s.length() && s.charAt(i+1)<='6'))){
                    curr+=dp2;
                }
            }
            dp2=dp1;
            dp1=curr;
        }
        return dp1;
    }
}