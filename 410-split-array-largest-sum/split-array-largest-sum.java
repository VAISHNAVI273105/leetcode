class Solution {
    public int splitArray(int[] nums, int k) {
        int left=0;
        int right=0;
        for(int x: nums){
            left=Math.max(left,x);
            right=right+x;
        }
        while(left<right){
            int mid=left+(right-left)/2;
            int sum=check(nums,mid);
            if(sum<=k){
                right=mid;
            }
            else{
                left=mid+1;
            }

        }
        return left;
    }
    public int check(int[] nums,int val){
        int s=0;
        int ar=1;
        for(int x:nums){
            if(s+x<=val){
                s=s+x;
            }
            else{
                ar++;
                s=x;
            }
        }
        return ar;
    }
}