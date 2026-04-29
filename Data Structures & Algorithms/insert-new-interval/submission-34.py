class Solution:
    """
        Overlapping interval: interval1[1] >= interval2[1]

        Algo:
            Loop through intervals looking at interval[0] until interval[0] > interval_i[0]

            Check if overlapping left, overlapping right
        
        Scenarios:
            Overlapping left: merge
            Overlapping right: merge
    """
    def insert(self, intervals: List[List[int]], newInterval: List[int]) -> List[List[int]]:
        if not intervals:
            return [newInterval]
        # Find where to insert O(n)
        insertIndex = None

        # Check for insert beginning
        if newInterval[0] >= intervals[0][0]:

            for index in range(len(intervals)):
                interval = intervals[index]
            
                if interval[0] < newInterval[0] and (index == len(intervals) - 1 or intervals[index + 1][0] > newInterval[0]):
                    insertIndex = index
                    break

        print(f"Inserting at index {insertIndex}")


        # Insert within list
        if insertIndex is not None:
            # Check for left merge
            leftInterval = intervals[insertIndex]
            print(f"Left is {leftInterval}")

            # If we need to merge left
            if leftInterval[1] >= newInterval[0]:
                print(f"Merging interval {newInterval} with {leftInterval}")
                startIndex = leftInterval[0]
                finishIndex = max(leftInterval[1], newInterval[1])

                intervals[insertIndex] = [startIndex, finishIndex] # O(n)
                print(f"Left merge is {[startIndex, finishIndex]}")
            # No merge needed
            else:
                print(f"No need to merge, inserting {[insertIndex, newInterval]}")
                intervals.insert(insertIndex + 1, newInterval) # O(n)
            print(f"List now is {intervals}")

            # If we need to merge right
            while insertIndex < len(intervals) - 1 and intervals[insertIndex][1] >= intervals[insertIndex + 1][0]:
                print(f"Merging with right")
                startIndex = intervals[insertIndex][0]
                finishIndex = max(intervals[insertIndex][1], intervals[insertIndex + 1][1])

                intervals[insertIndex] = [startIndex, finishIndex] # O(n)
                intervals.pop(insertIndex + 1) # remove interval O(n)
                print(f"List after right merge: {intervals}")
            # Nothing to do here if no merge
            else:
                pass
        # Insert beginning of list
        elif newInterval[0] < intervals[0][0]:
            print(f"Inserting beginning")
            insertIndex = 0
            # If we need to merge right
        
            if newInterval[1] >= intervals[0][0]:
                print(f"Merging interval {newInterval} with {intervals[0]}")
                startIndex = min(intervals[0][0], newInterval[0])
                finishIndex = max(intervals[0][1], newInterval[1])

                intervals[insertIndex] = [startIndex, finishIndex] # O(n)
                print(f"Left merge is {[startIndex, finishIndex]}")
            else:
                print(f"No need to merge, inserting {[insertIndex, newInterval]}")
                intervals.insert(insertIndex, newInterval) # O(n)

            while insertIndex < len(intervals) - 1 and intervals[insertIndex][1] >= intervals[insertIndex + 1][0]:
                print(f"Merging with right")
                startIndex = intervals[insertIndex][0]
                finishIndex = max(intervals[insertIndex][1], intervals[insertIndex + 1][1])

                intervals[insertIndex] = [startIndex, finishIndex] # O(n)
                intervals.pop(insertIndex + 1) # remove interval O(n)
                print(f"List after right merge: {intervals}")
            # Nothing to do here if no merge
        # Insert end of list
        else:
            insertIndex = len(intervals) - 1
            leftInterval = intervals[insertIndex]

            # If we need to merge left
            if leftInterval[1] >= newInterval[0]:
                
                startIndex = min(leftInterval[0], newInterval[0])
                finishIndex = max(leftInterval[1], newInterval[1])
                print(f"merging {[startIndex, finishIndex]} at the end with left")

                intervals[insertIndex] = [startIndex, finishIndex] # O(n)
                
            # No merge needed
            else:
                print(f"Inserting at the end")
                intervals.insert(insertIndex, newInterval) # O(n)

            while len(intervals) > 1 and intervals[-2][1] >= intervals[-1][0]:
                leftInterval = intervals[-2]
                newInterval = intervals[-1]
                
                startIndex = min(leftInterval[0], newInterval[0])
                finishIndex = max(leftInterval[1], newInterval[1])
                print(f"merging {[startIndex, finishIndex]} at the end with left")

                
                intervals.pop() # remove interval O(n)
                intervals[-1] = [startIndex, finishIndex] # O(n)
        return intervals
        