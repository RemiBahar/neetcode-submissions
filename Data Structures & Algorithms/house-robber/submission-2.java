class Solution {
    /**
       
    [2,9,8,3,6]



    */
    public int rob(int[] nums) {
        int[] memo = new int[nums.length];

        return dfs(0, nums, memo);
    }

    public int dfs(int index, int[] nums, int[] memo){
        // Base case - exceeded array
        if(index >= nums.length){
            return 0;
        }

        // Base case memo
        if(memo[index] != 0 ){
            return memo[index];
        }

        // Include 
        int include = nums[index] + dfs(index + 2, nums, memo);

        // Exclude 
        int exclude = dfs(index + 1, nums, memo);

        int result = Math.max(include, exclude);
        memo[index] = result;
        
        return result;
    }
}
