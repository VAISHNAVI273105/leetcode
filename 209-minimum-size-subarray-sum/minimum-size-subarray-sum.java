
class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int right = 0;
        int sum = 0;
        int min = 999999;

        while(right < nums.length) {

            sum = sum + nums[right];

            while(sum >= target) {

                int count = right - left + 1;

                min = Math.min(count, min);

                sum = sum - nums[left];
                left++;
            }

            right++;
        }

        if(min == 999999) {
            return 0;
        }

        return min;
    }
}
