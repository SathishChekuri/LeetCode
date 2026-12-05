class MyStack {
    Queue <Integer> q;
    Queue<Integer> st;
    public MyStack() {
        q=new LinkedList<>();
        st=new LinkedList<>();
    }
    
    public void push(int x) {
            while(!st.isEmpty()){
                q.add(st.poll());
            }
            st.add(x);
            while(!q.isEmpty()){
                st.add(q.poll());
            }
    }
    
    public int pop() {
        return st.poll();
    }
    
    public int top() {
        return st.peek();
    }
    
    public boolean empty() {
        return st.isEmpty() && q.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */