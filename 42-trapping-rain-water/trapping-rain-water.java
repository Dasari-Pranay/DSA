class Solution {
    public int trap(int[] nums) {
        
        int result = 0;
        int left = 0;
        int right = nums.length-1;
        int leftMax = nums[left];
        int rightMax = nums[right];
        while(left < right){
            leftMax = Math.max(leftMax,nums[left]);
            rightMax = Math.max(rightMax,nums[right]);
            if(leftMax < rightMax){
                result += leftMax - nums[left];
                left++;
            }else{
                result += rightMax - nums[right];
                right--;
            }
        }
        return result;
    }
}