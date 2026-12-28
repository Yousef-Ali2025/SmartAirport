package smartairport.datastructure;

// First in, first out. The front of the line is the head of the list.
public class CustomQueue<T> {
    private final CustomLinkedList<T> items = new CustomLinkedList<>();

    // Join the back of the line.
    public void enqueue(T value) {
        items.addLast(value);
    }

    // Take the first item out, or return null if empty.
    public T dequeue() {
        return items.removeFirst();
    }

    // Look at the first item without taking it out.
    public T peek() {
        return items.peekFirst();
    }

    // Let the list keep track of the count.
    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Position zero is the front.
    public T get(int index) {
        return items.get(index);
    }

    // Remove a cancelled item while keeping the others in order.
    public boolean remove(T value) {
        return items.remove(value);
    }
    
    @Override
    public String toString(){
        String text = "";
        for(Node<T> item = items.getHead(); item != null; item = item.getNextNode()){
            text += item.getData() + "\n";
        }
        return text;
    }
}
