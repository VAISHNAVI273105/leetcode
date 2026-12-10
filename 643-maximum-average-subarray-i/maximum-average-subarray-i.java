
class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int left = 0;
        int right = 0;
        int sum = 0;
        int t = 0;
        while(t < k) {
            sum = sum + nums[right];
            t++;
            right++;
        }

        int best = sum;

        // Slide the window
        while(right < nums.length) {

            sum = sum - nums[left];
            left++;

            sum = sum + nums[right];
            right++;

            if(sum > best) {
                best = sum;
            }
        }

        return (double) best / k;
    }
}
