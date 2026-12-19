class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String prf="";
        for(String i:words){
            prf+=i;
            if(s.equals(prf)) return true;
            if(s.length()<prf.length() || !s.substring(0,prf.length()).equals(prf)) return false;
        }
        return false;
    }
}