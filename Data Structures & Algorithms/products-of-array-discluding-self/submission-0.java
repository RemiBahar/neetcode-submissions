class Solution {
    public int[] productExceptSelf(int[] nums) {
        // Get total product - O(N)
        int totalProduct = 1;
        int totalZeros = 0;

        for(int num : nums){
            totalProduct = totalProduct * num;

            if(num == 0){
                totalZeros += 1;
            }
        }

        // Get answer
        int[] result = new int[nums.length];

        for(int index = 0; index < nums.length; index++){
            int num = nums[index];

            if(num == 0 && totalZeros == 1){
                int productWithoutNum = 1;

                for(int subIndex = 0; subIndex < nums.length; subIndex++){
                    if(subIndex == index){
                        continue;
                    } else {
                        productWithoutNum = productWithoutNum * nums[subIndex];
                    }
                }

                result[index] = productWithoutNum;
            }
            else if(num == 0 && totalZeros > 1){
                int productWithoutNum = 0;
                result[index] = productWithoutNum;
            }
            else{
                int productWithoutNum = totalProduct/num;
                result[index] = productWithoutNum;
            }
        }

        return result;

    }
}  
