package smartairport.datastructure;

public class CustomStack<T> {

    private CustomLinkedList<T> items;

    public CustomStack() {
        items = new CustomLinkedList<T>();
    }

    public void push(T value) {
        items.addFirst(value);
    }

    public T pop() {
        if (items.isEmpty()) {
            return null;
        } else {
            T data = items.removeFirst();
            return data;
        }
    }

    public T peek() {
        if (items.isEmpty()) {
            return null;
        } else {
            T data = items.peekFirst();
            return data;
        }
    }

    public int size() {
        int count = items.size();
        return count;
    }

    public boolean isEmpty() {
        if (items.size() == 0) {
            return true;
        } else {
            return false;
        }
    }

    public T get(int index) {
        T data = items.get(index);
        return data;
    }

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
