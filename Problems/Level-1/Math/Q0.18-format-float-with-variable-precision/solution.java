/**
 * Problem: Q0.18 - Format Float with Variable Precision
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-17
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      float n1 = sc.nextFloat();
      int n2 = sc.nextInt();
      System.out.printf("%."+n2+"f", n1);
    }
}
