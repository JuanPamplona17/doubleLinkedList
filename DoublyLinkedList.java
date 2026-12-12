public class DoublyLinkedList<T> {
    private class Node {
        T data;
        Node prev;
        Node next;

        Node(T data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // devuelve el tamaño de la lista
    public int getSize() {
        return size;
    }

    // inserta un nuevo elemento en la lista
    public void insert(T data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    // muesta el elemento que esta en el indice "n"
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    // muestra si un elemento esta en la lista
    public boolean contains(T data) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // muestra la lista por consola
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // remueve un elemento de la lista
    public void remove(T data) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }
                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev;
                }
                size--;
                return;
            }
            current = current.next;
        }
    }

    // reemplaza un elemento de la lista
    public void replace(T oldData, T newData) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(oldData)) {
                current.data = newData;
                return;
            }
            current = current.next;
        }
    }

    // concatenar dos listas
    public void concatenate(DoublyLinkedList<T> otherList) {
        if (otherList == null || otherList.getSize() == 0) {
            return;
        }

        if (this.head == null) {
            this.head = otherList.head;
            this.tail = otherList.tail;
        } else {
            this.tail.next = otherList.head;
            otherList.head.prev = this.tail;
            this.tail = otherList.tail;
        }

        this.size += otherList.getSize();
    }
}
