
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, sum = 0, min = Long.MAX_VALUE;
        int ans = 0, n = nums.length;

        for (int x : nums) total += x;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
            long d = Math.abs(sum / (i + 1) -
                    (i == n - 1 ? 0 : (total - sum) / (n - i - 1)));

            if (d < min) {
                min = d;
                ans = i;
                if (d == 0) break;
            }
        }
        return ans;
    }
}
