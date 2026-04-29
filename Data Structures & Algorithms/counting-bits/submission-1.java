class Solution {
    /**
    0 -> 0000
    1 -> 0001 (1 & 1) = 1. 1 + 0 = 1. (num & 1) + result[num - 1]
    2 -> 0010. (2 & 1) + result[1] = 0 + 1 = 1
    3 -> 0011 (3 & 1) + result[2] = 1 + 1 = 2
    4 -> 0100. (4 & 1) + result[3] = 2 but should be 1
    5 ->
    
     */
    // O(32n) where n is number and d is bit size eg 32
    public int[] countBits(int n) {
        int[] result = new int[n + 1];
        result[0] = 0;

        for(int num = 1; num <= n; num++){
            result[num] = (num & 1) + result[num >> 1];
        }

        return result;
    }
}
