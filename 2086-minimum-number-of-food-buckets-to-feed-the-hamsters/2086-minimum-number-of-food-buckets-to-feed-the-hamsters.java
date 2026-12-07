class Solution {
    public int minimumBuckets(String hamsters) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<hamsters.length();i++){
            if(hamsters.charAt(i)=='H'){
                if( !set.contains(i-1)){
                    if(i< hamsters.length()-1 && hamsters.charAt(i+1) == '.') set.add(i+1);
                    else if(i>0 && hamsters.charAt(i- 1)=='.') set.add(i-1);
                    else return -1;
                }
            }
        }
        return set.size();
    }
}