//take arrayList add generic as ArrayList, add few elements and print them

import java.util.*;

public class ArrayList2D {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        int n = sc.nextInt();
        ArrayList<Integer> arr1 = new ArrayList<>();
        for(int i=0;i<n;i++) arr1.add(sc.nextInt());

        int m = sc.nextInt();
        ArrayList<Integer> arr2 = new ArrayList<>();
        for(int i=0;i<m;i++) arr2.add(sc.nextInt());

         for(int i=0;i<k;i++){
             arr.add(arr1);
             arr.add(arr2);
         }

         System.out.println("Output");
         for(ArrayList<Integer> it : arr){
             for(Integer x : it){
                 System.out.print(x + " ");
             }
         }
    }
}

/*
 k = 2
 n = 4
arr1 = 1 2 3 4
m = 5
arr2 = 5 6 7 8 9
Output
1 2 3 4 5 6 7 8 9 1 2 3 4 5 6 7 8 9
 */