class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int c=0,l=0;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1) c--;
            else c++;
            if(!map.containsKey(c)) map.put(c,i);
            else l=Math.max(l,i-map.get(c));
        }
        return l;
    }
}