class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st=new Stack<>();
        for(char c:num.toCharArray()){
            int d=c-'0';
            while(!st.isEmpty() && k>0 && st.peek()>d){
                st.pop();
                k--;
            }
            st.push(d);
        }
        while(k-->0) st.pop();
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()) sb.append(st.pop());
        while(sb.length()>0 && sb.charAt(sb.length()-1)=='0') sb.deleteCharAt(sb.length()-1);
        return (sb.length()==0)?"0":sb.reverse().toString();
    }
}