class Solution {
    /**
        [9,1,4,2,3,3,7]

        Brute-force (2^N):
            Track max sequence length
            Start from each index - O(N)
            For each num > currentNum:
                Recursively call dfs containing num O(N)
                Continue dfs without num O(N)

        dfs(int[] nums, int index, int currentNum, int sequenceLength):
            
    */
    public int lengthOfLIS(int[] nums) {
        int maxSequence = 0;
        int[] memo = new int[nums.length];

        for(int index = 0; index < nums.length; index++){
            maxSequence = Math.max(dfs(nums, index, Integer.MIN_VALUE, memo), maxSequence);
        }

        return maxSequence;
    }

    public int dfs(int[] nums, int index, int currentNum, int[] memo){
        // Base case 1 - finished scanning array
        if(index >= nums.length){
            return 0;
        }

        // Base case 2 - have memo
        if(memo[index] > 0){
            return memo[index];
        }

        // Try with and without num when num higher
        if(nums[index] > currentNum){
            int include = 1 + dfs(nums, index + 1, nums[index], memo);
            int exclude = dfs(nums, index + 1, currentNum, memo);
            return Math.max(include, exclude);
        } 
        // Continue scan
        else {
            return dfs(nums, index + 1, currentNum, memo);
        }
        
    }
}
