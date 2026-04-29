class Solution {
    int minCombo;
    public int coinChange(int[] coins, int amount) {
        minCombo = 100000;

        int[] descending = Arrays.stream(coins)
        .boxed()
        .sorted(Comparator.reverseOrder())
        .mapToInt(Integer::intValue)
        .toArray();

        //dfs(descending, total, amount);
        dfs(descending, 0, amount, 0);
        return minCombo == 100000 ? -1 : minCombo;
    }

    public void dfs(int[] coins, int index, int amount, int numCoins){
        // Base case target 0
        if(amount == 0){
            //System.out.println(String.format("Found solution with %s coins", numCoins));
            minCombo = Math.min(minCombo, numCoins);
            return;
        }

        

        // Base case exhausted coins
        if(index >= coins.length){
            //System.out.println("Exceeded coins");
            return;
        }
        
        // Base case impossible
        if(coins[index] > amount){
            //System.out.println(String.format("Impossible to reach target %s from coin %s", amount, coins[index]));
            dfs(coins, index + 1, amount, numCoins);
            return;
        }

        // Base case not optimal
        if(numCoins > minCombo){
            return;
        }
        
        //System.out.println(String.format("Target is %s for coin %s", amount, coins[index]));

        int maxChoose = amount / coins[index];

        for(int choose = maxChoose; choose >= 0; choose--){
            int newTarget = amount - (choose * coins[index]);
            dfs(coins, index + 1, newTarget, numCoins + choose);
        }

        
       
        return;
        //return dfs(coins, index + 1, newTarget, numCoins + numChoose);

    }


}
