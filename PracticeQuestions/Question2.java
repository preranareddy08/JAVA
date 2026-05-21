/*2. Create an arraylist of elements, there are two players who play the game on this arraylist
 Rules :
   1.If a player stays on even number, he takes it and adds to existing sum and iterator for other player
   changes to opposite end. This rule holds for two players.
   Print the diference of sum of their scores.
 */
package PracticeQuestions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Question2 {
    static int getDifference(ArrayList<Integer>scores, int n){
        int p1 = 0, p2 = 0;
        boolean hasPlayed = false;

        while(!scores.isEmpty()){

            int x = scores.remove(0);
            if(!hasPlayed){
                p1 += x;
                hasPlayed = true;
            }
            else{
                p2 += x;
                hasPlayed = false;
            }
            if(x%2==0){
                Collections.reverse(scores);
            }
        }
        return Math.abs(p1-p2);
    }
   public static void main(String args[]){
       Scanner sc = new Scanner(System.in);

       int n = sc.nextInt();
       ArrayList<Integer>scores = new ArrayList<>();
       for(int i=0;i<n;i++){
           scores.add(sc.nextInt());
       }
       System.out.println(getDifference(scores, n));
   }
}

/*
10
10 5 8 11 14 16 5 8 9 12
18
 */