class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] memo = new int[amount + 1];
        Arrays.fill(memo, amount + 1);


        memo[0] = 0;

        for(int i = 1; i <= amount; i++){
            for(int coin: coins){
                if(i - coin >= 0){
                    memo[i] = Math.min(memo[i], 1 + memo[i - coin]);
                }
            }
        }
        
        return memo[amount] == amount + 1 ? -1: memo[amount];
        
    }
}
