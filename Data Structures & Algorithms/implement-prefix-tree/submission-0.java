class PrefixTree {
    TrieNode root = new TrieNode();

    public PrefixTree() {
        this.root = new TrieNode(); 
    }

    // TrieNode class for nodes in trie
    public static class TrieNode {
        boolean isEndOfWord;
        Map<Character, TrieNode> children;

        public TrieNode(){
            this.isEndOfWord = false;
            this.children = new HashMap<>();
        }
    }

    public void insert(String word) {
        TrieNode currentParent = this.root;

        // Add each letter in word to trie
        for(int index = 0; index < word.length(); index++){
            char currentChar = word.charAt(index);

            // Create a new child if it doesnt exist
            if(!currentParent.children.containsKey(currentChar)){
                currentParent.children.put(currentChar, new TrieNode());
            }

            // Update end of word for end of word
            if(index == word.length() - 1){
                currentParent.children.get(currentChar).isEndOfWord = true;
            }

            // Move to next child
            currentParent = currentParent.children.get(currentChar);
        }

        return;
    }

    public boolean search(String word) {
        TrieNode currentParent = this.root;

        for(int index = 0; index < word.length(); index++){
            char currentChar = word.charAt(index);

            // Exit if not matching letter
            if(!currentParent.children.containsKey(currentChar)){
                return false;
            }

            // Move along
            currentParent = currentParent.children.get(currentChar);
        }

        return currentParent.isEndOfWord; // return true if end of word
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
}
