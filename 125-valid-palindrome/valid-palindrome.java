class Solution {
    char process(char ch){
        if(ch<='Z' && ch>='A'){
            return (char)(ch-'A'+'a');
        }
        return ch;
    }
    boolean check(char ch){
        if((ch<='z' && ch>='a') || (ch>='A' && ch<='Z') || (ch>='0' && ch<='9')) return true;
        return false;
    }
    public boolean isPalindrome(String s) {
        // String res=s.replaceAll("[^A-Za-z0-9]","").toLowerCase();
        // System.out.println(res);
        int i=0,j=s.length()-1;
        while(i<j){
            if(!check(s.charAt(i))){
                i++;
            }
            else if(!check(s.charAt(j))){
                j--;
            }
            else{
                if(process(s.charAt(i))!=process(s.charAt(j))) return false;
                i++;j--;
            }
        }
        return true;
    }
}