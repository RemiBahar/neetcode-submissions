class Solution {
    public record Key(Integer index1, Integer index2, String subsequence){};

    public int longestCommonSubsequence(String text1, String text2) {
        Map<Key,Integer> memo = new HashMap<>(); 
        return dfs(text1, 0, text2, 0, "", memo);
    }

    /**
        If end of word1, word2:
            Exit with current string length
        
        If letter is the same:
            Increment index1, index2

        If letters are different:
            Increment index2 keep index1
            Increment index1 keep index2
            Keep whichever has longest result
    */

    /**
        DCAT, ECRABT

        Longest is CAT
    */
    public Integer dfs(String text1, int index1, String text2, int index2, String subsequence, Map<Key, Integer> memo){
        Key key = new Key(index1, index2, subsequence);

        // Exit if cached result
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        
        // Exit if out of bounds
        if(index1 >= text1.length() || index2 >= text2.length()){
            return subsequence.length();
        }

        //System.out.println(String.format("Index 1: %s, Index 2: %s, Subsequence: %s", index1, index2, subsequence));


        // Continue if letters are the same
        if(text1.charAt(index1) == text2.charAt(index2)){
            subsequence += text1.charAt(index1);
            return dfs(text1, index1 + 1, text2, index2 + 1, subsequence, memo);
        }

        // If letters different try both indexes
        Integer result1 = dfs(text1, index1 + 1, text2, index2, subsequence, memo);
        Integer result2 = dfs(text1, index1, text2, index2 + 1, subsequence, memo);

        // Cache best result
        Integer bestResult = Math.max(result1, result2);
        memo.put(key, bestResult);

        return bestResult;
    }
}
