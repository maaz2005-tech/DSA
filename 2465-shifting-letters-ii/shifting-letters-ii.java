class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n=s.length();
        int diff[]=new int[n];
        for(int shift[]:shifts){
            int l=shift[0];
            int r=shift[1];
            int d=(shift[2]==1)?1:-1;
            diff[l]+=d;
            if(r+1<n) diff[r+1]-=d;
        }
        for(int i=1;i<n;i++){
            diff[i]+=diff[i-1];
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            sb.append((char)('a'+((s.charAt(i)-'a'+diff[i])%26+26)%26));
        }
        return sb.toString();
    }
}