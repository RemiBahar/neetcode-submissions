class Solution:
    def insert(self, intervals: List[List[int]], newInterval: List[int]) -> List[List[int]]:
        result = []

        for index in range(len(intervals)):
            # Before current interval
            if newInterval[1] < intervals[index][0]:
                result.append(newInterval)
                return result + intervals[index:]
            # New interval goes after
            elif newInterval[0] > intervals[index][1]:
                result.append(intervals[index])
            # Overlapping
            else:
                newInterval = [min(newInterval[0], intervals[index][0]), max(newInterval[1], intervals[index][1])]

        result.append(newInterval)
        return result

        
