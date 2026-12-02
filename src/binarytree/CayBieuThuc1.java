package binarytree;

import java.util.Scanner;
import java.util.Stack;

class Node1 {

  char data;
  Node1 left;
  Node1 right;

  Node1(char data) {
    this.data = data;
  }
}

public class CayBieuThuc1 {

  static Node1 buildCayBieuThuc(String s) {
    Stack<Node1> stack = new Stack<>();

    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);

      if (Character.isLetter(c)) {
        Node1 node = new Node1(c);
        stack.push(node);
      } else {
        Node1 node = new Node1(c);

        node.right = stack.pop();
        node.left = stack.pop();

        stack.push(node);
      }
    }
    return stack.pop();
  }

  static void inorder(Node1 root) {
    if (root == null) {
      return;
    }

    inorder(root.left);
    System.out.print(root.data );
    inorder(root.right);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      String s = sc.next();
      inorder(buildCayBieuThuc(s));
      System.out.println();
    }
  }
}
