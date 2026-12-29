/**
 * Problem: Q0.174 - Find Maximum Digit in a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n = sc.nextInt();
      int sum = 0;
      while (n>0){
        int a =n%10;
        if(a>sum){
          sum=a;
        }
        n=n/10;
      }
      System.out.print(sum);
    }
}
