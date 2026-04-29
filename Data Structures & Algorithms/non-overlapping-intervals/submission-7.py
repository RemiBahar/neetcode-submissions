class Solution:
    """
    Algo:
        Sort the intervals

        Build an interval list without any overlaps

        If we encounter an overlap choose the interval which is narrowest

        Continue until we reach the end
    """
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        # Sort intervals
        intervals = sorted(intervals)

        # Loop intervals
        result = [intervals[0]]

        for index in range(1, len(intervals)):
            # No overlap (add interval)
            if result[-1][1] <= intervals[index][0]:
                result.append(intervals[index])
            
            # In case of overlap
           
            # Swap if new interval ends sooner
            if intervals[index][1] < result[-1][1]:
                result.pop()
                result.append(intervals[index])
            # Nothing to do if new interval not narrower
            else:
                pass

        # Return length
        print(result)
        return len(intervals) - len(result)
        