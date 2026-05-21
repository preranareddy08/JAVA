// 1. Create an arrayList of elements, print elements that are not multiples of 4
package PracticeQuestions;

import java.util.*;
public class Question1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
//        for(int i=0;i<arr.size();i++){
//           if(arr.get(i)%4==0){
//               arr.remove(i);
//               i--;
//           }
//        }
//        for(int i=0;i<arr.size();i++){
//            System.out.print(arr.get(i)+" ");
//        }
//
        arr.removeIf(x -> x%4==0);
        for(Integer it : arr){
            System.out.print(it + " ");
        }
    }
}
