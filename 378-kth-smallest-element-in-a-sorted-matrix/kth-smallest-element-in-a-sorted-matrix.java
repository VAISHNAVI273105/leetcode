class Solution {
    public int kthSmallest(int[][] matrix, int k) {
       int n=matrix.length;
       int low=matrix[0][0];
       int high=matrix[n-1][n-1];
       int ans=0;
       while(low<=high){
        int mid=low+(high-low)/2;
        if(check(matrix,mid,k)){
            ans=mid;
            high=mid-1;
        }
        else{
            low=mid+1;
        }
       }
       return low;
        }
        public boolean check(int[][] matrix,int mid,int ele){
            int row=matrix.length-1, col=0;
            int count=0;
            while(row>=0 &&col<matrix.length){
                 
                if(matrix[row][col]<=mid){
                    count=count+(row+1);
                    col++;
                }
                else {
                    row--;
                }
            }
            return count>=ele;
        }
}