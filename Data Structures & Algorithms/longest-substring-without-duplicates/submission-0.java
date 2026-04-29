class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0){
            return 0;
        }

        // Set-up sliding window
        int startIndex = 0;

        // Track max length
        int maxLength = 1;
        int length = 1;

        // Set-up seen chars
        Map<Character, Integer> substringMap = new HashMap<>();
        substringMap.put(s.charAt(0), 0);

        // Loop end index through string
        for(int endIndex = 1; endIndex < s.length(); endIndex++){
            char currentChar = s.charAt(endIndex);

            // Stop building substring if char seen already for sliding window
            if(substringMap.containsKey(currentChar) && substringMap.get(currentChar) >= startIndex && substringMap.get(currentChar) <= endIndex){
                maxLength = Math.max(length, maxLength);

                // update sliding window
                startIndex = substringMap.get(currentChar) + 1;
                length = endIndex - startIndex + 1;

                substringMap.put(currentChar, endIndex);
            } else {
                substringMap.put(currentChar, endIndex);
                length++;
            }

        

        }

        maxLength = Math.max(length, maxLength);

        return maxLength;
    }
}
