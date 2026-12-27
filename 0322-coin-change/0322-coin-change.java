class Solution {
    public int coinChange(int[] coins, int amount) {
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, amount + 1); // "impossible" placeholder
    dp[0] = 0;                   // 0 coins needed to make 0

    for (int sum = 1; sum <= amount; sum++) {
        for (int coin : coins) {
            if (sum >= coin) {
                dp[sum] = Math.min(dp[sum], 1 + dp[sum - coin]);
            }
        }
    }

    return dp[amount] > amount ? -1 : dp[amount];
}
    
}