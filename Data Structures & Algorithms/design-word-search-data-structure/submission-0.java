class WordDictionary {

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
