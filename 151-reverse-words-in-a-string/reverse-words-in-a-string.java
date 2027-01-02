class Solution {
    public String reverseWords(String s) {
        StringBuilder sb=new StringBuilder();
        int i=0,n=s.length();
        while(i<n && s.charAt(i)==' '){
            i++;
        }
        char prev='*';
        StringBuilder w=new StringBuilder();
        while(i<n){
            if(s.charAt(i)==' '){
                if(prev==' '){
                    i++;
                    continue;
                }
                if(sb.length()>0) sb.insert(0," ");
                sb.insert(0,w.toString());
                w=new StringBuilder();
            }
            else{
                w.append(s.charAt(i));
                prev=s.charAt(i);
            }
            prev=s.charAt(i);
            i++;

        }
        if(w.length()>0){
            if(sb.length()>0) sb.insert(0," ");
            sb.insert(0,w.toString());
        }
        return sb.toString();
    }
}