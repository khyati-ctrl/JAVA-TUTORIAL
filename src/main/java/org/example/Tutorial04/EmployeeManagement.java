package org.example.Tutorial04;
import java.util.Scanner;

class Employee{
    int id;
    String name;
    double salary;

    void display(){
        double annual=salary*12;
        System.out.println("Employee ID: "+id);
        System.out.println("Employee Name: "+name);
        System.out.println("Monthly salary: "+salary);
        System.out.println("Annual salary: "+annual);
    }
    void bonusCalc(){
        double annual=salary*12;
        if(salary>=30000){
            System.out.println("Eligible for bonus.");
            System.out.println("Bonus: Rs. "+(annual*0.1));
        } else{
            System.out.println("Not Eligible for bonus.");
        }
        System.out.println();
    }
}

public class EmployeeManagement {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        Employee[] employees= new Employee[5];
        for(int i=0;i<5;i++){
            employees[i]= new Employee();
            System.out.println("\nEnter details of employee "+(i+1));
            System.out.println("Employee ID:");
            employees[i].id=sc.nextInt();
            sc.nextLine();
            System.out.println("Employee Name:");
            employees[i].name=sc.nextLine();
            System.out.println("Monthly salary:");
            employees[i].salary=sc.nextDouble();
        }
        System.out.println("\nEmployee Record\n");
        for(int i=0;i<5;i++){
            employees[i].display();
            employees[i].bonusCalc();
        }
        sc.close();
    }
}
