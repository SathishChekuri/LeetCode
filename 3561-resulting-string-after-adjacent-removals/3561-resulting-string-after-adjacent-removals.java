class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder(s);
        int curr=1;
        while(curr<sb.length()){
            if(curr>0){
                char a=sb.charAt(curr);
                char b=sb.charAt(curr-1);
                if (Math.abs(a - b) == 1 || ((a=='a' && b=='z') || (a=='z' && b == 'a'))){
                sb.deleteCharAt(curr);
                sb.deleteCharAt(curr-1);
                curr-=2;
                continue;
                }
            }
            curr++;
        }
        return sb.toString();
    }
}