/**
 * Problem: Q0.228 - Second Largest Element in Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n = sc.nextInt();
      int a[]=new int[n];
      for (int i=0;i<n;i++){
        a[i]=sc.nextInt();
      }
      int m=0;
      int s=0;
      for (int i=0;i<n;i++){
        if(a[i]>m){
          s=m;
        m=a[i];
      }
      else if (a[i]>s&&a[i]<m){
        s=a[i];
      }
    }
  System.out.print(s);
    }
}
