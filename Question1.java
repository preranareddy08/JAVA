/*1. Create a Java Application where we need to create an ArrayList Object and perform the following operations 
 a. Add five elements to the ArrayList Object
 b. Print the ArrayList 
 c. Remove the element from the second index
 d. Add a new element in the second index
 e. Replace the third index with a new element. 
 f. Print the ArrayList by using Iterator.
*/

import java.util.*;

class Question1{
     
    public static void main(String args[]){
	    Scanner sc = new Scanner(System.in);
		List<Integer>arr = new ArrayList<>();
		
		//a. Add five elements to the ArrayList Object
		for(int i=0;i<5;i++){
			arr.add(sc.nextInt());
		}
		
		//b. Print the ArrayList
		System.out.println("printing array"+arr);
		
		//c. Remove the element from the second index
		arr.remove(2);
		System.out.println("printing array after removing 2nd index"+arr);
		
		//d. Add a new element in the second index
		arr.add(2, sc.nextInt());
		System.out.println("printing array after adding ele at 2nd index"+arr);
		
		//e. Replace the third index with a new element.
		arr.set(3, sc.nextInt());
		System.out.println("printing array after replacing ele at 3rd index"+arr);
		
		//f. Print the ArrayList by using Iterator.
		Iterator<Integer>it = arr.iterator();
		while(it.hasNext()){
			System.out.print(it.next()+" ");
		}
		
		
	}
}

/*
1
2
3
4
5
printing array[1, 2, 3, 4, 5]
printing array after removing 2nd index[1, 2, 4, 5]
8
printing array after adding ele at 2nd index[1, 2, 8, 4, 5]
100
printing array after replacing ele at 3rd index[1, 2, 8, 100, 4, 5]
1 2 8 100 4 5
*/
		