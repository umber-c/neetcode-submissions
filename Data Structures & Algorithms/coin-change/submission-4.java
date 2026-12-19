class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        for (int i = 0; i < coins.length; i++) {
            if (coins[i] > amount) {
                continue;
            }
            dp[coins[i]] = 1;
        }
        for (int a = 1; a <= amount; a++) {
            int minCost = Integer.MAX_VALUE;
            for (int i = 0; i < coins.length; i++) {
                if (a < coins[i]) {
                    continue;
                }
                if (dp[a - coins[i]] == Integer.MAX_VALUE) {
                    continue;
                }
                minCost = Math.min(minCost, dp[a - coins[i]] + dp[coins[i]]);
            }
            dp[a] = minCost;
        }
        if(dp[amount] == Integer.MAX_VALUE) return -1;
        return dp[amount];
    }
}
