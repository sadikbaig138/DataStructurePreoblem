package main.java.com.inn.treeProblems;

import javax.swing.tree.TreeNode;
import java.util.*;

public class LevelOrderTraversal {
    static int index=0;
    public static void main(String[] args){
        Queue<Node> queue=new LinkedList<>();
        int[] arr={1,2,3,4,-1,5,6,7};
        Node root=createTree(arr);
        queue.add(root);

        List<List<Integer>> result=new ArrayList<>();

        queue.add(root);

        while(!queue.isEmpty()){
            Node node=queue.poll();
            printNode(node);
            if(node.left!=null){
                queue.add(node.left);
            }
            if(node.right!=null){
                queue.add(node.right);
            }
        }
        System.out.println("Finished..........");
        result.reversed();
        System.out.println();
    }

    public static Node createTree(int[] arr){
        if(index>arr.length){
            return null;
        }
        if(arr[index]==-1){
            return null;
        }
        Node root=new Node(arr[index++]);
        root.left=createTree(arr);
        root.right=createTree(arr);
        return root;
    }

    public static void printNode(Node node){
        if(node!=null){
            System.out.println("Node="+node.data);
        }
    }

    public static List<List<Integer>> check(){
        Stack<List<Integer>> stack=new Stack<>();
        stack.add(List.of(1));
        stack.add(List.of(2));
        return stack;
    }
}
