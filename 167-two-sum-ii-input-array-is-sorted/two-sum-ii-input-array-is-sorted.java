class Solution {
    public int[] twoSum(int[] nums, int target) {
    int[] arr =new int[2];
    int left=0;
    int right= nums.length-1;
    while(left<right){
        if((nums[left]+nums[right])==target){
            arr[0]=left+1;
            arr[1]=right+1;
            return arr;
        }
        else if((nums[right]+nums[left])<target){
            left++;
        }
        else if(nums[right]+nums[left]>target){
            right--;
        }
    }
    return arr;
    }
}