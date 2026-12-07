class Solution {
    public int minimizedMaximum(int n, int[] quantities) {
        int left=1;
        int right=0;
        for(int x:quantities){
            right=Math.max(right,x);
        }
        while(left<=right){
            int mid=left+(right-left)/2;
            long prod=time(quantities,mid);
            if(prod<=n){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
    public long time(int[] quantities,int mid){
        long th=0;
        for(int x:quantities){
            th=th+(x+mid-1)/mid;
        } return th;
    }

}