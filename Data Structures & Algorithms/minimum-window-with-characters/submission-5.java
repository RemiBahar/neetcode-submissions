public class Solution {
    public String minWindow(String s, String t) {
        // Create counting map of chars in t
        Map<Character, Integer> tMap = new HashMap<>();

        for(char c : t.toCharArray()){
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }

        // Iterate through string with sliding window
        Map<Character, Integer> windowMap = new HashMap<>();
        int remainingChars = t.length();
        int startIndex = 0;
        int endIndex = 0;
        int finalStart = 0;
        int finalEnd = 0;
        int minWindowLength = Integer.MAX_VALUE;
        int windowFoundCount = 0;

        for(int index = 0; index < s.length(); index++){
            

            char currentChar = s.charAt(index);
            //System.out.println(String.format("Processing char %s  at index %s. Remaining chars %s. Window map %s", currentChar, index, remainingChars, windowMap.toString()));

            if(tMap.containsKey(currentChar)){
                if(windowMap.getOrDefault(currentChar, 0) < tMap.get(currentChar)){
                    remainingChars--;
                }

                windowMap.put(s.charAt(index), windowMap.getOrDefault(s.charAt(index), 0) + 1);
            }

            if(remainingChars == 0){
                
                // Slide left pointer to minimize window
                while(startIndex <= index){
                    char startChar = s.charAt(startIndex);
                    //System.out.println("Attempting to slide start index from " + startIndex + " to " + (startIndex + 1));

                    if(windowMap.containsKey(startChar)){
                        if(windowMap.get(startChar) > tMap.get(startChar)){
                            windowMap.put(startChar, windowMap.get(startChar) - 1);
                        } else {
                            // Can't remove this char, would lose a needed char
                            //System.out.println("Window found from " + startIndex + " to " + (index - 1));
                            //System.out.println("Current min window length: " + minWindowLength);
                            //System.out.println("Current window length: " + (index - startIndex));
                            
                            if((index - startIndex) < minWindowLength){
                                minWindowLength = index - startIndex;
                                finalStart = startIndex;
                                finalEnd = index;
                                //System.out.println("Smaller window found from " + finalStart + " to " + finalEnd);
                                
                                // Move startIndex to next position for next search
                                
                               
                               
                                
                                
                                
                            
                            }

                            //System.out.println("Removing char " + startChar + " from window map and sliding start index");
                            windowMap.put(startChar, windowMap.get(startChar) - 1);
                            remainingChars++;
                            startIndex++;

                            break; // exit loop
                            
                            //return windowMap;
                        }
                    }

                    startIndex++;

                    
                }

                //return windowMap;
            }

        }

        if(minWindowLength == Integer.MAX_VALUE){
            return "";
        }

        //System.out.println("Remaining chars: " + remainingChars);
        return s.substring(finalStart, finalEnd + 1);

    }

    
}