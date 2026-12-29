class Solution {
    public boolean isPalindrome(String s) {
        String res=s.replaceAll("[^A-Za-z0-9]","").toLowerCase();
        // System.out.println(res);
        int i=0,j=res.length()-1;
        while(i<j){
            if(res.charAt(i)!=res.charAt(j)) return false;
            i++;j--;
        }
        return true;
    }
}