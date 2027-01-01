/**
 * Problem: Q0.54 - Sum of Numbers from 1 to N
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
      int n =sc.nextInt();
      int ans=0;
      for(int i =1;i<=n;i++){
        ans=ans+i;
      }
      System.out.print(ans);
    }
}
