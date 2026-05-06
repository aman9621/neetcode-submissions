class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for(int i = 0; i<nums.length; i++){
            if(candidate == 0){
                count = nums[i];
            }
            if(count == nums[i]){
                candidate++;
            } else {
                candidate--;
            }
        }
        return count;
    }
}