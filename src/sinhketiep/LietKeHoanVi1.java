package sinhketiep;

import java.util.Scanner;

public class LietKeHoanVi1 {

  static void hoanVi(int n) {

  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    int[] arr = new int[n];

    for (int i = 0; i < n; i++) {
      arr[i] = i + 1;
    }

    int count = 1;

    while (true) {
      System.out.print(count + ": ");
      for (int i = 0; i < n; i++) {
        System.out.print(arr[i] + " ");
      }
      System.out.println();

      int i = n - 2;
      while (i >= 0 && arr[i] > arr[i + 1]) {
        i--;
      }

      if (i < 0) {
        break;
      }
      int j = n - 1;
      while (arr[j] < arr[i]) {
        j--;
      }
      int temp = arr[j];
      arr[j] = arr[i];
      arr[i] = temp;

      int left = i + 1;
      int right = n - 1;
      while (left < right) {
        temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
      }
      count++;

    }
  }
}
