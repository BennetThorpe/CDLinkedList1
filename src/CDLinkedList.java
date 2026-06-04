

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
    private int size;

    public CDLinkedList() {
        this.head = null;
        this.size = 0;
    }


    public void addFirst(E data) {
        Node<E> newNode = new Node<>(data);
        if (isEmpty()) {
            newNode.setNext(newNode); // points to self because only self
            newNode.setPrev(newNode);
            head = newNode;
        } else {
            Node<E> tail = head.getPrev();
            newNode.setNext(head); // New node head points to old head
            newNode.setPrev(tail); // New node tail points to old tail
            tail.setNext(newNode); // old tail points to new node head
            head.setPrev(newNode); // old head points to new node tail
            head = newNode; // new node is head
        }
        size++;
    }

    // O(1)
    public void addLast(E data) {
        Node<E> newNode = new Node<>(data);
        if (isEmpty()) {
            newNode.setNext(newNode); // points to self because only self
            newNode.setPrev(newNode);
            head = newNode;
        } else {
            Node<E> tail = head.getPrev();
            newNode.setNext(head);
            newNode.setPrev(tail);
            tail.setNext(newNode);
            head.setPrev(newNode);
        }
        size++;
    }

    // O(1)
    public E removeFirst() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        Node<E> tail = head.getPrev();
        E removed = head.getData();
        if (size == 1) {
            head = null;
        } else {
            head = head.getNext(); // get next head
            head.setPrev(tail);    // next head points to tail
            tail.setNext(head);    // tail point to new head
        }
        size--;
        return removed;
    }

    public E removeLast() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        Node<E> tail = head.getPrev();
        Node<E> newtail = tail.getPrev();
        E removed = tail.getData();
        if (size == 1) {
            head = null;
        } else {
            newtail.setNext(head); // new last node points to head
            head.setPrev(newtail); // head points to tail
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