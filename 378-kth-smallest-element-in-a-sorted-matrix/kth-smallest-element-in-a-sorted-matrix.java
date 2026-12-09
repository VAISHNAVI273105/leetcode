class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        // int r=matrix.length;
        // int c=matrix[0].length;
        // int[] arr=new int[r*c];
        // int v=0;
        // for(int i=0;i<r;i++){
        //     for(int j=0;j<c;j++){
        //         arr[v]=matrix[i][j];
        //         v++;
        //     }
        // }
        // PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        // for(int num:arr){
        //     pq.offer(num);
        //     if(pq.size()>k){
        //         pq.poll();
        //     }
        // }
        // return pq.peek();
        int n=matrix.length;
        int low=matrix[0][0];
        int high=matrix[n-1][n-1];
       
        while(low<high){
            int mid=low+(high-low)/2;
            int count=0;
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    if(matrix[i][j]<=mid){
                        count++;
                    }
                }
            }
            if(count<k){
                low=mid+1;
            }
            else {
                high=mid;
                }

            
        }
        return low;
        }
}