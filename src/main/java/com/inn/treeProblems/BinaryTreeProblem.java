package main.java.com.inn.treeProblems;

public class BinaryTreeProblem {

    static int index = 0;

    public static void main(String[] args) {

        int[] arr = {1,2,-1,3,4,5,6,-1};

        Node root = createTree(arr);

        System.out.println("Preorder:");
        preorder(root);

        System.out.println("\nInorder:");
        inorder(root);

        System.out.println("\nPostorder:");
        postorder(root);
    }

    static Node createTree(int[] arr) {

        if (index >= arr.length)
            return null;

        if (arr[index] == -1) {
            index++;
            return null;
        }

        Node root = new Node(arr[index++]);

        root.left = createTree(arr);
        root.right = createTree(arr);

        return root;
    }

    static void preorder(Node root) {
        if (root == null)
            return;

        //NLR
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    static void inorder(Node root) {
        if (root == null)
            return;

        inorder(root.left);//LNR
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    static void postorder(Node root) {
        if (root == null)
            return;

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }
}

class Node {

    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}