class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int prefix[] = new int[n];
        int suffix[] = new int[n];

        prefix[0] = 0;
        for(int i = 1; i<n; i++){
            prefix[i] = prefix[i-1] + nums[i-1];
        }

        suffix[n-1] = 0;
        for(int i = n-2; i>=0; i--){
            suffix[i] = suffix[i+1] + nums[i+1];
        }

        int totalSum = 0;

        for(int i = 0; i<n; i++){
            totalSum += nums[i];
        }

        int left = 0;

        for(int i =0; i<n; i++){
          
            int right = totalSum - nums[i] -left;

            if(left == right){
                return i;
            }
            left = left + nums[i];
        }

        return -1;
    }
}