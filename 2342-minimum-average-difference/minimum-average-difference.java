class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        int idx = 0;
        long min = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long x = prefix[i] / (i + 1);
            long y = (i == n - 1) ? 0 : (prefix[n - 1] - prefix[i]) / (n - i - 1);
            long z = Math.abs(x - y);
            if (z < min) {
                min = z;
                idx = i;
            }
        }
        return idx;
    }
}