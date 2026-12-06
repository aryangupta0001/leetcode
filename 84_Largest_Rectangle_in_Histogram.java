class Solution {
    public int largestRectangleArea(int[] heights) {

        int [] indices = new int [heights.length];
        int i = 0, top = -1, area = 0, max =  0, left, right, height;

        while(i <= heights.length){
            height = i == heights.length ? -1 : heights[i];
            
            if(top == -1 || height > heights[indices[top]])
                indices[++top] = i++;
            
            else{
                left = top == 0 ? -1 : indices[top - 1];
                right = i;

                area = (right - left - 1) * heights[indices[top--]];

                max = max < area ? area : max;
            }
        }
        return max;
    }
}
