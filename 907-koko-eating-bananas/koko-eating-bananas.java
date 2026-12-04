class Solution {
    public int minEatingSpeed(int[] piles, int h) {
       int low=1;
       int high=0;
       for(int x:piles){
        high=Math.max(x,high);
       }
       while(low<=high){
        
        int mid=low+(high-low)/2;
        long hours=time(piles,mid);
        if(hours<=h){
            high=mid-1;
        }
        else{
            low=mid+1;
        }
       }
       return low;
    }
       public long time(int[] pile,int speed){
        long th=0;
        for(int x:pile){
            th=th+(x+speed-1)/speed;

        }
        return th;

       }
    }
