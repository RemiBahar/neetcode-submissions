class Solution {
    /**
        Brute-force:
        Start from 0 and try jumping nums[i]

        DFS from one

        Exit condition: i == nums.length - 1
        Exit 2: nums[i] == 0


        Recursive case:
        call dfs on 1..nums[i]
    */
    boolean result;
    boolean[] visited;
    public boolean canJump(int[] nums) {
        result = false;
        visited = new boolean[nums.length];
        dfs(nums, 0);
        return result;
    }

    public void dfs(int[] nums, int index){
        if(result){
            return;
        }

        if(index >= nums.length - 1){
            result = true;
            return;
        }

        if(nums[index] == 0){
            return;
        }

        if(visited[index]){
            return;
        }

        for(int next = 1; next <= nums[index]; next++){
            dfs(nums, index + next);
        }

        visited[index] = true;

        return;
    }
}
