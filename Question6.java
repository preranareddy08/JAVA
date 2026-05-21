/*6. Create a Java Application where we need to create an ArrayList Object by
 using Integer as its Generic type,
 Add a few elements to it, then print all the values in ascending order.
*/

import java.util.*;

public class Question6 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();

        for(int i=0;i<n;i++) arr.add(sc.nextInt());

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr.get(i)>arr.get(j)){
                    int temp = arr.get(i);
                    arr.set(i, arr.get(j));
                    arr.set(j, temp);
                }
            }
        }
        //Ascending
        for(Integer it:arr){
            System.out.print(it+" ");
        }

        System.out.println();
        //Descending
        Collections.reverse(arr);
        for(Integer it:arr){
            System.out.print(it+" ");
        }
    }


}
