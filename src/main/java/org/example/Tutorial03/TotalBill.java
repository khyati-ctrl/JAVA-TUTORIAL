package org.example.Tutorial03;
import java.util.Scanner;

public class TotalBill {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        double prices[]= new double[5];
        double total=0;

        System.out.println("Enter the prices:");
        for(int i=0;i<5;i++){
            prices[i]= sc.nextDouble();
            total+=prices[i];
        }

        System.out.printf("Total Bill: %.2f\n",total);
        if (total > 5000) {
            System.out.println("Discount Applicable");
        } else {
            System.out.println("No Discount");
        }

        sc.close();
    }
}
