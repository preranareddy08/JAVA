/*Create a Java Application where we need to create an ArrayList Object by
using Integer as its Generic type. Add a few elements to it and print the list 
in forward and backward directions by using ListIterator.
*/

import java.util.*;
class Question2{
      public static void main(String args[]){
	     Scanner sc = new Scanner(System.in);
		 System.out.println("enter number of elements to add in the list");
		 int n = sc.nextInt();
		 
		 ArrayList<Integer> arr = new ArrayList<>();
		 
		 //System.out.println("enter array elements");
		 for(int i=0;i<n;i++){
		    arr.add(sc.nextInt());
		 }
		 
		 //Printing in forward direction
		 ListIterator<Integer>it = arr.listIterator();
		 while(it.hasNext()){
		     System.out.print(it.next()+" ");
		 }
		 
		 System.out.println();
		 
		 //Printing in backward direction
		 while(it.hasPrevious()){
		     System.out.print(it.previous()+" ");
		 }
		 
		 
		 
		 //Printing in backward direction - Another way by taking new iterator
		 // ListIterator<Integer> itr = arr.listIterator(arr.size());
		 // while(itr.hasPrevious()){
		 //    System.out.print(itr.previous()+" ");
		 //}
		 
	  }
	}
	/*
	5
1
2
3
4
5
1 2 3 4 5
5 4 3 2 1
	*/