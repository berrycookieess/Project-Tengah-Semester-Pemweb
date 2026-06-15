public class CustomQueue {

    private Node head, tail;
    private int size = 0;

    public void enqueue(int x) {
        Node n = new Node(x);
        if (tail != null) tail.next = n;
        tail = n;
        if (head == null) head = tail;
        size++;
    }
    
    public int dequeue() {
        if (head == null)
            throw new RuntimeException("Queue is empty.");
        int val = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return val;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }

     //no.3
        public void print(){
            if (isEmpty()) {
                System.out.println("Queue is empty.");
                return;
            }

            Node current = head;
    System.out.print("Queue: [");
    while (current != null) {
        System.out.print(current.data);
        if (current.next != null) {
            System.out.print(", ");
        }
        current = current.next;
    }
    System.out.println("]");
}

        //no.4
        public int peek(){
            if (head == null)
                throw new RuntimeException("Queue is empty.");
            return head.data;
        }

    public static void main(String[] args){
        CustomQueue queue = new CustomQueue();

        //inisialisasi queue
        queue.enqueue(5);
        queue.enqueue(15);
        queue.enqueue(25);
        System.out.println("Apakah queue kosong? " + queue.isEmpty()); //pembuktian isEmpty() sebelum dequeue no.3
        System.out.println("Isi awal equeue:"); //pembuktian print() no.3
        queue.print();

        //no.2 dequeue 1x dan enqueue 2x
        System.out.println("Dequeue: " + queue.dequeue()); // should print 5
        queue.enqueue(35);
        queue.enqueue(45);
        System.out.println();

        System.out.println("Isi queue setelah operasi"); //pembuktiaan print() no.3
        queue.print();
        
        System.out.print("Custom Queue: ");
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println();

        System.out.println("Apakah queue kosong sekarang? " + queue.isEmpty()); // pembuktian isEmpty() setelah dequeue no.3
        System.out.println();
    }
}
