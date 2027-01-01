/**
 * Problem: Q0.51 - Check Odd or Even Without Arithmetic Operators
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
      int n = sc.nextInt();
      if(n%2==0)
        System.out.print("Even");
      else
        System.out.print("Odd");
    }
}
