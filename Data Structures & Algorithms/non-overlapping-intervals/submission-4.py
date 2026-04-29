class Solution:
    """
    Algo:
        Sort the intervals

        Build an interval list without any overlaps

        If we encounter an overlap choose the interval which is narrowest

        Continue until we reach the end
    """
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        intervals.sort()
        result = [intervals[0]]

        for i in range(1, len(intervals)):
            if result[-1][1] <= intervals[i][0]:
                result.append(intervals[i])
            else:
                # keep the one with EARLIER end
                if intervals[i][1] < result[-1][1]:
                    result[-1] = intervals[i]

        return len(intervals) - len(result)
            