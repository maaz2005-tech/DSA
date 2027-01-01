class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb=new StringBuilder(strs[0]);
        for(String s:strs){
            int i=0;
            while(i<s.length() && i<sb.length()){
                if(s.charAt(i)!=sb.charAt(i)) break;
                i++;
            }
            sb=new StringBuilder(sb.substring(0,i));
        }
        return sb.toString();
    }
}