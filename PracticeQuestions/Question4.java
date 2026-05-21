/*create a java application where we have class employee having fields like emp_id, emp_name, emp_designation
and salary, then provide constructor injection, setter and getters for these variables, create an arrayList object
and add few values to it of employee, then display the employees whose salary is greater than average salary and display
all the employees in descending order based on salary.
*/

package PracticeQuestions;

import java.util.*;

class Employee{
    String emp_id;
    String emp_name;
    String emp_designation;
    double salary;

    Employee(String emp_id, String emp_name, String emp_designation, double salary){
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.emp_designation = emp_designation;
        this.salary = salary;
    }

    void setEmp_id(String emp_id){
        this.emp_id = emp_id;
    }
    String getEmp_id(){
        return emp_id;
    }
    void setEmp_name(String emp_name){
        this.emp_name = emp_name;
    }
    String getEmp_name(){
        return emp_name;
    }
    void setEmp_designation(String emp_designation){
        this.emp_designation = emp_designation;
    }
    String getEmp_designation(){
        return emp_designation;
    }
    void setSalary(double salary){
        this.salary = salary;
    }
    double getSalary(){
        return salary;
    }


    public String toString() {
       return emp_id +" " + emp_name + " " + emp_designation + " " + salary;
    }
}

public class Question4 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of employees");
        int n = sc.nextInt();

        ArrayList<Employee> arr = new ArrayList<>();
        for(int i=0;i<n;i++) arr.add(new Employee(sc.next(), sc.next(), sc.next(), sc.nextDouble()));

        double average = 0.0;
        int sum = 0;
        for(int i=0;i<n;i++){
           sum += arr.get(i).getSalary();
        }
        average = (double)sum/n;

        ArrayList<Employee> res = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(arr.get(i).getSalary()>average){
                res.add(arr.get(i));
            }
        }

       for(int i=0;i<res.size();i++){
           for(int j=i+1;j<res.size();j++){
               if(res.get(j).getSalary() > res.get(i).getSalary()){
                   Employee temp = res.get(i);
                   res.set(i, res.get(j));
                   res.set(j, temp);
               }
           }
       }

       System.out.println();
       System.out.println("Output");
       for(Employee it : res){
           System.out.println(it);
       }

    }
}
/*
enter number of employees

5
emp1 rajyalakshmi software 80000
emp2 prerana testing 50000
emp3 akshaya devops 75000
emp4 jaanu developer 78000
emp5 joshna dataengineer 90000

Output
emp5 joshna dataengineer 90000.0
emp1 rajyalakshmi software 80000.0
emp4 jaanu developer 78000.0
emp3 akshaya devops 75000.0


 */