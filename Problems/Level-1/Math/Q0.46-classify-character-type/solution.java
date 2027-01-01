/**
 * Problem: Q0.46 - Classify Character Type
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
      char ch =sc.next().charAt(0);
      if (ch>='A'&&ch<='Z'){
        System.out.print("ALPHABET");
      }
      else if(ch>='a'&&ch<='z'){
        System.out.print("ALPHABET");
      }
      else if(ch>='0'&&ch<='9'){
        System.out.print("NUMBER");
      }
      else {
        System.out.print("SPECIAL CHARACTER");
      }
    }
}
