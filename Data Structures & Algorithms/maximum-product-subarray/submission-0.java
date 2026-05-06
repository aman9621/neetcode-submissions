class Solution {
    public int maxProduct(int[] nums) {
        int bestEnding = nums[0];
        int worstEnding = nums[0];
        int ans = nums[0];

        for(int i = 1; i<nums.length; i++){
            int v1 = bestEnding * nums[i];
            int v2 = worstEnding * nums[i];
            int v3 = nums[i];

            bestEnding = Math.max(v1, Math.max(v2,v3));
            worstEnding = Math.min(v1, Math.min(v2,v3));

            ans = Math.max(bestEnding, ans);
        }
        return ans;
    }
}
