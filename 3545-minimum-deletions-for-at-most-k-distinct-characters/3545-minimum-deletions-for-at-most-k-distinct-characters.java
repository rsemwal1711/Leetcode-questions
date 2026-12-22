class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        if(map.size() <= k) return 0;
        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);
        int n = freq.size();
        int count = 0;
        for(int it : freq){
            count += it;
            n--;
            if(n <= k) break;
        }
        return count;
    }
}