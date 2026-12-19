/**
 * Problem: Q0.30 - Sort Four Integers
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
      int[] a = new int[4];

      for(int i =0; i<4; i++){
        a[i] =sc.nextInt();
      }
      java.util.Arrays.sort(a);
      for(int i =0; i<4; i++){
        System.out.print(a[i]);
        if(i<3)System.out.print(" ");
       }
    }
}
