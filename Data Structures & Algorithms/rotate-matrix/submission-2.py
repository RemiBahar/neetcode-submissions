class Solution:
    def rotate(self, matrix: List[List[int]]) -> None:
        left_bound = 0
        right_bound = len(matrix) - 1

        while left_bound < right_bound:
            top_bound = left_bound
            bottom_bound = right_bound
        
            for offset in range(right_bound - left_bound):
                # Save A
                temp = matrix[top_bound][left_bound + offset]

                # A = D
                matrix[top_bound][left_bound + offset] = matrix[bottom_bound - offset][left_bound]

                # D = C
                matrix[bottom_bound - offset][left_bound] = matrix[bottom_bound][right_bound - offset]

                # C = B
                matrix[bottom_bound][right_bound - offset] = matrix[top_bound + offset][right_bound]

                # B = A
                matrix[top_bound + offset][right_bound] = temp


            left_bound += 1
            right_bound -= 1
