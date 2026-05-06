class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        
        HashMap<Character,Integer> need = new HashMap<>();

        for(int i = 0; i<magazine.length(); i++){
            char ch = magazine.charAt(i);
            need.put(ch, need.getOrDefault(ch, 0) + 1 );
        }

        for(int i = 0; i<ransomNote.length(); i++){
            char ch = ransomNote.charAt(i);
            if(!need.containsKey(ch) || need.get(ch) == 0){
                return false;
            }
            need.put(ch, need.get(ch) - 1);
        }

        return true;
    }
}