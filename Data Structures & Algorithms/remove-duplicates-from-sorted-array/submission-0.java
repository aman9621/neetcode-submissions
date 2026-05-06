class Solution {
    public int removeDuplicates(int[] nums) {
        int officer = 0;
        int cm = 1;

        while(cm < nums.length){
            if(nums[cm] != nums[officer]){
                officer++;
                nums[officer] = nums[cm];
            }
            cm++;
        }
        return officer + 1;
    }
}