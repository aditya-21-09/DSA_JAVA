class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        Boolean[][][] memo = new Boolean[m + 1][n + 1][2000];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int m = s1.length();
        int n = s2.length();

        if (i == m && j == n) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff - val, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff + val, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (diff > 0) {
            if (i < m) {
                return memo[i][j][diff + 1000] = dfs(s1, s2, i + 1, j, diff - 1, memo);
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (diff < 0) {
            if (j < n) {
                return memo[i][j][diff + 1000] = dfs(s1, s2, i, j + 1, diff + 1, memo);
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
            return memo[i][j][diff + 1000] = dfs(s1, s2, i + 1, j + 1, 0, memo);
        }

        return memo[i][j][diff + 1000] = false;
    }
}
