class Solution {
    /**
       
    [2,9,8,3,6]



    */
    public int rob(int[] nums) {
        int[] excluding = new int[nums.length];
        int[] including = new int[nums.length];

        return dfs(0, nums, excluding, including);
    }

    public int dfs(int index, int[] nums, int[] including, int[] excluding){
        // Base case - exceeded array
        if(index >= nums.length){
            return 0;
        }

        // Base case memo
        if(including[index] != 0 && excluding[index] != 0){
            return Math.max(including[index], excluding[index]);
        }

        // Include 
        int include = nums[index] + dfs(index + 2, nums, including, excluding);
        including[index] = include;

        // Exclude 
        int exclude = dfs(index + 1, nums, including, excluding);
        excluding[index] = exclude;

        return Math.max(include, exclude);
    }
}
