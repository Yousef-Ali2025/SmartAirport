package smartairport.datastructure;


// TODO: Continue creating the put() method and finalize the HashMap by tonight

/*
__Introduction
HashMap to implement fast entity searches using key and value
composition.

__How it works
* HashMap uses buckets of array with type Node that stores key, value, and next.
* The bucket of arrays are used for fast lookup.

Keys are turned into hashes using object's getHash() method that returns an int
then divided by the array's length. The remainder of it is the array index
number it belongs to. --> bucket[key.getHash % bucket.length]


*/

public class CustomHashMap<K,V> {
    private static class Node<K,V>{
        K key;
        V value;
        Node<K,V> next;
        
        public Node(K key, V value){
            this.key = key;
            this.value = value;
        }
    }
    
    /*
    HashMap bucket implementation can use just its own Node or use an array of
    linked list with the type of HashMap's Node.
    
    --> LinkedList<Node<K,V> bucket;
    --> Node<K,V> bucket;
    
    An implementation using Node<K,V> is more efficient and flexible since
    we wont need to access linkedlist's data.
    */
    Node<K,V>[] bucket;
    int size;
    
    public CustomHashMap(){
        bucket = (Node<K,V>[]) new Object[16];
        this.size = 0;
    }
    
    /*
    This is the array index to determine which bucket the item belongs to.
    */
    private int getHashKey(K key){
        return key.hashCode() % bucket.length;
    }
    
    public void put(K key, V value){
        Node<K,V> n = new Node(key, value);
        int index = getHashKey(key);
        
        Node<K,V> head = bucket[index];
        if(head != null){
            Node<K,V> temporary = bucket[index];/* Temporary is similiar to
                                                   LinkedList's Current. 
                                                */
            
            while(temporary != null && !temporary.key.equals(key)){
                temporary = temporary.next;
            }
        }
        else{
            head = n;
            size++;
        }
    }
}
