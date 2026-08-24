package org.example.Tutorial04;
import java.util.Scanner;

class Student{
    int rollNo;
    String name;
    double[] marks= new double[3];
    double attendancePercentage;
    void display(){
        double total=0;
        for(int i=0;i<3;i++){
            total+=marks[i];
        }
        double avg=total/3;
        System.out.println("Roll No: "+rollNo);
        System.out.println("Name: "+name);
        System.out.println("Total Marks: "+total);
        System.out.println("Average: Rs. "+avg);
        System.out.println("Attendance Percentage: "+attendancePercentage+"%");
        System.out.println("Result: "+(avg>=50?"Pass":"Fail"));
        System.out.println("Scholarship: "+((avg>=75 && attendancePercentage>=80)?"Eligible":"Not Eligible"));
        System.out.println("Performance: "+(avg>=85?"Excellent":"Good"));
        System.out.println();
    }
}
public class StudentPerformance {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        Student[] students= new Student[5];
        for(int i=0;i<5;i++){
            students[i]= new Student();
            System.out.println("\nEnter details of student "+(i+1));
            System.out.println("Roll No:");
            students[i].rollNo=sc.nextInt();
            sc.nextLine();
            System.out.println("Name:");
            students[i].name=sc.nextLine();
            System.out.println("Attendance Percentage:");
            students[i].attendancePercentage=sc.nextDouble();
            System.out.println("Marks in three subjects:");
            for(int j=0;j<3;j++){
                students[i].marks[j]= sc.nextDouble();
            }
        }
        System.out.println("\nStudent Performance Record");
        for(int i=0;i<5;i++){
            students[i].display();
        }
        sc.close();
    }
}
