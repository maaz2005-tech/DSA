class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        boolean food[]=new boolean[n];
        int ans=0;
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                if(i>0 && food[i-1]==true){
                    continue;
                }
                else if(i<n-1 && hamsters.charAt(i+1)=='.'){
                    ans++;
                    food[i+1]=true;
                }
                else{
                    if(i>0 && hamsters.charAt(i-1)=='.'){
                        ans++;
                    }
                    else return -1;
                }
            }
        }
        return ans;
    }
}