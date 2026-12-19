class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        int[] dp1 = new int[n + 4];
        int[] dp2 = new int[n + 4];

        // Scenario 1: First house is robbed
        dp1[n - 1] = 0;

        for (int i = n - 2; i >= 0; i--) {
            dp1[i] = nums[i] + Math.max(dp1[i + 2], dp1[i + 3]);
        }

        // Scenario 2: First house is not robbed
        dp2[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 1; i--) {
            dp2[i] = nums[i] + Math.max(dp2[i + 2], dp2[i + 3]);
        }

        return Math.max(dp1[0], Math.max(dp2[1], dp2[2]));
    }
}