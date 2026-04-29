class Solution {
    // O(d)
    public int hammingWeight(int n) {
        int count = 0;

        for(int bitIndex = 31; bitIndex >= 0; bitIndex--){
            int bit = n & 1;

            if(bit == 1){
                count++;
            }

            n >>= 1;
        }

        return count;
    }

    // O(nd) where n is number and d is bit size eg 32
    public int[] countBits(int n) {
        int[] result = new int[n + 1];

        for(int num = 0; num <= n; num++){
            result[num] = hammingWeight(num);
        }

        return result;
    }
}
