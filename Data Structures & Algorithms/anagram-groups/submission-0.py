class Solution:
    def create_map_arr(self, word: str) -> {}:
        word_map = [0] * 26 # initialize alphabet count

        for char in word:
            index = ord(char) - ord('a')
            word_map[index] += 1
        
        return tuple(word_map)
    
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        # Create anagrams of each str in list 
        anagram_map = {}
        for word in strs:
            word_map = self.create_map_arr(word)

            # Append map to grouped anagram map
            if word_map in anagram_map:
                current_words = anagram_map[word_map]
                current_words.append(word)
                anagram_map[word_map] = current_words
            # Initialize entry in grouped anagram map
            else:
                anagram_map[word_map] = [word]


        # Return values from map as list
        result = []

        for key in anagram_map:
            result.append(anagram_map[key])

        return result
