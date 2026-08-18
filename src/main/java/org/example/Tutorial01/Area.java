package org.example.Tutorial01;
import java.util.Scanner;

public class Area {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of playground:");
        Double length = sc.nextDouble();
        System.out.print("Enter breadth of playground:");
        Double breadth = sc.nextDouble();
        System.out.println("Area of playground = "+(length*breadth));
        sc.close();
    }
}
