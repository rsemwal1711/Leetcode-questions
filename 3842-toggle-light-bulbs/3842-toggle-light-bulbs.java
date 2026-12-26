class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        for(int bulb : bulbs){
            if(list.contains(bulb)){
                list.remove(Integer.valueOf(bulb));
            }
            else{
            list.add(bulb);
            }
        }
        Collections.sort(list);
        return list;
    }
}