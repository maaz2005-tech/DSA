class Solution {
    class Node{
        Node children[]=new Node[26];
        int count=0;
        public Node(){
            for(int i=0;i<26;i++){
                this.children[i]=null;
            }
            this.count=0;
        }
    }
    Node root;
    void insert(String s){
        Node curr=root;
        for(char ch:s.toCharArray()){
            int i=ch-'a';
            if(curr.children[i]==null){
                curr.children[i]=new Node();
            }
            curr.children[i].count++;
            curr=curr.children[i];
        }
    }
    public String longestCommonPrefix(String[] strs) {
        this.root=new Node();
        for(String s:strs){
            insert(s);
        }
        int i=0,n=strs.length;
        Node curr=root;
        boolean run=true;
        while(run){
            run=false;
            for(int j=0;j<26;j++){
                if(curr.children[j]!=null && curr.children[j].count==n) {
                    curr=curr.children[j];
                    i++;
                    run=true;
                    break;
                }
            }
        }
        return strs[0].substring(0,i);
    }
}