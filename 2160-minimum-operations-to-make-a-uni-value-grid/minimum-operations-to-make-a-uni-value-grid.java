class Solution {
    public int minOperations(int[][] grid, int x) {
        int n=grid.length;
        int m=grid[0].length;
        PriorityQueue<Integer> p1=new PriorityQueue<>(Comparator.reverseOrder());
        PriorityQueue<Integer> p2=new PriorityQueue<>();
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                p1.add(grid[i][j]);
                p2.add(p1.remove());
                if(p1.size()<p2.size()) p1.add(p2.remove());
            }
        }
        int median=p1.peek();
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(Math.abs(grid[i][j]-median)%x==0) ans+=(Math.abs(grid[i][j]-median)/x);
                else return -1;
            }
        }
        return ans;
    }
}