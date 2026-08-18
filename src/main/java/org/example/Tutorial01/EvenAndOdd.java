package org.example.Tutorial01;
import java.util.Scanner;

public class EvenAndOdd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the seat number:");
        int n = sc.nextInt();
        if(n%2==0){
            System.out.println("The seat is even-numbered.");
        }
        else {
            System.out.println("The seat is odd-numbered.");
        }
        sc.close();
    }
}
