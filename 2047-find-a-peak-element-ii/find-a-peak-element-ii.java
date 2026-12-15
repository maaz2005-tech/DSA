class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
        int i=0,j=0;
        while(i<n && j<m){
            int r=i,c=j;
            int dr[]={0,1,0,-1};
            int dc[]={1,0,-1,0};
            for(int k=0;k<4;k++){
                int nr=i+dr[k];
                int nc=j+dc[k];
                if(nr>=0 && nr<n && nc>=0 && nc<m){
                    if(mat[nr][nc]>mat[r][c]){
                        r=nr;c=nc;
                    }
                }
            }
            if(r==i && c==j) return new int[]{r,c};
            i=r;
            j=c;
        }
        return new int[0];
    }
}