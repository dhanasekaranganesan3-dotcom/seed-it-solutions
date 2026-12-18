/**
 * Problem: Q0.29 - Sort Three Integers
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
      int a = sc.nextInt();
      int b = sc.nextInt();
      int c = sc.nextInt();
      int x = (a<b)?((a<c)?a:c):((b<c)?b:c);
      int z = (a>b)?((a>c)?a:c):((b>c)?b:c);
      int y = a + b+ c -x - z;
      System.out.println(x+" "+y+" "+z);
    }
}
