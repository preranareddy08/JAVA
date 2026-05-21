/*
5. Create a Java Application where we need to create an ArrayList Object by 
using Integer as its Generic type,
 add a few elements to it, and print all the elements using the ForEach loop.
*/

import java.util.*;
class Question5{
   public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
	  int n = sc.nextInt();
	  
	  List<Integer>arr = new ArrayList<>();
	  for(int i=0;i<n;i++){
	    arr.add(sc.nextInt());
	  }
	  
	  System.out.println("Printing using forEach loop");
	  arr.forEach((x)-> System.out.print(x+" "));
   }
 }
 
 /*
 5
1 2 3 4 5
Printing using forEach loop
1 2 3 4 5
 */