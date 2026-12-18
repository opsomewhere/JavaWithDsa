package com.BinaryTree;

public class BT_02_heightOfTree {

    public static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            this.right = null;
            this.left = null;
        }
    }

    static class BinaryTree{
        static int idx = -1;
        public static int getBtSize(Node root){
            idx++;
            if(root == null){
                return 0;
            }
            Node newNode = new Node(idx);
            int left = getBtSize(root.left);
            int right = getBtSize(root.right);

            return Math.max(left,right)+1;
        }
    }



    static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        BinaryTree bt = new BinaryTree();

        System.out.println(bt.getBtSize(root));

    }
}
