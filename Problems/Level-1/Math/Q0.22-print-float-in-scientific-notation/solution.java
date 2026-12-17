/**
 * Problem: Q0.22 - Print Float in Scientific Notation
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
      double floatVal= sc.nextDouble();
      System.out.printf("%e%n", floatVal);

    }
}
