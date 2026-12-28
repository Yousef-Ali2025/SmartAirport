package smartairport.datastructure;

public class CustomHashMap<K, V> {

    //Entry class, each Entry has key and value.
    protected static class Entry<K, V> {                   //<--- changed access to default
        K key;
        V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    
    /*create an array of buckets, where each used bucket holds a LinkedList of entries. 
    (we will later make it 16 buckets)*/
    public CustomLinkedList<Entry<K, V>>[] bucket;     //<--- changed access to default

    //amount of entries across all buckets, note that one bucket may hold multiple entries in a linked list
    private int size;

    //Constructor that initializes the array with 16 empty bucket slots.
    public CustomHashMap() {
        bucket = (CustomLinkedList<Entry<K, V>>[]) new CustomLinkedList[16];
        this.size = 0;
    }
    
//    ==================== HashMap Methods ====================    

    /*getHashKey Calculates which bucket a given key belongs to in your HashMap. its private since other classes 
    don't need it*/
    private int getHashKey(K key) {
        return Math.floorMod(key.hashCode(), bucket.length);

        /*There is no need to fully understand this line, but if you want:
        
        Every java object inherits a hashCode() method from the Object class. For integers, the hash code is the 
        integer itself. For strings, java calculates it using their characters (There is a whole calculation 
        method for that).
        
        Math.floorMod() ensures the resulting index is between 0 and bucket.length - 1 even if the hash code is 
        negative. We use bucket.length instead of hardcoding 16 because the bucket array grows whenever the HashMap is 
        resized.
         */
    }
    
    //Double the amount of buckets and rehash entries into new bucket lists. private since no other classes needs it.
    private void resize() {

        // Save the original bucket array.
        CustomLinkedList<Entry<K, V>>[] oldBucket = bucket;

        // Create a new array with double the capacity.
        bucket = (CustomLinkedList<Entry<K, V>>[]) new CustomLinkedList[oldBucket.length * 2];

        // Go through every old bucket.
        for (int i = 0; i < oldBucket.length; i++) {

            // Skip unused buckets.
            if (oldBucket[i] == null) {
                continue;
            }

            //now we will traverse the old bucket's linked list and rehash each entry into its new bucket.
            Node<Entry<K, V>> current = oldBucket[i].getHead();
            while (current != null) {

                // Retrieve the entry stored inside the node.
                Entry<K, V> entry = current.getData();

                // Recalculate its new bucket index in the new bucket array
                int index = getHashKey(entry.key);

                //if the bucket is empty, create a new linked list inside it.
                if (bucket[index] == null) {
                    bucket[index] = new CustomLinkedList<>();
                }

                // Insert the existing entry into its new bucket.
                bucket[index].addFirst(entry);

                current = current.getNextNode();
            }
        }
    }
    
//    ==================== Insertion ====================

    //Inserts a new key. If the key already exists, updates its value instead.
    public void put(K key, V value) {

        //Exception handling for null keys.
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not allowed");
        }

        //search for the entry with this key if it exists before (using findEntry method shown later)
        Entry<K, V> current = findEntry(key);
        //if it was found, change it to the new entered value and exit this method.
        if (current != null) {
            current.value = value;
            return;
        }

        //use previous getHashKey method to identifty currect bucket
        int index = getHashKey(key);

        //if the bucket is empty, create a new linked list inside it.
        if (bucket[index] == null) {
            bucket[index] = new CustomLinkedList<>();
        }

        //Insert the entry at the head of the linked list
        bucket[index].addFirst(new Entry<>(key, value));

        //increase size by one.
        size++;

        //uses resize method (doubles the amount of buckets) if the amount of entries exceeds 75% the amount of buckets.
        if (size > bucket.length * 0.75) {
            resize();
        }
    }
    
//    ==================== Deletion ====================
    
    //Removes the key and returns its value; null if not found.
    public V remove(K key) {

        //Search for the entry containing the specified key using findEntry method.
        Entry<K, V> current = findEntry(key);

        //if the key doesn't exist, return null.
        if (current == null) {
            return null;
        }

        //else, if it was found, remove the entry from its bucket using our LinkedList's remove method.
        bucket[getHashKey(key)].remove(current);

        //Decrease the total amount of entries once.
        size--;

        //return the value of the removed entry then exit method..
        return current.value;
    }

//    ==================== Search ====================
    
    //Searches for the specified key and returns its entry, or null if the key doesn't exist.
    protected Entry<K, V> findEntry(K key) {

        if (key != null) {  //Exception handling for null keys.
            int index = getHashKey(key);    //Calculate which bucket to search.

            if (bucket[index] != null) { /*If the bucket is empty, the key doesn't exist, 
                                           return null and exit method.
                                         */
                Node<Entry<K, V>> current = bucket[index].getHead(); //Start from the head of the bucket's linked list.

                while (current != null) { //Traverse the linked list until the key is found.
                    Entry<K, V> entry = current.getData();
                    
                    if (entry.key.equals(key)) { //if it was found, return the entry and exit the method
                        return entry;
                    }
                    
                    current = current.getNextNode();
                }

                /*if we went through the whole bucket and still didn't find 
                  the entry, return null and exit method
                */
                
                return null;
            }
            
            else return null;
        }
        throw new IllegalArgumentException("Null keys are not allowed");
    }
    
    // Returns the value associated with the given key (or null if not found)
    public V get(K key) {
        //Search for the entry containing the given key using findEntry method.
        Entry<K, V> current = findEntry(key);

        if (current != null) return current.value;
        else return null;
    }

    //Returns a list of current keys (There is no guarnteed order)
    public CustomLinkedList<K> keys() {

        //create a new empty linked list with will hold all of our keys
        CustomLinkedList<K> keys = new CustomLinkedList<>();

        //traverse every bucket.
        for (int i = 0; i < bucket.length; i++) {

            //skip if bucket is empty
            if (bucket[i] == null) {
                continue;
            }

            //traverse every node inside the current bucket
            Node<Entry<K, V>> current = bucket[i].getHead();
            while (current != null) {

                //Add each entry's key to the new linked list
                Entry<K, V> entry = current.getData();
                keys.addLast(entry.key);
                current = current.getNextNode();
            }
        }

        return keys;
    }
    
    //Checks whether a key exists, even when its value is null.
    public boolean containsKey(K key) {

        //Search for the entry containing the specified key using findEntry method.
        Entry<K, V> entry = findEntry(key);

        // Check whether the entry exists.
        return entry != null; // <-- changed this one too
    }
    
//    ==================== Getter ====================

    //Returns the number of stored key-value pairs.
    public int size() {
        return size;
    }

    // Returns true when there are no entries.
    public boolean isEmpty() {
        return size == 0;
    }
    
    @Override
    public String toString(){ // Still on progress..
        StringBuilder text = new StringBuilder("{");
        
        for(CustomLinkedList<Entry<K, V>> entryList : bucket){
            if(entryList != null){
                Node<Entry<K, V>> head = entryList.getHead();

                Node<Entry<K, V>> current = head;
                while(current != null){
                    text.append(current.getData().key + " = ").append(current.getData().value).append(", ");
                    
                    current = current.getNextNode();
                }
            }
        }
        text.delete(text.length()-2, text.length()).append("}");
        
        return text.toString();
    }
}
