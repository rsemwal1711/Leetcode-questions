class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(st.size() > 0){
                if(
                    ((char) ('a' + (c - 'a' + 1) % 26) == st.peek())
                    ||
                    ((char) ('a' + (st.peek() - 'a' + 1) % 26) == c)
                ){
                    st.pop();
                }
                else{
                    st.push(c);
                }
            }
            else{
                st.push(c);
            }
        }
        StringBuilder str = new StringBuilder();
        while(!st.isEmpty()){
            str.append(st.pop());
        }
        return str.reverse().toString();
    }
}