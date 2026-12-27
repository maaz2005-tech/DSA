class Solution {
    public int compress(char[] chars) {
        int count=1;
        int n=chars.length;
        int j=1;
        for(int i=1;i<n;i++){
            if(chars[i]==chars[i-1]){
                count++;
            }
            else{
                if(count>1){
                    String s=String.valueOf(count);
                    // System.out.println(s);
                    for(int k=0;k<s.length();k++){
                        chars[j++]=s.charAt(k);
                    }
                    count=1;
                }
                chars[j++]=chars[i];
            }
        }
        if(count>1){
            String s=String.valueOf(count);
            // System.out.println(s);
            for(int k=0;k<s.length();k++){
                chars[j++]=s.charAt(k);
            }
        }
        return j;
    }
}