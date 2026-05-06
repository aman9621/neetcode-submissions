class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();

        int left = 0;
        int right = numbers.length;

        while(left < right){
            int sum = target - numbers[left];

            if(map.containsKey(sum)){
                return new int [] {map.get(sum) + 1 , left + 1 };
            }
            map.put(numbers[left], left);
            left++;
        }

        return new int [] {};
    }
}
