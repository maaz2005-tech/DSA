class Solution {
    public int firstUniqChar(String s) {
        // boolean done[]=new boolean[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if( !s.substring(0,i).contains(String.valueOf(ch)) && !s.substring(i+1,s.length()).contains(String.valueOf(ch))) return i;
            // done[ch-'a']=true;
        }
        return -1;
    }
}