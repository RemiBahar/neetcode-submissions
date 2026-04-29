class Solution {
    public int hammingWeight(int n) {
        int count = 0;

        for(int bitIndex = 31; bitIndex >= 0; bitIndex--){
            int bit = (n >>> bitIndex) & 1;

            if(bit == 1){
                count++;
            }
        }

        return count;
    }
}
