class Solution {
    public String reverseVowels(String s) {
        Set<Character> vowels=Set.of('a','e','i','o','u','A','E','I','O','U');
        StringBuilder sb=new StringBuilder(s);
        int i=0,j=s.length()-1;
        while(i<j){
            while(i<s.length() && !vowels.contains(s.charAt(i))) i++;
            while(j>=0 && !vowels.contains(s.charAt(j))) j--;
            if(i>=j) break;
            char temp=sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j,temp);
            i++;j--;
        }
        return sb.toString();
    }
}