

/*
Circular doubly linked list

Behavior:
    addFirst: adds node to first spot
    addLast: adds node to last spot
    removeFirst: remove first node
    removeLast: removes last node
    insertAt: insert at a specific index
    get: gets node at specific index

    size: returns size of stack
    isEmpty: returns is if it empty
    clear: removes all elements
    toString: returns a string representation in forward order
 */
public class CDLinkedList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public CDLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void addFirst(E data) {
        Node<E> newNode = new Node<>(data);
        if (isEmpty()) {
            newNode.setNext(newNode);
            newNode.setPrev(newNode);
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head); // new node points forward to old head
            newNode.setPrev(tail); // new node points back to tail
            tail.setNext(newNode); // tail wraps forward to new node
            head.setPrev(newNode); // old head points back to new node
            head = newNode;        // new node becomes head
        }
        size++;
    }

    // O(1)
    public void addLast(E data) {
        Node<E> newNode = new Node<>(data);
        if (isEmpty()) {
            newNode.setNext(newNode);
            newNode.setPrev(newNode);
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head); // new node wraps forward to head
            newNode.setPrev(tail); // new node points back to old tail
            tail.setNext(newNode); // old tail points forward to new node
            head.setPrev(newNode); // head points back to new tail
            tail = newNode;        // new node becomes tail
        }
        size++;
    }

    // O(1)
    public E removeFirst() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        E removed = head.getData();
        if (size == 1) {
            head = null;
            tail = null;
        } else {
            head = head.getNext(); // advance head
            head.setPrev(tail);    // new head points back to tail
            tail.setNext(head);    // tail wraps forward to new head
        }
        size--;
        return removed;
    }

    // O(1)
    public E removeLast() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        E removed = tail.getData();
        if (size == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.getPrev(); // retreat tail
            tail.setNext(head);    // new tail wraps forward to head
            head.setPrev(tail);    // head points back to new tail
        }
        size--;
        return removed;
    }

    // O(n)
    public void insertAt(int index, E data) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException("OUT OF BOUNDS!!!");
        if (index == 0) {
            addFirst(data);
            return;
        }
        if (index == size) {
            addLast(data);
            return;
        }
        Node<E> current = head;
        for (int i = 0; i < index; i++) current = current.getNext();
        Node<E> newNode = new Node<>(data);
        Node<E> prev = current.getPrev();
        newNode.setNext(current);
        newNode.setPrev(prev);
        prev.setNext(newNode);
        current.setPrev(newNode);
        size++;
    }
    // O(1)
    public E get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("OUT OF BOUNDS!!!");
        Node<E> current = head;
        for (int i = 0; i < index; i++) current = current.getNext();
        return current.getData();
    }

    // O(n)
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    // O(1)
    public int size() {
        return size;
    }
    //O(1)
    public boolean isEmpty() {
        return size() == 0;
    }
    
    // O(n)
    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder stringBuilder = new StringBuilder("[");
        Node<E> current = head;
        do {
            stringBuilder.append(current.getData());
            current = current.getNext();
            if (current != head) stringBuilder.append(" <-> ");
        } while (current != head);
        return stringBuilder.append("]").toString();
    }
}