class Solution {
    public int maxSubArray(int[] nums) {
        int i = 0;
        int bestEnding = nums[i];    // currentSum 
        int maxSum = nums[i];

        for( i = 1; i<nums.length; i++){
            int v1 = bestEnding + nums[i];
            int v2 = nums[i];

            bestEnding = Math.max(v1,v2);
            maxSum = Math.max(bestEnding, maxSum);
        }
        return maxSum;
    }
}
