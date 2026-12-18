/**
 * Problem: Q0.43 - Student Pass or Fail Status
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n = sc.nextInt();
      //if(0<=n&&n>=100)
      {
        if (n>=35)
          System.out.println("Pass");
        else 
          System.out.println("Fail");
      }
      //else 
        //System.out.print("invalid mark");
    }
}
