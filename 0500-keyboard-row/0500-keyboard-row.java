class Solution {
    public String[] findWords(String[] words) {
        int[] freq = new int[26];
        for(char c : "qwertyuiop".toCharArray()){
            freq[c - 'a'] = 1;
        }
        for(char c : "asdfghjkl".toCharArray()){
            freq[c - 'a'] = 2;
        }
        for(char c : "zxcvbnm".toCharArray()){
            freq[c - 'a'] = 3;
        }

        List<String> list = new ArrayList<>();
        for(String word : words){
            String w = word.toLowerCase();
            int f = freq[w.charAt(0) - 'a'];
            boolean found = true;
            for(char c : w.toCharArray()){
                if(freq[c - 'a'] != f){
                    found = false;
                    break;
                }
            }
            if(found){
                list.add(word);
            }
        }
        return list.toArray(new String[0]);
    }
}