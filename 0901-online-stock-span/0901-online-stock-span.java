class StockSpanner {
    Stack<Integer> st;
    ArrayList<Integer> ar=new ArrayList<>();
    int c=0;
    public StockSpanner() {
        st=new Stack<>();
    }
    
    public int next(int price) {
       c++;
       while(!st.isEmpty() && ar.get(st.peek()-1)<=price){
        st.pop();
       }
       int val=c-(st.isEmpty()?0:st.peek());
       ar.add(price);
       st.push(c);
       return val;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */