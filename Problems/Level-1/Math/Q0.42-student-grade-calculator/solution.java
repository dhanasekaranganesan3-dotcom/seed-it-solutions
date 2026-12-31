/**
 * Problem: Q0.42 - Student Grade Calculator
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      if (n>=91){
        System.out.print("Grade A");
      }
      else if (n<=90&&n>=76){
        System.out.print("Grade B");
      }
      else if (n<=75&&n>=61){
        System.out.print("Grade C");
      }
      else if(n<=60){
        System.out.print("Grade D");
      }
    }
}
