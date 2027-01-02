/**
 * Problem: Q0.179 - Frequency of Each Digit in a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s =sc.next();
      for(int i =0;i<=9;i++){
        int count=0;
        for (int j=0;j<s.length();j++){
          if(s.charAt(j)==(char)(i+'0')){
            count++;
          }
        }
      System.out.println(i+" : "+count);
      }
    }
}
