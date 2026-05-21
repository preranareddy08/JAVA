import java.util.*;

class Student{
    private String student_id;
    private String student_name;
    private int marks;

    Student(String student_id, String student_name, int marks){
        this.student_id = student_id;
        this.student_name = student_name;
        this.marks = marks;
    }
    public String getStudent_id(){
        return student_id;
    }
    public String getStudent_name(){
        return student_name;
    }
    public int getMarks(){
        return marks;
    }
    public String toString(){
        return student_id + " " + student_name + " "+marks;
    }
}

public class Question7 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of students");
        int n  = sc.nextInt();

        ArrayList<Student> arr = new ArrayList<>();
        System.out.println("enter student details");
        for(int i=0;i<n;i++){
            arr.add(new Student(sc.next(), sc.next(), sc.nextInt()));
        }

        System.out.println("Printing student details by overriding toString() method");
        for(Student it : arr){
            System.out.println(it);
        }

    }
}
/*
enter number of students
5
enter student details
1 ramya 97
2 priya 89
3 ramesh 78
4 karuna 89
5 virat 100
Printing student details by overriding toString() method
1 ramya 97
2 priya 89
3 ramesh 78
4 karuna 89
5 virat 100

 */