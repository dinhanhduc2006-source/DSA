package sinhketiep;

import java.util.Scanner;

public class DayConTangDanBacK {

  static int n, k;
  static int[] arrBandau, result;
  static int count = 0;

  static void Try(int i, int len) {
    if (len == k) {
      count++;
      return;
    }

    if (i == n) {
      return;
    }

    Try(i + 1, len);

    if (len == 0 || arrBandau[i] > result[len - 1]) {
      result[len] = arrBandau[i];
      Try(i + 1, len + 1);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    n=sc.nextInt();
    k=sc.nextInt();

    arrBandau = new int[n];
    result = new int[n];

    for (int i = 0; i < n; i++) {
      arrBandau[i]=sc.nextInt();
    }

    Try(0,0);
    System.out.println(count);
  }
}
