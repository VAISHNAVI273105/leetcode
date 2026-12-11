class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int ans[] =new int[1001];
        for(int i=0;i<trips.length;i++){
            int pas=trips[i][0];
            int from=trips[i][1];
            int to=trips[i][2];
            ans[from]=ans[from]+pas;
            ans[to]=ans[to]-pas;
        }
        int current=0;
        for(int i=0;i<1001;i++){
            current=current+ans[i];{
                if(current>capacity) {
                    return false;
                }
            }
        }
        return true;
    }
}