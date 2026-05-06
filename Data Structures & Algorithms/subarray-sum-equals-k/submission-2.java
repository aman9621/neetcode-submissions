class Solution {
    public int subarraySum(int[] nums, int k) {

        int sum = 0;
        int count = 0;
        HashMap<Integer, Integer> freq = new HashMap<>();
        freq.put(0,1);

        for(int num: nums){
            sum = sum + num;
            int ques = sum - k;
            count = count + freq.getOrDefault(ques, 0);

            freq.put(sum, freq.getOrDefault(sum, 0) + 1);
        }
        return count;
        
    }
}