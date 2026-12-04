class Solution {
    public int largestRectangleArea(int[] heights) {
        int max = 0;

        for(int i = 0; i<heights.length; i++){
            
            int left, right;

            for(left = i-1; left >= 0; left--)
                if(heights[left] < heights[i])
                    break;
            
            left++;

            for(right = i+1; right < heights.length; right++)
                if(heights[right] < heights[i])
                    break;
            
            right--;

            int a = (right - left + 1) * heights[i];

            if(max < a)
                max = a;
        }

        return max;
    }
}
