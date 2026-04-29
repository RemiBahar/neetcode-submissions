class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        pair_map = {}

        for index in range(len(nums)):
            num = nums[index]

            # Check if num in map and return solution if so
            if num in pair_map:
                other_num_index = pair_map[num]
                other_num = nums[other_num_index]
                
            
                return [other_num_index, index]
            # Otherwise add required difference to map
            else:
                pair_map[target - num] = index


        