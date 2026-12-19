class Solution {
    public int rob(int[] nums) {
        int n = nums.length; 
        int[] dp = new int[n+4];

        dp[n] = 0;
        dp[n+1] = 0;
        dp[n+2] = 0;
        dp[n+3] = 0;

        for (int i = n-1; i >=0; i--){
            dp[i] = nums[i] + Math.max(dp[i+2], dp[i+3]);
        }

        return Math.max(dp[0], dp[1]);
        
    }
}
