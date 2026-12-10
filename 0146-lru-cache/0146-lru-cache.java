class LRUCache {
     HashMap<Integer,Node> map=new HashMap<>();
     int capacity;
     Node head;
     Node tail;
    
    public LRUCache(int capacity) {
        this.capacity=capacity;
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node curr=map.get(key);
            remove(curr);
            insert(curr);
            return map.get(key).val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node curr=map.get(key);
            remove(curr);
            curr.val=value;
            insert(curr);
        }
        else{
        if(map.size()==capacity){
            Node last=tail.prev;
            map.remove(last.k);
            remove(last);
            //remove(last);
        }
        Node curr=new Node(key,value);
        map.put(key,curr);
        insert(curr);
        }
        
    }
    void remove(Node curr){
        curr.prev.next=curr.next;
        curr.next.prev=curr.prev;
    }
    void insert(Node curr){
        curr.next=head.next;
        curr.next.prev=curr;
        curr.prev=head;
        head.next=curr;
        
    }
}
class Node{
    int k,val;
    Node prev,next;
    Node(int k,int val){
        this.k=k;
        this.val=val;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */