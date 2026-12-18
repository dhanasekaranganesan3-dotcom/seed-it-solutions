/**
 * Problem: Q0.26 - Scan String Until Lowercase Letter
 * Category: Math
 * Difficulty: Beginner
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
      String s = sc.nextLine();
      System.out.print(s.replaceAll("[a-z].*" , ""));
    }
}
