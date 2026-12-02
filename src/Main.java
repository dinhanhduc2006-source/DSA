
import java.util.Scanner;
import java.util.Stack;

public class Main {
  static int n,k;
  static int [] arrBanDau,result;
  static int count =0;

  static void solve(int i,int len,int sum){
    if (sum==k){
      for (int j = 0; j < len; j++) {
        System.out.print(result[j]+" ");
      }
      System.out.println();
      count++;
      return;
    }
    if (i==n){
      return;
    }
    solve(i+1,len,sum);
    result[len]=arrBanDau[i];
    solve(i+1,len+1,sum+result[len]);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    n= sc.nextInt();
    k=sc.nextInt();
    arrBanDau = new int[n];
    result= new int[n];
    for (int i = 0; i < n; i++) {
      arrBanDau[i]=sc.nextInt();
    }

    solve(0,0,0);
    System.out.println(count);
  }
}