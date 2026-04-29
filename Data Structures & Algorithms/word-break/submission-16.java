class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        // Memo
        Boolean[] memo = new Boolean[s.length()];
        
        // Convert to map
        Set<String> wordSet = new HashSet<>();
        for(String word : wordDict){
            wordSet.add(word);
        }

        // Call DFS
        return dfs(s, wordSet, 0, 0, memo);
    }

    public boolean dfs(String s, Set<String> wordSet, int startIndex, int index, Boolean[] memo){
        // Base case 1 - reached past end of word
        if(index >= s.length()){
            return false;
        }

        // Base case 2 - found solution 
        if(memo[startIndex] != null){
            return memo[startIndex];
        }

        String word = s.substring(startIndex, index + 1);

        // Base case 3 - end of word
        if(index == s.length() - 1){
            return wordSet.contains(word);
        }

        // Recursive step
        Boolean result = dfs(s, wordSet, startIndex, index + 1, memo);

        // Try including 
        if(wordSet.contains(word)){
            Boolean include = dfs(s, wordSet, index + 1, index + 1, memo);
            result = result || include;
            memo[startIndex] = result;
        }

        
        return result;
    }
}
