class Solution:
    def spiralOrder(self, matrix: List[List[int]]) -> List[int]:
        result = []

        left_bound = 0
        right_bound = len(matrix[0]) - 1
        bottom_bound = len(matrix) - 1
        top_bound = 0

        """
        7 
        9
        6
        """

        while left_bound <= right_bound and top_bound <= bottom_bound:
            print(f"Left bound {left_bound} Right bound {right_bound}")
            print(f"Bottom bound {bottom_bound} top bound {top_bound}")

            
            for offset in range(left_bound, right_bound + 1):
                print(f"A {matrix[top_bound][offset]}")
                result.append(matrix[top_bound][offset])

            for offset in range(top_bound + 1, bottom_bound + 1):
                print(f"B {matrix[offset][right_bound]}")
                result.append(matrix[offset][right_bound])
            
            if top_bound < bottom_bound and left_bound < right_bound:
                for offset in range(right_bound - 1, left_bound - 1, -1):
                    print(f"C {matrix[bottom_bound][offset]}")
                    result.append(matrix[bottom_bound][offset])
                
                for offset in range(bottom_bound - 1, top_bound, -1):
                    print(f"D {matrix[offset][left_bound]}")
                    result.append(matrix[offset][left_bound])
                
            left_bound += 1
            top_bound += 1
            right_bound -= 1
            bottom_bound -= 1

        return result