import java.util.*;

public class FrequencyOfElementsInArray {
   public static void main(String args[]) {
	   Scanner sc = new Scanner(System.in);
	   int n = sc.nextInt();
	   
	   ArrayList<Integer> arr = new ArrayList<>();
	   for(int i=0;i<n;i++) arr.add(sc.nextInt());
	   
	   ArrayList<Integer> arr1 = new ArrayList<>();
	   ArrayList<Integer> arr2 = new ArrayList<>();
	   
	   for(int i=0;i<n;i++) {
		   if(!arr1.contains(arr.get(i))) {
			   arr1.add(arr.get(i));
		   }
		   else {
			   if(!arr2.contains(arr.get(i))) {
				   arr2.add(arr.get(i));
			   }
		   }
	   }
	   
	   //Printing unique elements - count 1
	   
	
	   for(int i=0;i<arr1.size();i++) {
		   if(!arr2.contains(arr1.get(i))) {
			   System.out.print(arr1.get(i)+" ");
		   }
	   }
	   
	   System.out.println();
	   
	   // Printing duplicate elements - count 2
	   for(int i=0;i<arr1.size();i++) {
		   if(arr2.contains(arr1.get(i))) {
			  System.out.print(arr1.get(i)+" ");
		   }
	   }
	   
	  
	   
   }
}


/*
11
1 5 7 11 5 10 4 6 4 4 10
1 7 11 6 
5 10 4 
*/