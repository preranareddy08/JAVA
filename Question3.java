/*3. Create a Java Application where we need to create an ArrayList Object by 
using Integer as its Generic type, add 100 elements to it, 
and print all the elements alternatively by using Iterator.
*/

import java.util.*;
class Question3{
    public static void main(String args[]){
	    Scanner sc = new Scanner(System.in);
		
		ArrayList<Integer> arr = new ArrayList<>();
		for(int i=1;i<=100;i++){
		   arr.add(i);
		}
		
		Iterator<Integer> it = arr.iterator();
		while(it.hasNext()){
		  System.out.print(it.next()+" ");
		  if(it.hasNext()){
			  it.next();
		  }
		}
	}
}

/*
1 3 5 7 9 11 13 15 17 19 21 23 25 27 29 31 33 35 37 39 41 43 45 47 49
 51 53 55 57 59 61 63 65 67 69 71 73 75 77 79 81 83 85 87 89 91 93 95 97 99
*/