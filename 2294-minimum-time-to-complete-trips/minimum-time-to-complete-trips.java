class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long low=1;
        long minTime = Integer.MAX_VALUE;
        
        for(int x: time){
            minTime = Math.min(minTime,x);
            
        }
        long high = minTime*totalTrips;
        while(low<high){
            long mid=low+(high-low)/2;
            long trips=trip(time,mid,totalTrips);
            if(trips>=totalTrips){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
    public long trip(int[] nums,long capacity,long totalTrips){
        long trips=0;
        for(int x: nums){
            trips=trips+(capacity/x);
            if(trips>=totalTrips){
                return trips;
            }
            }
        return trips;

        
    }
}