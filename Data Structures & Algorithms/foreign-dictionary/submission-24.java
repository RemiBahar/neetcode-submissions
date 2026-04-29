class Solution {
    String result;
    public String foreignDictionary(String[] words) {
      Map<Character, Set<Character>> graph = new HashMap<>();
      result = "";

      // Build set of all chars
      Set<Character> charSet = new HashSet<>();

      for(int wordIndex = 0; wordIndex < words.length; wordIndex++){
        for(int charIndex = 0; charIndex < words[wordIndex].length(); charIndex++){
          charSet.add(words[wordIndex].charAt(charIndex));
        }
      }

      // Compare words
      for(int wordIndex = 1; wordIndex < words.length; wordIndex++){
        String lowWord = words[wordIndex - 1];
        String highWord = words[wordIndex];

        int maxIndex = Math.min(lowWord.length(), highWord.length());
        
        for(int charIndex = 0; charIndex < maxIndex; charIndex++){
          Character lowChar = lowWord.charAt(charIndex);
          Character highChar = highWord.charAt(charIndex);

          if(lowChar != highChar){
            // Connect lowChar -> highChar
            if(!graph.containsKey(lowChar)){
              graph.put(lowChar, new HashSet<>());
            }

            graph.get(lowChar).add(highChar);

            // Add highChar if not present
            if(!graph.containsKey(highChar)){
              graph.put(highChar, new HashSet<>());
            }

            // Only compare most significant char
            break;
          }
        }

        if(lowWord.length() > highWord.length() && lowWord.startsWith(highWord)){
          return ""; // invalid
        } 
      }

      // Start DFS from each char
      Set<Character> visited = new HashSet<>();
      Set<Character> visiting = new HashSet<>();

      System.out.println("Graph is " + graph);

      for(Character startChar : charSet){
        // ONly conduct DFS if not done already
        if(!visited.contains(startChar)){
          // Conduct DFS and exit if cycle
          if(!dfs(startChar, graph, visited, visiting)){
            return "";
          }
        }
      }
      
      System.out.println("Result reversed is " + result);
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
    public Boolean dfs(Character currentChar, Map<Character, Set<Character>> graph, Set<Character> visited, Set<Character> visiting){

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
      if(graph.containsKey(currentChar)){
        Set<Character> neighbours = graph.get(currentChar);

        // Call DFS on neighbours
        visiting.add(currentChar);
        for(Character nextChar : neighbours){
          if(nextChar != currentChar && !dfs(nextChar, graph, visited, visiting)){
            return false;
          }
        }
        visiting.remove(currentChar);
      }

      visited.add(currentChar);

      // Return string 
      result += currentChar.toString();
      System.out.println(String.format("Result for %s is %s", currentChar, result));
      return true;
    }

    
}
