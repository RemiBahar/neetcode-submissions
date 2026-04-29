class Solution {
    public int findMin(int[] nums) {
       if(nums.length == 1){
            return nums[0];
        } 

        if(nums.length == 0){
            return -1;
        }

        int leftIndex = 0;
        int rightIndex = nums.length - 1;
        int middleIndex = nums.length / 2;

        while(rightIndex - leftIndex > 1){
            if(nums[leftIndex] > nums[middleIndex] && nums[rightIndex] > nums[middleIndex]){
                rightIndex = middleIndex;
                middleIndex = (leftIndex + rightIndex) / 2;
            } else if(nums[leftIndex] < nums[middleIndex] && nums[rightIndex] > nums[middleIndex]){
                return nums[leftIndex];
            } else {
                leftIndex = middleIndex;
                middleIndex = (leftIndex + rightIndex) / 2;
            }
        }

        return Math.min(nums[leftIndex], nums[rightIndex]); 
    }
}
