/**
 * Problem: Q0.57 - Print Odd Numbers from 1 to N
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
      for (int i =1;i<=n;i++){
        if(i%2!=0){
          System.out.print(i+" ");
        }
      }
    }
}
