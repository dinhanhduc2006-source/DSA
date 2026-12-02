package sinhketiep;

import java.util.Scanner;

public class TapConLienKePhiaTruoc {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = sc.nextInt();
    while (t-- > 0) {
      int n = sc.nextInt();
      int k = sc.nextInt();
      int[] arr = new int[k];
      for (int i = 0; i < k; i++) {
        arr[i] = sc.nextInt();
      }

      int i = k - 1;
      while (i >= 0 && arr[i] == i + 1) {
        i--;
      }

      if (i >= 0) {
        arr[i]--;
        for (int j = i + 1; j < k; j++) {
          arr[j] = arr[j - 1] + 1;
        }
      } else {
        for (int j = 0; j < k; j++) {
          arr[j]=j+k;
        }
      }
      for (int j = 0; j < k; j++) {
        System.out.print(arr[j]+" ");
      }
    }
  }
}
