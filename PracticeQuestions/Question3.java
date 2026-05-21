/* 3. A server contains multiple requests which can have duplicate request. Retrieve the k latest requests
from the server.
*/
package PracticeQuestions;

import java.util.*;
public class Question3
{
    static ArrayList<String> getRequests(ArrayList<String>arr, int k, int n){
        ArrayList<String> ans = new ArrayList<>();
        for(int i=n-1;k>0;i--){
            if(!ans.contains(arr.get(i))){
                ans.add(arr.get(i));
                k--;
            }
        }
        return ans;

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        ArrayList<String>arr = new ArrayList<>();
        for(int i=0;i<n;i++) arr.add(sc.next());

        ArrayList<String> res = getRequests(arr, k, n);
        for(String it : res)
            System.out.print(it +" ");
        }
}

/*
8
4
item1 item2 item3 item4 item4 item4 item5 item5
item5 item4 item3 item2
 */