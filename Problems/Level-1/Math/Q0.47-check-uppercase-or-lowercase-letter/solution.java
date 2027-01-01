/**
 * Problem: Q0.47 - Check Uppercase or Lowercase Letter
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-01
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      char ch = sc.next().charAt(0);
      if (ch>='A'&&ch<='Z'){
        System.out.print("UPPERCASE");
      }
      else {
        System.out.print("LOWERCASE");
      }
    }
}
