/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n=mountainArr.length();
         int low=0;
        int high=n-1;
        while(low<high){
            int mid=low+(high-low)/2;
            int value=mountainArr.get(mid);
            int value2=mountainArr.get(mid+1);

            if(value<value2){
                low=mid+1;
            }
            else{
                high=mid;

            }

        }
        int peak = low;
        int l=0;
        int r=peak;
        while(l<=r){
            int mid=l+(r-l)/2;
            int val=mountainArr.get(mid);
            if(val==target) return mid;
            else if(target<val){
               r =mid-1;
            }
            else{
                l=mid+1;
            }

        }
        low=peak+1;
        high=n-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int value=mountainArr.get(mid);
            if(value==target) return mid;
            else if(target<value){
                low = mid+1;

            }
            else{
                high = mid -1;
            }
        }
        return -1;
    }
}