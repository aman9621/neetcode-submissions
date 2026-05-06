class Solution {
    static class Pair{
        char ch;
        int  count;

        public Pair(char ch, int count){
            this.ch = ch;
            this.count = count;
        }
    }
    public String removeDuplicates(String s, int k) {
        // approach to solvep  this question
        // step 1 if same charachter found in stack let's count increase
        // step 2 else insert  character and count by 1
        // step 3 if count  == k let's pop character in stack

        // step4 final ans make a string run the loop and store the res and return

        Stack<Pair> st = new Stack<>();

        for(char ch : s.toCharArray()){
            if(!st.isEmpty() && st.peek().ch == ch){
                st.peek().count++;
            } 
            // insert in stack the current ch and it's frequency
            else {
                st.push(new Pair(ch, 1));
            }

            // if in stack count == k times so remove the full ch
            if(st.peek().count == k){
                st.pop();
            }
        }

        StringBuilder res = new StringBuilder();

        for(Pair p : st){
            for(int i = 0; i<p.count; i++){
                res.append(p.ch);
            }
        }

        return res.toString();
    }
}