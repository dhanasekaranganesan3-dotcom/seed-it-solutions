/**
 * Problem: Q0.269 - Most Frequent Character in String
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
      String s = sc.nextLine();
      int max =0;
      char c = ' ';
      for (int i = 0; i<s.length();i++){
        int count =0;
        if (s.charAt(i) == ' ')
          continue;
         for (int j = 0; j<s.length();j++){
              if(s.charAt(i)==s.charAt(j)){
           count++;
              }
           if (count>max){
             max=count;
           c=s.charAt(i);
           }
         }
      }
      System.out.print(c+":"+max);
    }
}
