class Solution {
    /**

    Pass 1:
    Start at first num and loop right tracking running total in array and max total num

    Pass 2-n:
    Start at num, subtract previous from every num

    Time Complexity: O(N^2)
    Space Complexity: O(N)

    */
    public int maxSubArray(int[] nums) {
        // Track max
        Integer max = Integer.MIN_VALUE;

        // First pass
        int[] totals = new int[nums.length];

        int total = 0;

        for(int index = 0; index < nums.length; index++){
            // Update total
            total += nums[index];
            totals[index] = total;

            max = Math.max(max, total);
        }

        // Remaining passes
        for(int startIndex = 1; startIndex < nums.length; startIndex++){
            int prevNum = nums[startIndex - 1];

            // Remove prev index contribution
            for(int endIndex = startIndex; endIndex < nums.length; endIndex++){
                int current = totals[endIndex];
                int newNum = current - prevNum;
                totals[endIndex] = newNum;

                max = Math.max(max, newNum);
            }
        }

        return max;
    }
}
