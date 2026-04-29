class Solution {
    public int maxArea(int[] heights) {
        int leftIndex = 0;
        int rightIndex = heights.length - 1;
        int maxArea = 0;

        while(leftIndex < rightIndex){
            int area = Math.min(heights[leftIndex], heights[rightIndex]) * (rightIndex - leftIndex);

            if(area > maxArea){
                maxArea = area;
            }

            if(heights[leftIndex] < heights[rightIndex]){
                leftIndex++;
            } else {
                rightIndex--;
            }
            
        }

        return maxArea;
    }
}
