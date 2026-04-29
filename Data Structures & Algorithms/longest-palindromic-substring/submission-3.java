class Solution {
    String longest;

    public String longestPalindrome(String s) {
        if (s == null || s.length() < 2) return s;

        longest = s.substring(0, 1);
        // Start from all centres
        for(int centre = 0; centre < s.length(); centre++){
            System.out.println(String.format("Expand %s:%s longest %s", centre - 1, centre + 1, longest));
            longest = expand(s, centre - 1, centre + 1, longest);
            System.out.println(String.format("Expand %s:%s longest %s", centre, centre + 1, longest));
            longest = expand(s, centre, centre + 1, longest);
        }

        return longest;
    }

    public String expand(String s, int left, int right, String longest){
        while(left >=0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            // Move outward
            left--;
            right++;
        }

        // Correct last iteration
        left++;
        right--;

        // Update longest
        if (right - left + 1 > longest.length()) {
            return s.substring(left, right + 1);
        }

        return longest;
    }
}
