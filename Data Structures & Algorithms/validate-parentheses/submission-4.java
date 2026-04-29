class Solution {
    public boolean isValid(String s) {
         // Exit if length odd as then cannot be valid
        if(s.length() % 2 != 0){
            return false;
        }
        
        Stack<Character> openingBrackets = new Stack<>();
        List<Character> openingParantheses = Arrays.asList('(', '{', '[');

        for(int index = 0; index < s.length(); index++){
            char currentChar = s.charAt(index);

            if(openingParantheses.contains(currentChar)){
                openingBrackets.push(currentChar);
            } else {
                if(openingBrackets.isEmpty()){
                    return false;
                }

                char openingChar = openingBrackets.pop();

                if(openingChar == '(' && currentChar == ')'){
                    continue;
                } else if(openingChar == '{' && currentChar == '}'){
                    continue;
                } else if(openingChar == '[' && currentChar == ']'){
                    continue;
                } else {
                    return false;
                }
            }
            
        }

        if(!openingBrackets.isEmpty()){
            return false;
        }
        
        return true;
    }
}
