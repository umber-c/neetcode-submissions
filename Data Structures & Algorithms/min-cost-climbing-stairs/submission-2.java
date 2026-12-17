class Solution {
    public int minCostClimbingStairs(int[] cost) {
        Integer[] memo = new Integer[cost.length];

        int start0 = explore(cost, 0, memo);
        int start1 = explore(cost, 1, memo);

        return Math.min(start0, start1);
    }

    private int explore(int[] cost, int i, Integer[] memo) {
        if (i >= cost.length) {
            return 0;
        }

        if (memo[i] != null) {
            return memo[i];
        }

        int left = explore(cost, i + 1, memo);
        int right = explore(cost, i + 2, memo);

        memo[i] = cost[i] + Math.min(left, right);

        return memo[i];
    }
}