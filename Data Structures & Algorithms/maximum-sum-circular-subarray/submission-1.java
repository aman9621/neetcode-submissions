class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int bestEnding = nums[0]; // for positive best sum
        int bestSum = nums[0];

        int minEnding = nums[0];   // for negative best min sum
        int minSum = nums[0];

        int totalSum = nums[0];     // total Array sum

        for(int i = 1; i< nums.length; i++){
            int v1 = bestEnding + nums[i];
            int v2 = nums[i];
            int v3 = minEnding + nums[i];

            bestEnding = Math.max(v1,v2);
            bestSum = Math.max(bestSum, bestEnding); // for best pos sum

            minEnding = Math.min(v3,v2);
            minSum = Math.min(minSum, minEnding);

            totalSum = totalSum + nums[i];

        }

        if(bestSum < 0){   // for all are negative element so it give max of negative element
            return bestSum;
        }

        int circularSum = totalSum - minSum;


        return Math.max(bestSum , circularSum);
    }
}