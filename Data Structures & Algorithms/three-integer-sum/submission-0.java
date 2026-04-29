class Solution {
    record IntPair(int min, int max){};

    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> resultSet = new HashSet<>(); // ensure we dont insert duplicate triplets
        List<List<Integer>> result = new ArrayList<>();

        for(int index = 0; index < nums.length; index++){
            int num = nums[index];
            int target = 0 - num;
            Set<IntPair> twoSumResult = twoSum(nums, target, index);

            for(IntPair pair : twoSumResult){
                List<Integer> tripletSet = Arrays.asList(num, pair.min(), pair.max());
                Collections.sort(tripletSet);

                if(!resultSet.contains(tripletSet)){
                    List<Integer> tripletList = new ArrayList<>(tripletSet);

                    result.add(tripletList);
                    resultSet.add(tripletSet);
                }
            }
        }

        return result;
    }

    public Set<IntPair> twoSum(int[] nums, int targetSum, int indexToSkip){
        Set<Integer> numSet = new HashSet<>();
        Set<IntPair> result = new HashSet<>();

        for(int index = 0; index < nums.length; index++){
            int num = nums[index];

            if(index == indexToSkip){
                continue;
            }

            int target = targetSum - num;

            if(numSet.contains(target)){
                int otherNum = target;

                int min = Math.min(num, otherNum);
                int max = Math.max(num, otherNum);

                result.add(new IntPair(min, max));
            }

            numSet.add(num);
        }

        return result;
    }


}
