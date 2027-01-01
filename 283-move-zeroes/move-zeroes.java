class Solution {
    public void moveZeroes(int[] nums) {
     int i = 0;
     int j = 1;
     int n = nums.length;
     while(i <= n && j < n){
        if(nums[i] == 0 && nums[j] != 0){
            nums[i] = nums[j];
            nums[j] = 0;
            j++;
            i++;
        }
        else if(nums[i] == 0 && nums[j] == 0){
            j++;
        }else{
            i++;
            j++;
        }
     } 
    }
}