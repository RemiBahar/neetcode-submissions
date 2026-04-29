class Solution {

    int[] memo;
    public int numDecodings(String s) {
        // Add memo
        memo = new int[s.length() + 1];
        Arrays.fill(memo, -1);

        return dfs(s, 0);
    }

 
    public int dfs(String s, int index){
        // Exit if memo has value
        if(memo[index] != -1){
            return memo[index];
        }

        // Exit if at end
        if(index == s.length()){
            return 1;
        }

        // Exit if current is 0 (cant start with 0)
        if(s.charAt(index) == '0'){
            return 0;
        }

        int total = 0;

        // Take current char
        total += dfs(s, index +1);

        // Take current char and next char
        if(index + 1 < s.length()){
            // Check num is valid
            int num = Integer.valueOf("" + s.charAt(index) + s.charAt(index + 1));

            if(num <= 26){
                total += dfs(s, index + 2);
            }
        }
        
        // Exit end of recursion
        memo[index] = total;
        return total;
    }
}