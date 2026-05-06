class Solution {
    public int lengthOfLongestSubstringKDistinct(String s, int k) {
        int low = 0;          // low is i when duplicate find then increase
        int high = 0;         // every time iterate in whole string
        int ans = -1;    // it stores who is most unique k character with long substring

        HashMap<Character, Integer> freq = new HashMap<>();  // it stores the size and how many time is repeated character

        for(high = 0; high<s.length(); high++){
            char curr = s.charAt(high);
            freq.put(curr, freq.getOrDefault(curr, 0 ) + 1 );

            if(freq.size() > k){
                char leftChar = s.charAt(low);
                freq.put(leftChar, freq.get(leftChar) - 1 );

                if(freq.get(leftChar) == 0){
                    freq.remove(leftChar);
                }
                low++;
            }

            if(freq.size() <= k){
                ans = Math.max(ans, high - low + 1 );
            }
        }

        return ans;
    
    }
}
