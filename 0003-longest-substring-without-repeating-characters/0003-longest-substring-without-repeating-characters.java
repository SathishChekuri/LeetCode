class Solution {
    public int lengthOfLongestSubstring(String s) {
      HashMap<Character,Integer> hs = new HashMap<>();
      int l=0,r=0,mxl=0;
      while(r<s.length()){
        char c=s.charAt(r);
        if(hs.containsKey(c)){
            int ind=hs.get(c)+1;
            while(l<ind){
                hs.remove(s.charAt(l));
                l++;
            }
            l=ind;
        }
        hs.put(c,r);
        mxl=Math.max(r-l+1,mxl);
        r++;
      }
      return mxl;
    }
}