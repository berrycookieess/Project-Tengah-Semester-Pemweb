import java.util.Scanner;
import java.util.Stack;

public class UndoRedo {

    Stack<String> undoStack = new Stack<>();
    Stack<String> redoStack = new Stack<>();
    
    public void action(String command) {
        System.out.println("Action: " + command);
        undoStack.push(command);
        redoStack.clear();
        this.print();

    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            System.out.println();
        }else{
            String undoredo = undoStack.pop(); //Penambahan no.1
            redoStack.push(undoredo);
            System.out.println("\nUndo: " + undoredo);
        }
        this.print();
    }

    public void redo() {
        if (redoStack.isEmpty())
            System.out.println("Nothing to redo.");
        else {
            String undoredo = redoStack.pop(); //Penambahan no.1
            undoStack.push(undoredo);
            System.out.println("\nRedo: " + undoredo);
        }
        this.print();
    }

    public static void print(Stack<String> stack) {
        System.out.println("Stack Undo: ");
        for(String s: stack)
            System.out.print(s + " ");
        System.out.println();
    }

    //No.2
    public void print() {
    System.out.print("Undo Stack: ");
    for(String s: undoStack)
        System.out.println(s + " ");
    

    System.out.print("Redo Stack: ");
    for(String s: redoStack)
        System.out.print(s + " ");
    System.out.println();

    System.out.println();
}


    //main method untuk menjalankan program
    public static void main(String[] args) {
        UndoRedo app = new UndoRedo();
        Scanner scanner = new Scanner(System.in);
        String command;
        while (true) {
            System.out.print("---------------------------------");
            System.out.println("\nKetikkan teks sebagai command.");
            System.out.println("Ketik U untuk melakukan Undo");
            System.out.println("Ketik R untuk melakukan Redo");
            System.out.println("Ketik X untuk mengakhiri program.");
            System.out.print("Command: ");
            command = scanner.nextLine();
            if (command.equalsIgnoreCase("x")) break;
            if (command.equalsIgnoreCase("u")) { app.undo(); }
            else if (command.equalsIgnoreCase("r")) { app.redo(); }
            else app.action(command);
        }
        
        scanner.close();
        System.out.println("Program selesai.");
    }

}

//Devita Adhani Yumna Musti
//255150407111093