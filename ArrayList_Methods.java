// Create an arraylist, add elements and print them
// Generic Type : used to maintain type safety in collections

import java.util.*;
class ArrayList_Methods{
    public static void main(String args[]){
	
	   Scanner sc = new Scanner(System.in);
	   ArrayList<Integer> arr = new ArrayList<>();
	   for(int i=0;i<5;i++){
	      arr.add(sc.nextInt());
	   }
	   System.out.print(arr);
	   
	}
}