package binarytree;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class Node {

  int data;
  Node left;
  Node right;

  Node(int data) {
    this.data = data;
  }
}

public class CayNhiPhanDu {

  static boolean isCayDu(Node root) {
    if (root == null) {
      return false;
    }

//    if ((root.left==null && root.right!=null) || (root.left!=null && root.left==null)){
//      return false;
//    }
    if (root.left == null && root.right == null) {
      return true;
    }
    return isCayDu(root.left) && isCayDu(root.right);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      int n = sc.nextInt();
      Map<Integer, Node> map = new HashMap<>();
      Set<Integer> childSet = new HashSet<>();

      for (int i = 0; i < n; i++) {
        int parentValue = sc.nextInt();
        int childValue = sc.nextInt();
        String direction = sc.next();

        Node parent = map.get(parentValue);

        if (parent == null) {
          parent = new Node(parentValue);
          map.put(parentValue, parent);
        }

        Node child = map.get(childValue);

        if (child == null) {
          child = new Node(childValue);
          map.put(childValue, child);
        }
        if (direction.equals("L")) {
          parent.left = child;
        } else {
          parent.right = child;
        }

        childSet.add(childValue);
      }

      Node root = null;

      for (int value : map.keySet()) {
        if (!childSet.contains(value)) {
          root = map.get(value);
          break;
        }
      }

      if (isCayDu(root)) {
        System.out.println(1);
      } else {
        System.out.println(0);
      }
    }
  }
}
