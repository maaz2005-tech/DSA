class Solution {
    char convert(char a, int change){
        return (char)(((a-'a')+26-(change%26))%26+'a');
    }
    public String decryptMessage(String s) {
        List<String> list=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='#' || s.charAt(i)==' '){
                list.add(sb.toString());
                sb=new StringBuilder();
            }
            else sb.append(s.charAt(i));
        }
        list.add(sb.toString());
        StringBuilder res=new StringBuilder();
        for(int i=0;i<list.size();i+=2){
            int diff=Integer.parseInt(list.get(i+1));
            String t=list.get(i);
            sb=new StringBuilder();
            for(int j=0;j<t.length();j++){
                sb.append(convert(t.charAt(j),diff));
            }
            if(res.length()>0) res.append(" ");
            res.append(sb.toString());
        }
        return res.toString();
    }
}