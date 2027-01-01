class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int zerocount = 0; 
        int onecount = 0; 
        int twocount = 0;
        for(int i = 0; i< n ; i++){
            if(nums[i] == 0) {
            zerocount++;
            }
            else if(nums[i] == 1){
                onecount++;
            } else {
                twocount++;
            }
        }
        int i = 0;
        while(zerocount>0){
            nums[i] = 0;
            i++;
            zerocount--;
        }
        while(onecount>0){
            nums[i] = 1;
            i++;
            onecount--;
        }
        while(twocount>0){
            nums[i] = 2;
            i++;
            twocount--;
        }
    }
}