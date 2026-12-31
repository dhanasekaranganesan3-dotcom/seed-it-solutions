/**
 * Problem: Q0.38 - Validate Time Format HH:MM:SS
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s = sc.next();
      String a[]= s.split(":");
      int hh = Integer.parseInt(a[0]);
      int mm = Integer.parseInt(a[1]);
      int ss = Integer.parseInt(a[2]);
      if(hh>=00&&hh<=23&&mm>=00&&mm<=59&&ss>=00&&ss<=59)
        System.out.println("Valid");
      else 
        System.out.println("Not Valid");
    }
}
