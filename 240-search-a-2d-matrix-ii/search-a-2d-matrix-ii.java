class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix.length;
        int m=matrix[0].length;
        int i=0,j=m-1;
        while(i<n && j>=0){
            if(matrix[i][j]==target) return true;
            if(i<n-1 && j>0){
                if(Math.abs(matrix[i+1][j]-target)<Math.abs(matrix[i][j-1]-target)){
                    i++;
                }
                else{
                    j--;
                }
            }
            else if(i==n-1){
                j--;
            }
            else{
                i++;
            }
        }
        return false;
    }
}