class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int left=1;
        int right=0;
        for(int x: nums){
            right=Math.max(right,x);
        }
        while(left<=right){
            int mid=left+(right-left)/2;
            long h=time(nums,mid);
            if(h<=threshold){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
    public long time(int[] nums,int speed){
        long th=0;
        for(int x:nums){
            th=th+(x+speed-1)/speed;
        }
        return th;
    }
}