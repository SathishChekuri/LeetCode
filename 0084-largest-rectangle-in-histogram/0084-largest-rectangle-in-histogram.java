class Solution {
    public int largestRectangleArea(int[] heights) {
        int res=0;
        Stack<Integer> st=new Stack<>();
        for(int i = 0; i< heights.length;i++){
            while(!st.isEmpty() && heights[st.peek()] > heights[i]){
                int t=st.pop();
                int left=t-1-(st.isEmpty()? -1:st.peek());
                int right = (i-t)*heights[t];
                res=Math.max(res,left*heights[t]+right);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int t=st.pop();
            int left=t-1-(st.isEmpty()? -1:st.peek());
            int right = (heights.length-t)*heights[t];
            res=Math.max(res,left*heights[t]+right);
        }
        return res;
    }
}