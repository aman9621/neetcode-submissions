class Solution {
    public int lengthOfLongestSubstringTwoDistinct(String s) {
        int left = 0;
        int ans = 0;
        HashMap<Character, Integer> freq = new HashMap<>();

        for(int right = 0; right < s.length(); right++){
            char curr = s.charAt(right);
            freq.put(curr, freq.getOrDefault(curr, 0 ) + 1 );

            if(freq.size() > 2){
                char leftChar = s.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if(freq.get(leftChar) == 0 ){
                    freq.remove(leftChar);
                }
                left++;
            }

            if(freq.size() <= 2){
                ans = Math.max(ans, right - left + 1 );
            }
        }
        return ans;
    }
}