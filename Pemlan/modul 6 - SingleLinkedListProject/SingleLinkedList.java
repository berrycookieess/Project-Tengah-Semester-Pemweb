public class SingleLinkedList {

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
            tail = data;
        }
        size++;
    }

    /*public static void main(String[] args) {

        SingleLinkedList list = new SingleLinkedList();

        System.out.println("Head: " + list.head);
        System.out.println("Tail: " + list.tail);

        list.addFirst(new Node("A"));
        System.out.println("Head: " + list.head.data);
        System.out.println("Tail: " + list.tail.data);
        

        list.addFirst(new Node("B"));
        System.out.println("Head: " + list.head.data);
        System.out.println("Tail: " + list.tail.data);

        list.addLast(new Node("C"));
        System.out.println("Head: " + list.head.data);
        System.out.println("Tail: " + list.tail.data);
    }*/

    //a. Mencari node dengan nilai tertentu
    Node find(Object data) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(data)) return current;
            current = current.next;
        }
        return null;
    }

    //b. Mencari node dengan posisi tertentu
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

    //c. Menghapus node diposisi ke-n
    void removeAt(int index) {
        if (index == 0) {
            head = head.next;
            return;
        }
        
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        
        current.next = current.next.next;
    }

    //d. Menghapus node dengan nilai data tertentu 
    void remove(Object data) {
        if (head.data.equals(data)) {
            head = head.next;
            return;
        }
        
        Node current = head;
        while (current.next != null) {
            if (current.next.data.equals(data)) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    //e. Menambah node di posisi (index) ke-n.
    void addAt(int index, Node newNode) {
        if (index == 0) {
            addFirst(newNode);
            return;
        }
        
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        
        newNode.next = current.next;
        current.next = newNode;
    }

    //f. Menambah node setelah node dengan nilai data tertentu.
    void addAfter(Object data, Node newNode) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                newNode.next = current.next;
                current.next = newNode;
                return;
            }
            current = current.next;
        }
    }

    //g. Menambah node sebelum node dengan nilai data tertentu.
    void addBefore(Object data, Node newNode) {
        if (head.data.equals(data)) {
            addFirst(newNode);
            return;
        }

        Node current = head;
        
        while (current.next != null) {
            if (current.next.data.equals(data)) {
                newNode.next = current.next;
                current.next = newNode;
                return;
            }
            current = current.next;
        }
    }
    
    //print list
    void print() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    //fungsi main
    public static void main(String[] args) {
        SingleLinkedList list = new SingleLinkedList();
        list.addFirst(new Node("A"));
        list.addLast(new Node("B"));
        list.addLast(new Node("C"));
        System.out.println("Awal:");
        list.print();


        //Output a
        System.out.println("\nFind B: " + list.find("B").data);

        //Output b
        System.out.println("\nIndex 1: " + list.get(1).data);

        //Output c
        list.removeAt(1);
        System.out.println("\nHapus index 1:");
        list.print();

        //Output d
        list.remove("C");
        System.out.println("\nHapus C:");
        list.print();

        //Output e
        list.addAt(1, new Node("D"));
        System.out.println("\nTambah D di index 1:");
        list.print();

        //Output f
        list.addAfter("A", new Node("E"));
        System.out.println("Tambah E setelah A:");
        list.print();

        //Output g
        list.addBefore("D", new Node("F"));
        System.out.println("\nTambah F sebelum D:");
        list.print();
}


}

