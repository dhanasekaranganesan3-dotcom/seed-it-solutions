/**
 * Problem: Q0.53 - Print Numbers in Given Range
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
      int n1 = sc.nextInt();
      int n2 =sc.nextInt();
      for (int i = n1;i<=n2;System.out.print(i+" "),i++);
    }
}
