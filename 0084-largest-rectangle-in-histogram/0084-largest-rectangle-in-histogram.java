class Solution {
    public int largestRectangleArea(int[] heights) {
        int res=0;
        Stack<Integer> st=new Stack<>();
        for(int i = 0; i< heights.length;i++){
            while(!st.isEmpty() && heights[st.peek()] > heights[i]){
                int t=st.pop();
                res=Math.max(res,(i-(st.isEmpty()?-1:st.peek())-1)*heights[t]);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int t=st.pop();
            res=Math.max(res,(heights.length-(st.isEmpty()?-1:st.peek())-1)*heights[t]);
        }
        return res;
    }
}