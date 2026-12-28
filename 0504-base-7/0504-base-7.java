class Solution {
    public String convertToBase7(int num) {
        if(num == 0) return "0";
        StringBuilder base7 = new StringBuilder();
        boolean neg = num < 0;
        num = Math.abs(num);
        while(num > 0){
            int remainder = num%7;
            base7.append(remainder);
            num = num / 7;
        }
        if(neg) base7.append("-");
        return base7.reverse().toString();
    }
}