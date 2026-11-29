class Solution {
    int[] rank,parent;
    int find(int x){
        if(parent[x]==x) return x;
        return find(parent[x]);
    }
    void union(int x,int y){
        int x_parent=find(x);
        int y_parent=find(y);
        if(x_parent==y_parent) return ;
        if(rank[x_parent]>rank[y_parent]){
            parent[y_parent]=x_parent;
        }
        else if(rank[x_parent]<rank[y_parent]){
            parent[x_parent]=y_parent;
        }
        else{
            parent[x_parent]=y_parent;
            rank[y_parent]++;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        this.rank=new int[n];
        this.parent=new int[n];
        for(int i=0;i<n;i++) parent[i]=i;
        boolean result[]=new boolean[requests.length];
        int i=0;
        for(int req[]:requests){
            int u=req[0],v=req[1];
            int rootU=find(u);
            int rootV=find(v);
            boolean canBeFriend=true;
            if(rootU!=rootV){
                for(int[] res:restrictions){
                    int rootX=find(res[0]);
                    int rootY=find(res[1]);
                    if((rootX==rootU && rootY==rootV) ||(rootX==rootV && rootY==rootU)){
                        canBeFriend=false; break;
                    } 
                }
            }
            if(canBeFriend){
                union(rootU,rootV);
            }
            result[i++]=canBeFriend;
        }
        return result;
    }
}