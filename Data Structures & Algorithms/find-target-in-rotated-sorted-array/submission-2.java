class Solution {
    public int search(int[] nums, int target) {
        int leftIndex = 0;
        int rightIndex = nums.length - 1;
        int middleIndex = nums.length / 2;

        // Guard
        if(nums.length == 1){
            return nums[0] == target ? 0 : -1;
        } else if(nums.length == 0){
            return -1;
        }

        while(rightIndex - leftIndex > 1){
            if (
                (nums[leftIndex] > nums[middleIndex] && target >= nums[middleIndex] && target <= nums[rightIndex]) || // sorted in right half and target in right half
                (nums[leftIndex] < nums[middleIndex] && nums[rightIndex] > nums[middleIndex] && target > nums[middleIndex]) || // sorted array and target in rihgt half
                (nums[rightIndex] < nums[middleIndex] && (target > nums[middleIndex] || target < nums[leftIndex])) // sorted in left half but target not in left half
                ){
                    leftIndex = middleIndex;
                    middleIndex = (leftIndex + rightIndex) / 2;
                    //System.out.println("Searching right half");
            } else {
                rightIndex = middleIndex;
                middleIndex = (leftIndex + rightIndex) / 2;
                //System.out.println("Searching left half");
            }
        }

        //System.out.println(String.format("Final indices left: %d, right: %d", leftIndex, rightIndex));
        if(nums[leftIndex] == target){
            return leftIndex;
        } else if(nums[rightIndex] == target){
            return rightIndex;
        } else {
            return -1;
        }
    }
}
