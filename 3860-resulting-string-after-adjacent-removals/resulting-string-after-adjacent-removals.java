class Solution {
    boolean check(char a,char b){
        return (char)((a-'a'+1)%26 +'a')==b || (char)((b-'a'+1)%26 +'a')==a;
    }
    public String resultingString(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        int size=0,r=0;
        boolean done=false;
        while(r<n-1){
            // System.out.println(r);
            if(size>0 && check(sb.charAt(size-1),s.charAt(r))){
                size--;
                sb.deleteCharAt(size);
                r++;
                continue;
            }
            if(check(s.charAt(r),s.charAt(r+1))){
                if(r==n-2) done=true;
                r+=2;
            }
            else{
                size++;
                sb.append(s.charAt(r));r++;
            }
        }
        // System.out.println(size+"|"+done);
        // System.out.println(sb);
        if(!done){
            if(size>0 && check(sb.charAt(size-1),s.charAt(n-1))){
                sb.deleteCharAt(size-1);
            }
            else{
                sb.append(s.charAt(n-1));
            }
        }
        return sb.toString();
    }
}