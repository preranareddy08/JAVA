/*
4. Create a Java Application where we need to create two ArrayList Objects by
 using Integer as its Generic type, add multiples of 2 to the first ArrayList and 
 multiples of 3 to the second ArrayList.
 Display the values of ArrayList2 which are present in ArrayList1.
*/

import java.util.*;
class Question4{
    public static void main(String args[]){
	   Scanner sc = new Scanner(System.in);
	   
	   List<Integer> arr1 = new ArrayList<>();
	   List<Integer> arr2 = new ArrayList<>();
	   
	   for(int i=2;i<=20;i++){
	    if(i%2==0){
			arr1.add(i);
		}
		if(i%3==0){
			arr2.add(i);
		}
	   }
	   
	   
	   //Another way
	  //for(int i=0;i<arr2.size();i++){
		//  if(arr1.contains(arr2.get(i))){
	//		  System.out.print(arr2.get(i)+" ");
		//  }
	  //}
	  
	  //arr1.retainAll(arr2);
	 // for(Integer it : arr1){
	//	  System.out.print(it+" ");
	 // }
	  
	  arr2.forEach(x -> {
		  if(arr1.contains(x)){
			  System.out.print(x + " ");
		  }
	  } );
	  
	}
}

/*
6 12 18
*/