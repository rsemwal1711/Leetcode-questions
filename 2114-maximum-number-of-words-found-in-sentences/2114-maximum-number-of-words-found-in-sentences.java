class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxi = 0;
        for(String str : sentences){
            str = str.trim();
            String[] arr = str.split("\\s++");
            maxi = Math.max(maxi, arr.length);
        }
        return maxi;
    }
}