class Solution {
    Map<Character, Set<Character>> graph;
    Set<Character> lowest;
    Set<Character> visited;
    Set<Character> visiting;
    Set<Character> charSet;
    String result;
    
    public String foreignDictionary(String[] words) {
      /**
        Construct graph from words where letter points to other letters 
        Use DFS to get order?

        Graph of Char:LinkedList<Char> 

        Consider 
        A: B, C
        B: C
        C: 
        We use post order DFS to ensure we do things in the right order
      */

      graph = new HashMap<>();
      lowest = new HashSet<>();
      charSet = new HashSet<>();
      result = "";

      if(words.length == 1){
        return words[0];
      }

      // Compare words
      for(int wordIndex = 1; wordIndex < words.length; wordIndex++){
        String lowWord = words[wordIndex - 1];
        String highWord = words[wordIndex];

        for(Character charAdd : lowWord.toCharArray()){
          charSet.add(charAdd);
        }

        for(Character charAdd : highWord.toCharArray()){
          charSet.add(charAdd);
        }

        if(!compareWords(lowWord, highWord)){
          return "";
        }
      }

      System.out.println("Charset is " + charSet);

      if(charSet.size() > graph.size()){
        System.out.println("do something!");
        for(int wordIndex = 1; wordIndex < words.length; wordIndex++){
          String lowWord = words[wordIndex - 1];
          String highWord = words[wordIndex];

          int maxLength = Math.min(lowWord.length(), highWord.length());
          
          for(int charIndex = 0; charIndex < maxLength; charIndex++){
            
              Character lowChar = lowWord.charAt(charIndex);
              Character highChar = highWord.charAt(charIndex);

              // zyx

              if(!graph.containsKey(lowChar) || !graph.containsKey(highChar)){
                  
                  System.out.println(String.format("Connecting %s to %s", lowChar, highChar));
                  connect(lowChar, highChar);
                }
            
          }
        
        }
      }

      return getOrder(lowest, graph);
    }

    /**
      Compare words based on first different char
    */
    public Boolean compareWords(String lowWord, String highWord){
      

      // Compare first different char
      int maxLength = Math.min(lowWord.length(), highWord.length());
      for(int wordIndex = 0; wordIndex < maxLength; wordIndex++){  
        

        Character lowChar = lowWord.charAt(wordIndex);
        Character highChar = highWord.charAt(wordIndex);

        if(lowChar != highChar){
          System.out.println(String.format("Connecting %s to %s", lowChar, highChar));
          connect(lowChar, highChar);
          return true;
        }
      }

      return lowWord.length() <= highWord.length();
    }

    /**
    connect(n, f):
          Add f to n entry (n, f). Lowest: n
          graph.put(low, high);
        connect(h, e):
          Add e to h entry (he nf). Lowest n, h
          graph.put(n, h);
        connect(r, n):
          Add n to r entry  (he rnf). Lowest h,r

        connect(e, r):
          Add r to e entry (hernf). Lowest h
          */
    public void connect(Character low, Character high){
      Boolean addToLowest = false;
      charSet.add(low);
      charSet.add(high);

      // Add entry for low if not exists
      if(!graph.containsKey(low)){
        addToLowest = true;
        graph.put(low, new HashSet<>());
      }

      // Add entry for high if not exists
      if(!graph.containsKey(high)){
        graph.put(high, new HashSet<>());
      }

      // Join low to high
      graph.get(low).add(high);

      // Remove high from lowest
      if(lowest.contains(high)){
        lowest.remove(high);
      }

      // Add low to lowest
      if(addToLowest){
        lowest.add(low);
      }
    }

    /**
      Uses DFS to get order from set of starting chars
    */
    public String getOrder(Set<Character> lowest, Map<Character, Set<Character>> graph){
        System.out.println("Lowest is " + lowest);
        System.out.println("Graph is " + graph);
        
        Iterator<Character> it = lowest.iterator();

        // Exit if no valid order
        if (!it.hasNext()) {
            System.out.println("No valid order found");
            return "";
        }

        // Return any valid order
        Character first = it.next();
        visited = new HashSet<>();
        visiting = new HashSet<>();
        
        // Run DFS for all characters in charSet
    for (Character c : charSet) {
        if (!visited.contains(c)) {
            if (!dfs(c, graph)) {
                return ""; // cycle detected
            }
        }
    }

        String reversed = "";
        for (int i = result.length() - 1; i >= 0; i--) {
            reversed += result.charAt(i); // inefficient for long strings
        }

        return reversed;
    }

    /**
    n:f
    h:e
    r:n
    e:r

    lowest h

    hernf
    */
    public Boolean dfs(Character currentChar, Map<Character, Set<Character>> graph){
      // Base case - exit if invalid char
      if(!graph.containsKey(currentChar)){
        System.out.println("Char not in graph " + currentChar);
        return true;
      }
      // Base case - exit if visited
      if(visited.contains(currentChar)){
        System.out.println("Char visited " + currentChar);
        return true;
      }

      if(visiting.contains(currentChar)){
        System.out.println("Char visiting " + currentChar);
        return false;
      }

      // Recursive case
      Set<Character> neighbours = graph.get(currentChar);
      //result += currentChar.toString();

      // Call DFS on neighbours
      visiting.add(currentChar);
      for(Character nextChar : neighbours){
        if(nextChar != currentChar && !dfs(nextChar, graph)){
          return false;
        }
      }
      visiting.remove(currentChar);

      visited.add(currentChar);

      // Return string 
      System.out.println(String.format("Result for %s is %s", currentChar, result));
      result += currentChar.toString();
      return true;
    }

    
}
