import java.util.HashMap;

class Node {
    int key;
    int value;
    Node left = null;
    Node right = null;

    public Node(int key, int val){
        this.key = key;
        this.value = val;
    }
}

public class LRU_Cache {
    private int capacity;
    private HashMap<Integer,Node> mp;
    // private int count;
    private Node head;
    private Node tail;
    
    public LRU_Cache(int capacity){
        this.capacity = capacity;
        mp = new HashMap<>();
        head = new Node(-1,-1);
        tail = new Node(-1,-1);
        head.right = tail;
        tail.left = head;
    }

    public void insert(int key, int value){

        if (mp.containsKey(key)){
            remove(key);
        }
        
        Node node = new Node(key,value);

        Node next = head.right;

        node.right = next;
        node.left = head;
        
        head.right = node;
        next.left = node;

        this.mp.put(key,node);

        if (this.mp.size()>capacity){
            Node tbr = tail.left;
            remove(tbr.key);
        }

    }
    public void remove(int key){
        Node node = this.mp.remove(key);
        if (node == null){
            return;
        }
        node.left.right = node.right;
        node.right.left = node.left;
        return;
    }

    public int get_value(int key){
        if(mp.containsKey(key)){
            Node node = this.mp.get(key);
            remove(key);
            insert(key, node.value);
            return node.value;
    
        }

        return -1;
        
    }
    public static void main(String[] args){

        LRU_Cache cache = new LRU_Cache(3);

        cache.insert(1,5);
        cache.insert(2,10);

        int res = cache.get_value(1);

        System.out.println(res);

        cache.insert(4,20);
        cache.insert(3,15);

        res = cache.get_value(1);

        System.out.println(res);



    }
       
}

