class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int left=1;
        int right=0;
        for(int x:nums){
            right=Math.max(x,right);
        }
        while(left<right){
            int mid=left+(right-left)/2;
            long hours=time(nums,mid);
            if(hours<=maxOperations){
                right=mid;
            }
            else{
                left=mid+1;

            }
        }
        return left;
    }
    public long time(int[] nums,int bag){
        long th=0;
        for(int x:nums){
            th=th+(x-1)/bag;
        }
        return th;
    }
}