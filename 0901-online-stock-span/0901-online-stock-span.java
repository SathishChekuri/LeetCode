class StockSpanner {
    Stack<int []> st;
    int c=0;
    public StockSpanner() {
        st=new Stack<>();
    }
    
    public int next(int price) {
       while(!st.isEmpty() && st.peek()[0]<=price){
        st.pop();
       }
       int val=c-(st.isEmpty()?-1:st.peek()[1]);
       st.push(new int[]{price,c});
       c++;
       return val;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */