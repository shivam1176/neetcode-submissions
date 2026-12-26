class Solution {
    public boolean isValid(String s) {
        char[] carr = s.toCharArray();
        Stack<Character> st = new Stack<>();
        for(char c : carr){
            if(c=='(' || c=='['||c=='{'){
                st.push(c);
            }
            else if(c==')' && !st.isEmpty() && st.peek()=='('){
                st.pop();
            }
             else if(c==']' && !st.isEmpty() && st.peek()=='['){
                st.pop();
            }
             else if(c=='}' && !st.isEmpty() && st.peek()=='{'){
                st.pop();
            }
            else {
                return false;
            }
        }
        return st.isEmpty();
        
    }
}