package org.example.Tutorial02;

class Employee{
    String name;
    int id;
    double salary;
    void display(){
        System.out.println("Name: "+name);
        System.out.println("ID: "+id);
        System.out.println("Salary: "+salary);
        System.out.println();
    }
}
public class EmployeeDetails {
    public static void main(){
        Employee e1= new Employee();
        e1.name="Blair";
        e1.id=143;
        e1.salary=40000;

        Employee e2= new Employee();
        e2.name="Charles";
        e2.id=157;
        e2.salary=20000;

        e1.display();
        e2.display();
    }
}