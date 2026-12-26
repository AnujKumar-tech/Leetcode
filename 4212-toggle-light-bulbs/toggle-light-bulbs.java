class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        TreeSet<Integer> hs = new TreeSet<>();
        for(Integer num : bulbs){
            if(!hs.remove(num)){
                hs.add(num);
            }
        }
        return new ArrayList<>(hs);
    }
}