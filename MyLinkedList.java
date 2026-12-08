public class MyLinkedList<E>{
    private Node<E> head, tail;
    private int size = 0;

    public MyLinkedList(){}
    public int size(){return size;}

    public void addFirst(E e){
        Node<E> newNode = new Node<>(e);
        newNode.next = head;
        head = newNode;
        size++;

        if (tail == null) tail = head;
    }

    public void addLast(E e){
        Node<E> newNode = new Node<>(e);

        if(tail == null) head = tail = newNode;
        else{
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

     public E removeFirst() {
        if(size == 0) return null;
        else if(size == 1){
            E temp = head.element;
            head = tail = null;
            size = 0;
            return temp;
        }
        else{
            E temp = head.element;
            head = head.next;
            size--;

            return temp;
        }
    }

    public E peek(){
        if(size == 0) return null;
        
        return head.element; 
    }

     public E set(int index, E e) {
        if(size == 0 || index < 0 || index > size) return null;

        Node<E> current = head;
        for(int i = 0; i < index; i++) 
            current = current.next;

        E currentValue = current.element;
        current.element = e;
        return currentValue;
    }

    public String toString(){

        StringBuilder result = new StringBuilder("[");
        if(size == 0){
            result.append("]");
            return result.toString();
        }

        Node<E> current = head;
        for(int i = 0; i < size; i++){
            result.append(current.element);
            current = current.next;
            if(current != null){
                result.append(", ");
            }
            else{
                result.append("]");
            }
        }

        return result.toString();
    }

    private static class Node<E>{
        private E element;
        private Node<E> next;

        public Node(E element){
            this.element = element;
        }
    }
}