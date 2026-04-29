"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def canAttendMeetings(self, intervals: List[Interval]) -> bool:
        # Sort intervals in o(nlogn)
        intervals_sorted = sorted(intervals, key=lambda x: x.start)

        # Check for overlaps
        for index in range(len(intervals_sorted) - 1):
            interval = intervals_sorted[index]
            next_interval = intervals_sorted[index + 1]

            # Check for overlap
            if interval.end > next_interval.start:
                return False
        
        # No overlaps so can attend all
        return True