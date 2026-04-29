class Solution:
    """
    Brute force O(m^2 n^2):
    Iterate matrix O(mn)
    When encountering a 0 update row and column to 0 
    Worst case this happens to every row column

    """

    """
        Time: O(mn)
        Space: O(mn)

        Scan matrix
            If zero add rowNo to rowZeroes, colNo to colZeroes
            rowZeroes: set
            colZeroes: set

        Scan matrix
            if colNo in colZeroes or rowNo in rowZeroes:
                0
            else:
                keep same
    """

    """
        Approach 3

        Time: 5O(mn) roughly O(mn)
        Space: O(1)

        Scan each row 2 * O(n):
            If any zero encountered:
                Update row to zero
        
        Scan each col 2 * O(m):
            If any zero encountered:
                Update col to zero

        scan matrix o(mn):
            Set zero to 0
    """
    def setZeroes(self, matrix: List[List[int]]) -> None:
        """
            1 2 3
            4 0 5
            6 7 8

            1 0 3
            0 0 0
            6 0 8
        """
        # Scan rows
        for rowNo in range(len(matrix)):
            # Loop row
            contains_zero = False
            
            for colNo in range(len(matrix[0])):
                #print(f"Row {matrix[rowNo][colNo]}")
                if matrix[rowNo][colNo] == 0:
                    #print(f"Contains zero at ({rowNo}, {colNo})")
                    contains_zero = True
                    break
            
            # Set to zero if contains zero
            if contains_zero:
                #print(f"Updating row {rowNo} to be 0")
                for colNo in range(len(matrix[0])):
                    if matrix[rowNo][colNo] != 0:
                        matrix[rowNo][colNo] = "zero"

        # Scan cols
        for colNo in range(len(matrix[0])):
            # Loop row
            contains_zero = False
            
            for rowNo in range(len(matrix)):
                if matrix[rowNo][colNo] == 0:
                    contains_zero = True
                    break
            
            # Set to zero if contains zero
            if contains_zero:
                #print(f"Updating col {colNo} to be 0")
                for rowNo in range(len(matrix)):
                    if matrix[rowNo][colNo] != "zero":
                        matrix[rowNo][colNo] = "zero"

        # Replace zero
        for rowNo in range(len(matrix)):
            for colNo in range(len(matrix[0])):
                if matrix[rowNo][colNo] == "zero":
                    matrix[rowNo][colNo] = 0
            
        
        