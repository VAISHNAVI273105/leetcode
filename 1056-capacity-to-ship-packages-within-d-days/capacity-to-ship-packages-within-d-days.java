class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left=0;
        int right=0;
        for(int x:weights){
            left=Math.max(x,left);
            right=right+x;
        }
        while(left<right){
            int mid=left+(right-left)/2;
            int d=ship(weights,mid);
            if(d<=days){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;

    }
    public int ship(int[] weights,int capacity){
        int load=0;
        int days=1;
        for(int x:weights){
            if(load+x <= capacity){
                load=load+x;
            }
            else{
                days++;
                load=x;
            }
        }
        return days;
    }
}