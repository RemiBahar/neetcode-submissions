class Solution {
    
    /**
        Brute-force:
        Start with left fixed starting at index 0..n-1

        If right == left:
            -Increment left, right while equal
            -Track palindrome length

        Reset and continue incrementing right

        Time complexity: O(N^3)

        Target: O(N^2)
    */
    String longestPalindrome;

    public String longestPalindrome(String s) {

        // racecar
        // noon
        // ababd
        // abbc

       

        // Initialize
        longestPalindrome = String.valueOf(s.charAt(0));
        
        // Loop left start
        for(int left = 0; left < s.length() - 1; left++){
            for(int right = s.length() - 1; right > left; right--){
                // Found start of palindrome
                int currentLength = 0;
                int currentLeft = left;
                int currentRight = right;
                String currentPalindrome = "";

                Boolean foundPalindrome = false;

                while(currentLeft <= currentRight){
                    // Exit if not palindrome
                    if(s.charAt(currentLeft) != s.charAt(currentRight)){
                        foundPalindrome = false;
                        break;
                    }

                    foundPalindrome = true;

                    // Move pointers inward
                    currentLeft++;
                    currentRight--;
                }

                if(foundPalindrome){
                    currentPalindrome = s.substring(left, right + 1);

                    if(currentPalindrome.length() > longestPalindrome.length()){
                        longestPalindrome = currentPalindrome;
                    }
                }
            }
        }

        return longestPalindrome;
    }
}
