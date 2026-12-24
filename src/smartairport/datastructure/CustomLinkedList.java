package smartairport.datastructure;

/*The node class is just like the one we learned at linked list. Except that this time I added generics 
because we're gonna use this for more than just integers in this project.*/
class Node<T> {

    //data stores the node's data, nextNode stores the reference to the next Node.
    private T data;
    private Node<T> nextNode;

    //constructor:
    Node(T data) {
        this.data = data;

    }

    //setters and getters:
    public T getData() {
        return data;
    }

    public void setValue(T value) {
        this.data = value;
    }

    public Node<T> getNextNode() {
        return nextNode;
    }

    public void setNextNode(Node<T> next) {
        this.nextNode = next;
    }

    //toString method:
    @Override
    public String toString() {
        return String.valueOf(data);
    }
}

//I've added lots of new methods here - I will post them in the group. I've also added exception handling just in case.
public class CustomLinkedList<T> {

    private Node<T> head;

    //added tail. tail leads to the last node (not Null, the one before that) if the list is empty, then it is null.
    private Node<T> tail;

    //added size, just measures the list's size
    private int size;

    //returns the size
    public int size() {
        return size;
    }

    //checks if the list is empty
    public boolean isEmpty() {
        return size == 0;
    }
    
    // Returns the head node so other classes in the same package can traverse the linked list.
    Node<T> getHead() {
        return this.head;
    }

//    ==================== Insertion ====================
    
    /*Note for the 2 methods above: index/position starts at 0 and goes up to size - 1. 
    This is a common way of counting in programming */
    //adds a node at a given index. Uses addFirst method if it was the first index or addLast if index equals size
    public void add(int index, T value) {

        //exception handling if the givin index/position is less than 0 or more than the size of the list.
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }

        //Exception handling for null values.
        if (value == null) {
            throw new IllegalArgumentException("Null values are not allowed");
        }

        //if statements if you choose the first or last index.
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == size) {
            addLast(value);
            return;
        }

        /*If the index is in the middle, find the previous node (index - 1). Save its next link in the new
        node before changing the previous node's link.
         */
        Node<T> previous = nodeAt(index - 1);
        Node<T> newNode = new Node<>(value);
        newNode.setNextNode(previous.getNextNode());
        previous.setNextNode(newNode);

        //increase size once
        size++;

    }
    
    /*almost exactly like insertAtHead method that we learned in linked list, except that I made it change the
    tail too if this was the first node added (and of course added the exception handling and a new line for size)
     */
    public void addFirst(T value) {

        //Exception handling for null values 
        if (value == null) {
            throw new IllegalArgumentException("Null values are not allowed");
        }

        //the same thing we learned in linkedList (insertAtHead method)
        Node<T> newNode = new Node<>(value);
        newNode.setNextNode(this.head);
        this.head = newNode;

        //If this is the first node in the list, it is also the tail.
        if (this.tail == null) {
            this.tail = newNode;
        }

        //increase size once
        size++;

    }

    //This one is new, it adds a node at the tail (or both the head and tail if the list is empty).
    public void addLast(T value) {

        //Exception handling for null values.
        if (value == null) {
            throw new IllegalArgumentException("Null values are not allowed");
        }

        //Create a new node containing the given value.
        Node<T> newNode = new Node<>(value);

        if (this.tail == null) {
            //if The list is empty, the new node becomes also the head (we will make it the tail later).
            this.head = newNode;
        } else {
            //else, Link the current last node to the new node (we must do this before making it the tail, order matters.
            this.tail.setNextNode(newNode);
        }

        //The new node becomes the tail
        this.tail = newNode;

        //increase size once
        size++;
    }
    
//    ==================== Deletion ====================

    //removes head and returns its value. if it was the only node, both head and tail are set to null.
    public T removeFirst() {

        //if the list is empty, do nothing and return null.
        if (this.head == null) {
            return null;
        }

        //save it before removing, so that you can return its value later
        T value = this.head.getData();
        this.head = this.head.getNextNode();

        //decrease size once
        size--;

        //If the list is now empty, clear the tail reference as well.
        if (this.head == null) {
            this.tail = null;
        }

        //return the removed value
        return value;

    }

    //removes the first node containing a specified value.
    public boolean remove(T value) {
        Node<T> previous = null;

        //current will be the node to remove. start searching from the head.
        Node<T> current = this.head;

        //Traverse the list until the value is found or the end is reached.
        while (current != null) {

            //Stop when the current node contains the specified value.
            if (current.getData().equals(value)) {
                break;
            }

            //Keep previous one node behind current while traversing.
            previous = current;
            current = current.getNextNode();
        }

        //if current is null, the value wasn't found. do nothing.
        if (current == null) {
            return false;
        }

        //if current reached somewhere but previous is still null, then current is the first node, removeFirst method.
        if (previous == null) {
            removeFirst();
            return true;
        }

        //if current is in the middle or at the end, bypass current by linking previous directly to the next node.
        previous.setNextNode(current.getNextNode());

        //if current is the last node, update the tail too.
        if (current == this.tail) {
            this.tail = previous;
        }

        //decrease size once
        size--;
        return true;
    }

//    ==================== Search ====================
    
    //returns a node at a given index/position (this method is private, it will be used only here).
    private Node<T> nodeAt(int index) {
        Node<T> current = this.head;
        for (int i = 0; i < index; i++) {
            current = current.getNextNode();
        }
        return current;
    }
    
    /*
    New Method to see if it has an item already.. i'll explain later
    */
    public boolean contains(T item){
        boolean found = false;

        if(!isEmpty()){
            Node<T> t = head;
            
            int c = 1;
            while(t.getNextNode() != null && t.getNextNode().getData() != item){
                t = t.getNextNode(); c++;
            }

            if(c <= size && t.getData().equals(item)){
                found = true;
            }
        }
        return found;
    }

    //This is where we retrieve the data stored inside the node at the given index.
    public T get(int index) {

        //exception handling if the givin index/position is less than 0 or equal to or more than the size of the list.
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }

        //calls the private nodeAt method above.
        return nodeAt(index).getData();

    }
    
    //returns head data. returns null if the list is empty.
    public T peekFirst() {
        if (this.head == null) {
            return null;
        } else {
            return this.head.getData();
        }
    }
    
//    ==================== toString ====================
    
    @Override
    public String toString(){
        String text = "[";
        
        Node t = head;
        
        
        while(t != null && t.getNextNode() != null){
            text += t.getData() + ", ";
            t = t.getNextNode();
        }
        
        if(t!= null) text += t + "]";
        else text += "]";
        
        
        return text;
    }
}
