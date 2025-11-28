public class MujSpojovySeznam {

    private Node head;
    private Node tail;
    private int size;

    public MujSpojovySeznam() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void addFirst(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
        if (tail == null) {
            tail = newNode;
        }
        size++;
    }

    public void addToEnd(int value) {
        Node newNode = new Node(value);
        tail = newNode;
        size++;
    }


    public int getIndex(int index) {
        Node curr = head;
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }
        return curr.value;
    }

    public int deleteLast() {
        int cislo = tail.value;
        tail = null;
        size--;
        return cislo;
    }


    public String toString() {
        String text = "";
        Node curr = head;
        while (curr != null) {
            text += curr.value + " ";
            curr = curr.next;
        }
        return text;
    }


    public int size() {

        return size;
    }

    public int deleteFirst() {
        int cislo = head.value;
        head = head.next;
        size--;
        return cislo;
    }

    public boolean isEmpty() {
        if (size == 0) {
            return true;
        } else {
            return false;
        }
    }

    public int indexOf(int value) {
        Node curr = head;
        int index = 0;
        for (int i = 0; i < size-2; i++) {
            curr = curr.next;
            index++;
            if (curr.value == value) {
                return index;
            }
        }
       return -1;

    }

    public boolean contains(int value) {
        Node curr = head;
        for (int i = 0; i < size; i++) {
            curr = curr.next;

            if (curr.value == value) {
                return true;
            }
        }
        return false;
    }

    private class Node{
        int value;
        Node next;

        public Node(int value){
            this.value = value;
            this.next = null;
        }

        @Override
        public String toString() {
            return "Node{" +
                    "value=" + value +
                    '}';
        }
    }


}
