/**
 * Problem: Q0.268 - Swap First and Last Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-24
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String d = sc.nextLine();
      String[] ans =d.split(" ");
      String temp = ans[0];
      ans[0] = ans[ans.length-1];
      ans[ans.length-1]=temp;
      System.out.print(String.join(" ",ans));

    }
}
