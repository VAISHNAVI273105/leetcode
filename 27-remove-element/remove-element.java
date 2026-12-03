class Solution {
    public int removeElement(int[] nums, int val) {
        int len = nums.length;
        int[] arr = new int[len];
        int count=0;

        int index = 0;

    
        for (int i = 0; i < len; i++) {
            if (nums[i] == val) {
                count++;
            }
            else {
                arr[index] = nums[i];
                index++;
            }
        }

    
        while (index < len) {
            arr[index] = val;
            index++;
        }

        for (int i = 0; i < len; i++) {
            nums[i] = arr[i];
        }
        return len-count;
        
        
    }
}