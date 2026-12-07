class Solution {
 public int minDays(int[] bloomDay, int m, int k) {
        int low = 0;
        int high = 0;
        for (int day : bloomDay) {
            high = Math.max(high, day);
        }

        int minDays = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (getNumOfBouquets(bloomDay, mid, k) >= m) {
                minDays = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return minDays;
    }
     private int getNumOfBouquets(int[] bloomDay, int mid, int k) {
        int bcnt = 0;
        int count = 0;
        int  n=bloomDay.length;

        for (int i = 0; i <n; i++) {
            if (bloomDay[i] <= mid) {
                count++;
            } else {
                count = 0;
            }

            if (count == k) {
               bcnt++;
                count = 0;
            }
        }

        return bcnt;
    }

}