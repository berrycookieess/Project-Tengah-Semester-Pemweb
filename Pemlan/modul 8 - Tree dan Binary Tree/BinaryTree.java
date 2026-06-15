import java.util.LinkedList;
import java.util.Queue;
public class BinaryTree {

    Node root;
    
    public void add(String data) {
        if (root == null) {
            root = new Node(data);
            return;
            }
        root.add(data);
    }

    public void preTraverse(Node node) {
        if (node == null) return;
        System.out.printf("[%s]", node.data);
        preTraverse(node.left);
        preTraverse(node.right);
    }

    public void inTraverse(Node node) {
        if (node == null) return;
        inTraverse(node.left);
        System.out.printf("[%s]", node.data);
        inTraverse(node.right);
    }

    public void postTraverse(Node node) {
        if (node == null) return;
        postTraverse(node.left);
        postTraverse(node.right);
        System.out.printf("[%s]", node.data);
    }

    //Method jumlah node (no. 5)
    public int countNodes(Node node) {
        if (node == null) return 0;
        int leftCount = countNodes(node.left);
        int rightCount = countNodes(node.right);
        return 1 +leftCount + rightCount;
    }

    //Method jumlah daun (no. 6)
    public int countLeaves(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        int leftLeaves = countLeaves(node.left);
        int rightLeaves = countLeaves(node.right);
        return leftLeaves + rightLeaves;
    }

    //Method tinggi pohon (no. 7)
    public int height(Node node) {
        if (node == null) return 0;
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    //no. 9
    public void levelTraverse(Node node) {
    if (node == null) return;

    Queue<Node> queue = new LinkedList<>();
    queue.add(node);

    while (!queue.isEmpty()) {
        Node current = queue.poll();
        System.out.printf("[%s]", current.data);

        if (current.left != null) {
            queue.add(current.left);
        }
        if (current.right != null) {
            queue.add(current.right);
        }
    }
}

    
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        /*for (int i = 0; i < 10; i++) {
            int nilai = (int) (Math.random() * 100);
            System.out.printf("Nilai %d dimasukkan.\n", nilai);
            tree.add(nilai);
        }*/

       //Perubahan code no.8
        tree.add("DEPI");
        tree.add("ADHANI");
        tree.add("YUMNA");
        tree.add("AYU");
        tree.add("TING");
        tree.add("CITRA");
        tree.add("PUTRI");
        tree.add("FATIMAH");


        System.out.println("\nPreorder Traversal:");
        tree.preTraverse(tree.root);
        System.out.println("\nInorder Traversal:");
        tree.inTraverse(tree.root);
        System.out.println("\nPostorder Traversal:");
        tree.postTraverse(tree.root);

        //output no.5
        System.out.println("\nJumlah Node: " + tree.countNodes(tree.root));

        //output no.6
        System.out.println("\nJumlah Daun: " + tree.countLeaves(tree.root));

        //output no.7
        System.out.println("\nTinggi Pohon: " + tree.height(tree.root));

        //output no.9
        System.out.println("\nLevel Order Traversal:");
        tree.levelTraverse(tree.root);
    }
    
}
