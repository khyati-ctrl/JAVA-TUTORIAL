package org.example.Tutorial01;
import java.util.Scanner;

public class TotalSalary {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter basic salary:");
        double basicSalary = sc.nextDouble();
        System.out.println("Enter allowance:");
        double allowance = sc.nextDouble();
        System.out.println("Total Salary = "+(basicSalary+allowance));
        sc.close();
    }
}
