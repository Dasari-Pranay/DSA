class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        long windowSum = 0;
        long maximumSum = 0;
        for(int i = 0 ; i <k; i++){
            windowSum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        if (map.size() == k) {
            maximumSum = windowSum;
        }
        for(int j = k; j < nums.length; j++){
            windowSum += nums[j];
            map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
            int outgoing = nums[j - k];
            windowSum -= outgoing;
            map.put(outgoing, map.get(outgoing) - 1);
            if (map.get(outgoing) == 0) {
                map.remove(outgoing);
            }
            if (map.size() == k) {
                maximumSum = Math.max(maximumSum, windowSum);
            }
        }
        return maximumSum;
    }
}