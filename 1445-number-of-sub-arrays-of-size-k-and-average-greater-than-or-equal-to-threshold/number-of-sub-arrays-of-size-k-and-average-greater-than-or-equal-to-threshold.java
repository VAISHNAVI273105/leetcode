class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int t = 0;
        int v=0;
        while(t < k) {
            sum = sum + nums[right];
            t++;
            right++;
        }

        int best = sum;
        if(sum/k >= threshold){
                v++;
            }

        // Slide the window
        while(right < nums.length) {

            sum = sum - nums[left];
            left++;

            sum = sum + nums[right];
            right++;

            if(sum/k >= threshold){
                v++;
            }
        }

       return v; 
    }
}
    