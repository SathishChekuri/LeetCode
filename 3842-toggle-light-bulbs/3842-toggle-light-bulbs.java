class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set=new HashSet<>();
        for(int i:bulbs){
            if(set.contains(i)) set.remove(i);
            else set.add(i);
        }
        List<Integer> ar=new ArrayList<>();
        for(int i:set){
            ar.add(i);
        }
        Collections.sort(ar);
        return ar;
    }
}