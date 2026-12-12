class Solution {
    public int numberOfSubarrays(int[] nums, int k) {

        // int n=nums.length;

        // for(int i=0;i<n;i++){
        //     if(nums[i]%2==1){
        //         nums[i]=1;
        //     }
        //     else{
        //         nums[i]=0;
        //     }
        // }

        // int left=0;
        // int right=0;
        // int sum=0;
        // int count=0;
        // int prefix=0;

        // while(right<n){

        //     sum=sum+nums[right];

        //     while(sum>k){
        //         sum=sum-nums[left];
        //         left++;
        //         prefix=0;
        //     }

        //     while(left<right && nums[left]==0 && sum==k){
        //         prefix++;
        //         left++;
        //     }

        //     if(sum==k){
        //         count=count+prefix+1;
        //     }

        //     right++;
        // }

        // return count;

    int[] cnt = new int[nums.length + 1];
    cnt[0] = 1;                                 
    int odd = 0, res = 0;
    for (int x : nums) {
        odd += x & 1;                           
        if (odd >= k) res += cnt[odd - k];       
        cnt[odd]++;
    }
    return res;

    }
}