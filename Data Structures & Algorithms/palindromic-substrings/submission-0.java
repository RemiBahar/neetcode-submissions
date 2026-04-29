class Solution {
    /**
        Start from centre of palindrome being each index in string

        Expand outward and increment count for each palindrome
    */
    public int countSubstrings(String s) {
        int total = 0;

        // Start from each centre
        for(int centre = 0; centre < s.length(); centre++){
            total += expand(s, centre - 1, centre + 1); // Odd length
            total += expand(s, centre, centre + 1); // Even length
            total += 1; // From char itself being a palindrome
        }

        return total;
    }

    public int expand(String s, int left, int right){
        int total = 0;

        // Continue while in bounds and equal
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            // Move pointers outward
            left--;
            right++;

            // Increment total
            total++;
        }

        return total;
    }
}
