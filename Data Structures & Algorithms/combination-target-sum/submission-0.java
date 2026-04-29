class Solution {
    Set<List<Integer>> result = new HashSet<>();
    int count = 0;

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        result = new HashSet<>();
        count = 0;

        combinationSum(nums, target, new ArrayList<>(), 0);

        return new ArrayList<>(result);
    }

    public void combinationSum(int[] nums, int target, List<Integer> currentCombination, int currentIndex){
        // Base case 1 - current combination valid
        if(target == 0){
            result.add(currentCombination);
            return;
        }

        // Base case 2 - current combination is invalid
        if(target < 0){
            return;
        }

        // Recursive step - try each number in nums
        for(int index = currentIndex; index < nums.length; index++){
            List<Integer> newCombination = new ArrayList<>(currentCombination);
            newCombination.add(nums[index]);
            Collections.sort(newCombination);

            combinationSum(nums, target - nums[index], newCombination, index);
        }
    }
}
