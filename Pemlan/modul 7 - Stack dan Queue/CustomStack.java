public class CustomStack {
    Node top;
    int size;

    public void push(int x) {
        Node n = new Node(x);
        n.next = top;
        top = n;
        size++;
    }

    public int pop() {
        if (top == null)
            throw new RuntimeException("Stack is empty.");
        int val = top.data;
        top = top.next;
        size--;
        return val;
    }

    //tambahan method no.4
    public void angkasisipan(int target, int baru){
        if (top == null) {
            push(baru);
            return;
        }

        CustomStack tempStack = new CustomStack();
        boolean found = false;

        while (!isEmpty() && !found) { //pop semua elemen sampai ketemu sama target
            if(top.data == target) {
                found = true;
            } else {
                tempStack.push(pop());
            }
        }

        //menambahkan nilai baru setelah target ditemukan
        if (found) {
            push(baru);
            push(tempStack.pop());
        }

        //push kembali elemen yang tersisa di tempStack
        while (!tempStack.isEmpty()) {
            push(tempStack.pop());
        }
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int peek() {
        if (top == null)
            throw new RuntimeException("Stack is empty.");
        return top.data;
    }

    public static void main(String[] args){
        CustomStack custom = new CustomStack();
        custom.push(1);
        custom.push(2);
        custom.push(3);

        //output no.2
        System.out.println("Peek: " + custom.peek());

        //output no.4
        custom.angkasisipan(2, 5); // Menambahkan 5 setelah elemen 2
        System.out.println("\nafter angkasisipan(2, 5)" );

        System.out.print("Custom Stack: ");
        while (!custom.isEmpty()){
            System.out.print("[" + custom.pop() + "]");
        }

        //output no.3
        System.out.println("\nEnd.");

        /*System.out.println(custom.pop());*/
    }
}