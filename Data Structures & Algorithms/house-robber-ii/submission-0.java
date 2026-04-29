class Solution {
    /**
       
    [2,9,8,3,6]



    */
    public int rob(int[] nums) {
        int[] memo = new int[nums.length];
        
        int include = dfs(0, nums, memo, true);
        memo = new int[nums.length];
        int exclude = dfs(0, nums, memo, false);

        return Math.max(include, exclude);
    }

    public int dfs(int index, int[] nums, int[] memo, Boolean includeFirst){
        // Base case - exceeded array
        if(index >= nums.length){
            return 0;
        }

        // Base case - 0 or n
        if(index == 0 && includeFirst){
            return nums[index] + dfs(index + 2, nums, memo, includeFirst);
        } else if(index == 0 && !includeFirst){
            return dfs(index + 1, nums, memo, includeFirst);
        } 
        
        if(index == nums.length - 1 && includeFirst){
            return 0;
        } else if(index == nums.length - 1 && !includeFirst){
            return nums[index];
        }

        // Base case memo
        if(memo[index] != 0 ){
            return memo[index];
        }

        // Include 
        int include = nums[index] + dfs(index + 2, nums, memo, includeFirst);

        // Exclude 
        int exclude = dfs(index + 1, nums, memo, includeFirst);

        int result = Math.max(include, exclude);
        memo[index] = result;
        
        return result;
    }
}
