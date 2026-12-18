/**
 * Problem: Q0.33 - Check if Two Numbers are Equal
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
      int n1 = sc.nextInt();
      int n2 = sc.nextInt();
      if (n1==n2)
        System.out.println("Equal");
      else 
        System.out.println("Not Equal");
    }
}
