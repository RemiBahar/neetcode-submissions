class Solution {

    public String encode(List<String> strs) {
        StringBuilder encodedStr = new StringBuilder();

        for(String word : strs){
            encodedStr
                .append('#')
                .append(word.length())
                .append('#')
                .append(word);
        }

        return encodedStr.toString();

    }

    public List<String> decode(String str) {
        List<String> decodedList = new LinkedList();
        Integer index = 0;


        while(index < str.length()){

            if(str.charAt(index) == '#'){
                // Get word length which can be any digits                
                Integer lengthIndex = index + 1;
                StringBuilder lengthStrBuilder = new StringBuilder();

                while(str.charAt(lengthIndex) != '#'){
                    lengthStrBuilder.append(str.charAt(lengthIndex));
                    lengthIndex += 1;
                }

                String lengthStr = lengthStrBuilder.toString();
                System.out.println(lengthStr);
                Integer wordLength = Integer.parseInt(lengthStr);

                // Get word letters
                Integer startIndex = index + lengthStr.length() + 2; // 2 for the # either side
                Integer endIndex = startIndex + wordLength;

                String word = str.substring(startIndex, endIndex);
                decodedList.add(word);

                index = endIndex;
            }
        }

        return decodedList;
    }
}
