package org.example.Tutorial03;
import java.util.Scanner;

class Employee{
    int id;
    String name;
    double salary;
    public Employee(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    void display(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }
}

public class EmployeeDetails {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id=sc.nextInt();
        System.out.print("Enter Name: ");
        String name=sc.next();
        System.out.print("Enter Salary: ");
        double salary=sc.nextDouble();
        Employee e1= new Employee(id,name,salary);
        e1.display();
    }
}
