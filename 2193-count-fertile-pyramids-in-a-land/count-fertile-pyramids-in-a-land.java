
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int ans = 0;
        int[] next = new int[n + 2];
        
        for (int i = m - 1; i >= 0; i--) {
            int[] cur = new int[n + 2];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    cur[j + 1] = 1 + Math.min(next[j],
                        Math.min(next[j + 1], next[j + 2]));
                    ans += cur[j + 1] - 1;
                }
            }
            next = cur;
        }

        next = new int[n + 2];

        for (int i = 0; i < m; i++) {
            int[] cur = new int[n + 2];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    cur[j + 1] = 1 + Math.min(next[j],
                        Math.min(next[j + 1], next[j + 2]));
                    ans += cur[j + 1] - 1;
                }
            }
            next = cur;
        }

        return ans;
    }
}
