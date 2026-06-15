public class DoubleLinkedList {

    Node head, tail;
    int size = 0;
    
    void init() { head = null; }
    boolean isEmpty() { return size == 0; }
    int size() { return size; }
    
    void addFirst(Node data) {
        if (isEmpty()) {
            head = data;
            tail = data;
        } else {
            data.next = head;
            head.prev = data;
            head = data;
        }
        size++;
    }
    
    void addLast(Node data) {
        if (isEmpty()) {
            head = data;
            tail = data;
        } else {
            tail.next = data;
            data.prev = tail;
            tail = data;
        }
        size++;
    }
    
    void print() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    void printReverse() {
        Node current = tail;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    /*public static void main(String[] args) {

        DoubleLinkedList list = new DoubleLinkedList();
        
        Node nodeA = new Node("A");
        Node nodeB = new Node("B");
        Node nodeC = new Node("C");
        
        list.addLast(nodeA);
        System.out.println("head: " + list.head.data);
        System.out.println("tail: " + list.tail.data);
        
        list.addLast(nodeB);
        System.out.println("head: " + list.head.data);
        System.out.println("tail: " + list.tail.data);
        
        list.addLast(nodeC);
        System.out.println("head: " + list.head.data);
        System.out.println("tail: " + list.tail.data);
        
        list.print();

        System.out.println("Next of B: " + nodeB.next.data);
        System.out.println("Prev of B: " + nodeB.prev.data);

        System.out.println("Print normal:");
        list.print();
        
        System.out.println("Print reverse:");
        list.printReverse();
    }*/

        // a. Mencari node dengan nilai tertentu
        Node find(Object data) {
            Node current = head;
            while (current != null) {
                if (current.data.equals(data)) return current;
                current = current.next;
            }
            return null;
        }
        
        // b. Mencari node diposisi ke-n
        Node get(int index) {
            Node current = head;
            int i = 0;
            while (current != null) {
                if (i == index) return current;
                current = current.next;
                i++;
            }
            return null;
        }
        
        // c. Menghapus node diposisi ke-n
        void removeAt(int index) {
            Node current = get(index);
            if (current == null) return;

            if (current == head) {
                head = head.next;
                if (head != null) head.prev = null;
                return;
            }
            
            if (current == tail) {
                tail = tail.prev;
                tail.next = null;
                return;
            }
            
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
        
        // d. Menghapus node dengan nilai data tertentu
        void remove(Object data) {
            Node current = find(data);
            if (current == null) return;

            if (current == head) {
                head = head.next;
                if (head != null) head.prev = null;
                return;
            }
            
            if (current == tail) {
                tail = tail.prev;
                tail.next = null;
                return;
            }
            
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
        
        // e. Menambahkan node pada posisi ke-n
        void addAt(int index, Node newNode) {
            if (index == 0) {
                newNode.next = head;
                if (head != null) head.prev = newNode;
                head = newNode;
                return;
            }
            Node current = get(index);
            if (current == null) return;

            newNode.prev = current.prev;
            newNode.next = current;
            current.prev.next = newNode;
            current.prev = newNode;
        }
        // f. Menambahkan node setelah node dengan nilai data tertentu
        void addAfter(Object data, Node newNode) {
            Node current = find(data);
            if (current == null) return;

            newNode.next = current.next;
            newNode.prev = current;
            
            if (current.next != null) {
                current.next.prev = newNode;
            } else {
                tail = newNode;
            }
            
            current.next = newNode;
        }
        
        // g. Menambahkan node sebelum node dengan nilai data tertentu
        void addBefore(Object data, Node newNode) {
            Node current = find(data);
            if (current == null) return;

            newNode.prev = current.prev;
            newNode.next = current;

            if (current.prev != null) {
                current.prev.next = newNode;
            } else {
                head = newNode;
            }
            current.prev = newNode;
        }

//MAIN
public static void main(String[] args) {
    DoubleLinkedList list = new DoubleLinkedList();

    list.addLast(new Node("A"));
    list.addLast(new Node("B"));
    list.addLast(new Node("C"));
    
    System.out.println("Awal:");
    list.print();

// Output a
    System.out.println("Find B: " + list.find("B").data);

// Output b
    System.out.println("Index 1: " + list.get(1).data);

// Output c
    list.removeAt(1);
    System.out.println("Hapus index 1:");
    list.print();

//Output d
    list.remove("C");
    System.out.println("Hapus C:");
    list.print();

//Output e
    list.addAt(1, new Node("D"));
    System.out.println("Tambah D di index 1:");
    list.print();
    
// Output f
    list.addAfter("A", new Node("E"));
    System.out.println("Tambah E setelah A:");
    list.print();
// Output g
    list.addBefore("D", new Node("F"));
    System.out.println("Tambah F sebelum D:");
    list.print();
}
}


