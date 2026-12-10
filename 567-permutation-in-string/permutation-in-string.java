
import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) return false;

        int[] a = new int[26];
        int[] b = new int[26];

        // Build frequency arrays
        for (int i = 0; i < n; i++) {
            a[s1.charAt(i) - 'a']++;
            b[s2.charAt(i) - 'a']++;
        }

        // Sliding Window
        for (int i = n; i < m; i++) {

            if (Arrays.equals(a, b)) {
                return true;
            }
            b[s2.charAt(i) - 'a']++;
            b[s2.charAt(i - n) - 'a']--;
        }

        return Arrays.equals(a, b);
    }
}
