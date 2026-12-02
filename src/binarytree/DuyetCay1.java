package binarytree;

import java.util.Scanner;

//class Node {
//
//  int data;
//  Node left;
//  Node right;
//
//  Node(int data) {
//    this.data = data;
//  }
//}
public class DuyetCay1 {

  static int preIndex = 0;

  static Node buildTree(int[] inorder, int[] preorder, int inStart, int inEnd) {

    if (inStart > inEnd) {
      return null;
    }

    int rootValue = preorder[preIndex];
    preIndex++;

    Node root = new Node(rootValue);

    int rootIndex = -1;

    for (int i = inStart; i <= inEnd; i++) {
      if (rootValue == inorder[i]) {
        rootIndex = i;
        break;
      }
    }

    root.left = buildTree(inorder, preorder, inStart, rootIndex - 1);

    root.right = buildTree(inorder, preorder, rootIndex + 1, inEnd);

    return root;
  }

  static void postorer(Node root) {

    if (root == null) {
      return;
    }

    postorer(root.left);
    postorer(root.right);
    System.out.print(root.data + " ");
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      int n = sc.nextInt();
      int[] inorder = new int[n];
      int[] preorder = new int[n];

      for (int i = 0; i < n; i++) {
        inorder[i] = sc.nextInt();
      }
      for (int i = 0; i < n; i++) {
        preorder[i] = sc.nextInt();
      }

      preIndex=0;
      postorer(buildTree(inorder, preorder, 0, n - 1));
      System.out.println();
    }
  }
}
