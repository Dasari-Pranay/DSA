class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maximumCount = 0;
        int j =0;
        while(j < nums.length){
            if(nums[j] == 1){
                count++;
                maximumCount = Math.max(maximumCount, count);
            } else {
                count = 0;
            }
            j++;
        }
        return maximumCount;
    }
}