package binarytree;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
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
public class KiemTraNodeLaCungDoCao {

  static int doCao(Node root) {
    if (root == null) {
      return 0;
    }

    int left = doCao(root.left);
    int right = doCao(root.right);

    return 1 + Math.max(left, right);
  }

  static int leafLevel = -1;

  static boolean kiemTra(Node root, int level) {
    if (root == null) {
      return true;
    }

    if (root.left == null && root.right == null) {
      if (leafLevel == -1) {
        leafLevel = level;
      } else if (leafLevel != level) {
        return false;
      }
      return true;
    }

    return kiemTra(root.left, level + 1) && kiemTra(root.right, level + 1);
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

      leafLevel=-1;
      if (kiemTra(root,0)){
        System.out.println(1);
      } else {
        System.out.println(0);
      }
    }
  }
}
