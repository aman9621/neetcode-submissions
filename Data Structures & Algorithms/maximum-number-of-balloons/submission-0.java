class Solution {
    public int maxNumberOfBalloons(String text) {

        HashMap<Character,Integer> have = new HashMap<>();
        HashMap<Character,Integer> need = new HashMap<>();
        int n = text.length();

        int res = Integer.MAX_VALUE;  // for storing min balloon need how many time

        // put all text in to have hashMap
        for(int i = 0; i<n; i++){
            char ch = text.charAt(i);
            have.put(ch, have.getOrDefault(ch, 0) + 1 );
        }
        
        // put all balloon character in need map and next iterate and count
        need.put('b', 1 );
        need.put('a', 1 );
        need.put('l', 2 );
        need.put('o', 2 );
        need.put('n', 1 );

        for(char ch : need.keySet()){
            int haveCount = have.getOrDefault(ch, 0 );
            int needCount = need.get(ch);
            // divide have/need the return it's minimum value becz this is your answer
            res = Math.min(res, haveCount/needCount);
        }

        return res;    
    }
}