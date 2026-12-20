class Node{
    int key;
    int val;
    Node prev;
    Node next;
    Node(int key,int val)
    {
        this.key=key;
        this.val=val;
        this.prev=null;
        this.next=null;
    }
   
}
class LRUCache {
   Map<Integer,Node> cache;
   int cap;
   Node left;
   Node right;
    public LRUCache(int capacity) {
        this.cap=capacity;
        this.cache=new HashMap<>();
        this.left=new Node(0,0);
        this.right=new Node(0,0);
        this.left.next=this.right;
        this.right.prev=this.left;
    }
    public void remove(Node node)
    {
        Node prev=node.prev;
        Node next=node.next;
        prev.next=node.next;
        next.prev=prev;
    }
        public void insertAtHead(Node node)
        {Node first=this.left.next;
         node.next=first;
         node.prev=first.prev;
         this.left.next=node;
         first.prev=node;

            // Node prev=this.right.prev;
            // node.prev=prev;
            // node.next=this.right;
            // prev.next=node;
            // this.right.prev=node;
        }
    public int get(int key) {
        if(cache.containsKey(key))
         {
             remove(cache.get(key));
             insertAtHead(cache.get(key));
             return cache.get(key).val;
         }
        return -1;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key))
        {
            Node newOne=cache.get(key);
            newOne.val=value;
            remove(newOne);
            insertAtHead(newOne);
            cache.put(key,newOne);
        }
        else
        {
           Node newNode=new Node(key,value);
           if(cache.size()>=cap)
           {
                        cache.remove(this.right.prev.key);
            remove(this.right.prev);
           }
           insertAtHead(newNode);
           cache.put(key,newNode);
        }
    }
}
