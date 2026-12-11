class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int ts=0;
        for(int i=0;i<n;i++){
            ts=ts+nums[i];
        }
        int ls=0;
        for(int i=0;i<n;i++){
            int rs=ts-ls-nums[i];
            if(ls==rs){
                return i;
            }
            ls=ls+nums[i];
        }
        return -1;
    }
}