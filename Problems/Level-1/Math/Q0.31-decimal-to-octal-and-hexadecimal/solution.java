/**
 * Problem: Q0.31 - Decimal to Octal and Hexadecimal
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-19
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int a = sc.nextInt();
      int b = sc.nextInt();

      System.out.print(Integer.toOctalString(a)+" ");
      System.out.print(Integer.toHexString(b).toUpperCase());
    }
}
