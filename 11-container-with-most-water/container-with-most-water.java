class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length-1;
        int maximumArea = 0;
        while(i <= j){
            int area = Math.min(height[i],height[j]) * (j-i);
            maximumArea = Math.max(maximumArea, area);
            if(height[i] <= height[j]){
                i++;
            } else {
                j--;
            }
        }
        return maximumArea;
    }
}