class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(ch<='Z' && ch>='A'){
                sb.append((char)(ch-'A' +'a'));
            }
            else if(ch>='a' && ch<='z'){
                sb.append(ch);
            }
            else if(ch>='0' && ch<='9'){
                sb.append(ch);
            }
        }
        int i=0,j=sb.length()-1;
        while(i<j){
            if(sb.charAt(i)!=sb.charAt(j)) return false;
            i++;j--;
        }
        return true;
    }
}