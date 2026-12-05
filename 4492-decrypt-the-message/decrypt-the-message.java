class Solution {
    char convert(char a, int change){
        return (char)(((a-'a')+26-(change%26))%26+'a');
    }
    public String decryptMessage(String s) {
        String[] tokens=s.split(" ");
        StringBuilder res=new StringBuilder();
        for(String t:tokens){
            String temp[]=t.split("#");
            int diff=Integer.parseInt(temp[1]);
            if(res.length()>0) res.append(" ");
            for(int i=0;i<temp[0].length();i++){
                res.append(convert(temp[0].charAt(i),diff));
            }
        }
        return res.toString();
    }
}