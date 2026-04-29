from collections import Counter
import heapq
from typing import List

class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        # Step 1: Count frequencies
        count = Counter(nums)
        
        # Step 2: Create a list of (frequency, number) tuples
        freq_num_pairs = []
        for num, freq in count.items():
            freq_num_pairs.append((freq, num))
        
        # Step 3: Get the k largest elements by frequency
        top_k_pairs = heapq.nlargest(k, freq_num_pairs)
        
        # Step 4: Extract only the numbers
        result = []
        for pair in top_k_pairs:
            freq, num = pair
            result.append(num)
        
        return result
