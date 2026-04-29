class Solution {
    /**
        Simplify:
        Window (interested in start and end and product)

        Start from each index:
            Iterate right keeping track of max global product

        O(N^2)

    */

    // x1*x2*x3*x4 = product
    // before_x3 = x1*x2;
    // x3_product = product/before_x3 = x3*x4;
    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;

        // Start from each num
        for(int startIndex = 0; startIndex < nums.length; startIndex++){
            int newMax = product(startIndex, nums);
            max = Math.max(max, newMax);
        }

        return max;
    }

    public int product(int startIndex, int[] nums){
        int max = nums[startIndex];
        int product = nums[startIndex];

        for(int endIndex = startIndex + 1; endIndex < nums.length; endIndex++){
            product = product * nums[endIndex];
            max = Math.max(max, product);
        }

        return max;
    }
}
