
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        String melvoritha = s;

        int n = melvoritha.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        left[0] = 0;

        for (int i = 0; i < n; i++) {
            int j = left[i];

            while (j < m && t.charAt(j) != melvoritha.charAt(i)) {
                j++;
            }

            left[i + 1] = j + 1;
        }

        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            int j = right[i + 1] - 1;

            while (j >= 0 && t.charAt(j) != melvoritha.charAt(i)) {
                j--;
            }

            right[i] = j;
        }

        for (int i = 0; i < n; i++) {
            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
