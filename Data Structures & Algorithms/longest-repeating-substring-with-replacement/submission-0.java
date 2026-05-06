class Solution {
    public int characterReplacement(String s, int k) {
        int longestSubstring = 0;
        int left = 0, right = 0;
        int maxCharCount = 0;
        int [] charFrequency = new int[26];

        while(right < s.length()){
            char currentChar = s.charAt(right);
            charFrequency[currentChar - 'A'] = charFrequency[currentChar - 'A'] + 1;
            maxCharCount = Math.max(maxCharCount, charFrequency[currentChar - 'A']);

            while((right - left + 1) - maxCharCount > k ){
                char removeChar = s.charAt(left);
                charFrequency[removeChar - 'A'] = charFrequency[removeChar - 'A'] - 1;
                left++;

                for(int idx = 0; idx< 26; idx++){
                    maxCharCount = Math.max(maxCharCount, charFrequency[idx]);
                }
            }
            
            longestSubstring = Math.max(longestSubstring, right - left + 1 );
            right++;
        }

        return longestSubstring;
    }
}
