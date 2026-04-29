class Solution {
    public record IntPair(int min, int max){};

    public int longestConsecutive(int[] nums) {
        // Keep track of longest sequence and map of ranges
        int longestSequence = 0;
        Map<Integer, IntPair> rangeMap = new HashMap<>();

        if(nums.length == 0){
            return 0;
        }

        // Iterate nums
        for(int num : nums){
            IntPair updatedPair = new IntPair(num, num);

            if(rangeMap.containsKey(num - 1) ){
                IntPair prevPair = rangeMap.get(num - 1);

                int min = Math.min(updatedPair.min(), prevPair.min());
                int max = Math.max(updatedPair.max(), prevPair.max());

                updatedPair = new IntPair(min, max);
            }

            if(rangeMap.containsKey(num + 1)){
                IntPair nextPair = rangeMap.get(num + 1);

                int min = Math.min(updatedPair.min(), nextPair.min());
                int max = Math.max(updatedPair.max(), nextPair.max());

                updatedPair = new IntPair(min, max);
            }

            rangeMap.put(num, updatedPair);


            rangeMap.put(updatedPair.min(), updatedPair);
            rangeMap.put(updatedPair.max(), updatedPair);

            int difference = Math.abs(updatedPair.max() - updatedPair.min());

            if(difference > longestSequence){
                longestSequence = difference;
            }

            

        }

        return longestSequence + 1;
    }
}
