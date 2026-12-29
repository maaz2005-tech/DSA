class Solution {
    int left=0,right=0;
    void solve(String s,int index){
        int i=index,j=index;
        while(j<s.length()-1 && s.charAt(j+1)==s.charAt(i)) j++;
        while(i-1>=0 && j<s.length()-1){
            if(s.charAt(i-1)!=s.charAt(j+1)){
                break;
            }
            i--;j++;
        }
        if((right-left)<(j-i)){
            left=i;
            right=j;
        }
    }
    public String longestPalindrome(String s) {
        int n=s.length();
        for(int i=0;i<n;i++){
            // if(i>0 && s.charAt(i)==s.charAt(i-1)){
            //     continue;
            // }
            solve(s,i);
        }
        return s.substring(left,right+1);
    }
}