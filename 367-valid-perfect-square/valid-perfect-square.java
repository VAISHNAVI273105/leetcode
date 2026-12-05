class Solution {
    public boolean isPerfectSquare(int num) {
        int low=1;
        int high=num;
        long sqrt=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            sqrt=(long)mid*mid;
            if(sqrt==num) return true;
            if(sqrt<num){
                low=mid+1;
            }
            else{
                high=mid-1;
            }

            
        }
        return false;
    }
}