import heapq
"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def minMeetingRooms(self, intervals: List[Interval]) -> int:
        # If no intervals no meeting rooms needed
        if len(intervals) == 0:
            return 0

        # Sort by start time asc
        sorted_intervals = sorted(intervals, key=lambda x: x.start)
        
        # Initialize heap
        heap = [sorted_intervals[0].end]
        heapq.heapify(heap)

        max_concurrent = 1
        # Loop intervals
        for index in range(1, len(intervals)):
            interval = sorted_intervals[index]

            # Overlap
            if len(heap) > 0 and heap[0] > interval.start:
                heapq.heappush(heap, interval.end)
            else:
                heapq.heappop(heap)
                heapq.heappush(heap, interval.end)
            
            max_concurrent = max(len(heap), max_concurrent)

        return max_concurrent



        