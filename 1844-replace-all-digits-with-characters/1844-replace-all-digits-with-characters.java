class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(i % 2 == 0){
                sb.append(c);
            }
            else{
                char ch = (char) (s.charAt(i-1) + (c - '0'));
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}