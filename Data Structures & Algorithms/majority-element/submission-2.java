class Solution {
    public int majorityElement(int[] nums) {
        //let's code start 
        // step 1 store all element in hashmap
        // step 2 loop in hashmap and identify which is larger than > n/2 times
        // step 3 return this if not found return -1

        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;

        for(int i = 0; i<n; i++){
            int majer = nums[i];
            map.put(majer, map.getOrDefault(majer, 0 ) + 1);
        }

        //Integer set = keySet();

        for(Integer maxVal : map.keySet()){
            if(map.get(maxVal) > n/2){
                return maxVal;
            }
        }

        return -1;
    }
}