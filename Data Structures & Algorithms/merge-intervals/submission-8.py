class Solution:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        # sort input O(nlogn)
        intervals = sorted(intervals)

        # sort based on first element
        left = 0
        right = 1
        while left < len(intervals) - 1:
            newInterval = intervals[left]

            while right < len(intervals) and newInterval[1] >= intervals[right][0]:
                # Otherwise merge
                num1 = min(newInterval[0], intervals[right][0])
                num2 = max(newInterval[1], intervals[right][1])
                newInterval = [num1, num2]
                
                print(f"Merging {newInterval} and {intervals[right]}")

                right = right + 1

            intervals = intervals[:left] + [newInterval] + intervals[right:]

            left = left + 1
            right = left + 1
        
        return intervals