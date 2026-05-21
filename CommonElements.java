//Write a program to print common elements from 2 arrays such pairs should be printed only once, no duplicate pairs

import java.util.*;
class CommonElements{
   public static void main(String args[]){
       Scanner sc = new Scanner(System.in);
	   
	   int n = sc.nextInt();
	   ArrayList<Integer> arr1 = new ArrayList<>();
	   for(int i=0;i<n;i++) arr1.add(sc.nextInt());
	   
	   int m = sc.nextInt();
	   ArrayList<Integer> arr2 = new ArrayList<>();
	   for(int i=0;i<m;i++) arr2.add(sc.nextInt());
	   
	   for(int i=0;i<n;i++){
		   if(arr2.contains(arr1.get(i)))
		   {
			   System.out.print(arr1.get(i) + " ");
			   arr2.remove(arr1.get(i));
		   }
	   }
	   
	
	   }
	}
	
/*
9
10 5 6 4 10 5 5 11 4
8
12 14 10 6 5 10 10 10
10 5 6 10
*/