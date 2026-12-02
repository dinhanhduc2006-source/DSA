package sinhketiep;

import java.util.Scanner;

public class TongDayConBangK {

  static int n, k;
  static int[] arrBanDau, arrIn;
  static int count = 0;

  static void Try(int i, int sum, int len) {

    if (sum == k) {
      for (int j = 0; j < len; j++) {
        System.out.print(arrIn[j] + " ");
      }
      System.out.println();
      count++;
      return;
    }

    if (i == n) {
      return;
    }

    Try(i + 1, sum, len);

    arrIn[len] = arrBanDau[i];

    Try(i + 1, sum + arrBanDau[i], len + 1);


  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    n = sc.nextInt();
    k = sc.nextInt();

    arrIn = new int[n];
    arrBanDau = new int[n];

    for (int i = 0; i < n; i++) {
      arrBanDau[i] = sc.nextInt();
    }
    Try(0, 0, 0);
    System.out.println(count);
  }
}
