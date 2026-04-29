class Solution {
    public Set<String> result = new HashSet<>();
    public record Point(int row, int col){};

    public List<String> findWords(char[][] board, String[] words) {
        // Reset variables
        result = new HashSet<>();

        // Initialize trie
        WordDictionary trie = new WordDictionary();

        for(String word : words){
            trie.addWord(word);
        }

        // Call DFS on each cell
        for(int rowNo = 0; rowNo < board.length; rowNo++){
            for(int colNo = 0; colNo < board[0].length; colNo++){
                dfs(board, rowNo, colNo, "", trie, new HashMap<>());
            }
        }

        return new ArrayList<>(result);
    }

    public void dfs(char[][] board, int rowNo, int colNo, String currentWord, WordDictionary trie, Map<Point, Boolean> visited){
        // Base case 1 - out of bounds
        if(rowNo < 0 || colNo < 0 || rowNo >= board.length || colNo >= board[0].length){
            return;
        }

        // Base case 2 - cell already visited
        Point point = new Point(rowNo, colNo);
        
        if(visited.containsKey(point) && visited.get(point)){
            return;
        }

        // Found word
        char currentChar = board[rowNo][colNo];
        String newWord = currentWord + currentChar; // TODO - use string builder

        if(trie.search(newWord)){
            result.add(newWord);
        }

        // Base case 3 - not a prefix. Backtrack by exiting
        if(!trie.startsWith(newWord)){
            return;
        }

        // Flag cell as visited
        visited.put(point, true);

        // Recursive step
        dfs(board, rowNo + 1, colNo, newWord, trie, visited);
        dfs(board, rowNo - 1, colNo, newWord, trie, visited);
        dfs(board, rowNo, colNo + 1, newWord, trie, visited);
        dfs(board, rowNo, colNo - 1, newWord, trie, visited);

        // Mark cell as no longer visited
        visited.remove(point);

        return;
    }

    public static class WordDictionary {

        TrieNode root;

        public WordDictionary() {
            this.root = new TrieNode();
        }
        
        public void addWord(String word) {
            TrieNode currentParent = this.root;

            for(int index = 0; index < word.length(); index++){
                char currentChar = word.charAt(index);

                // Create new child node if it doesnt exist
                if(!currentParent.children.containsKey(currentChar)){
                    currentParent.children.put(currentChar, new TrieNode());
                }

                // Ensure end of word set for last letter
                if(index == word.length() - 1){
                    currentParent.children.get(currentChar).isEndOfWord = true;
                }

                // Move to next child node
                currentParent = currentParent.children.get(currentChar);
            }
        }

        public boolean startsWith(String prefix) {
            TrieNode currentParent = this.root;

            for(int index = 0; index < prefix.length(); index++){
                char currentChar = prefix.charAt(index);

                // Exit if not matching letter
                if(!currentParent.children.containsKey(currentChar)){
                    return false;
                }

                // Move along
                currentParent = currentParent.children.get(currentChar);
            }

            return true; // return true 
        }
        
        public boolean search(String word) {
            return search(word, 0, root);
        }

        public boolean search(String word, int wordIndex, TrieNode currentParent){
            // Base case - found word
            if(wordIndex == word.length()){
                return currentParent.isEndOfWord;
            }

            char currentChar = word.charAt(wordIndex);

            // Handle wildcard
            if(currentChar == '.'){
                
                for(Map.Entry<Character, TrieNode> entry : currentParent.children.entrySet()){
                    if(search(word, wordIndex + 1, entry.getValue())){
                        return true;
                    }
                }

                return false;
            }

            // Base case - current letter not found
            if(!currentParent.children.containsKey(currentChar)){
                return false;
            }

            // Recursive step
            return search(word, wordIndex + 1, currentParent.children.get(currentChar));
        }

        public static class TrieNode {
            Map<Character, TrieNode> children;
            boolean isEndOfWord;

            public TrieNode() {
                this.children = new HashMap<>();
                this.isEndOfWord = false;
            }
        }
    }
}
