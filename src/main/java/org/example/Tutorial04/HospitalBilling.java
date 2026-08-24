package org.example.Tutorial04;
import java.util.Scanner;

class Patient{
    String name;
    double fee;

    public Patient(String name,double fee){
        this.name=name;
        this.fee=fee;
    }
    void display(){
        System.out.println("Patient Name: "+name);
        System.out.println("Original consultation fee: Rs. "+fee);
    }
    void finalFee(){
        if(fee>=20000){
            System.out.println("Discount(10%): Rs. "+(fee*0.1));
            System.out.println("Final consultation fee: Rs. "+(fee-fee*0.1));
        } else{
            System.out.println("Discount(5%): Rs. "+(fee*0.05));
            System.out.println("Final consultation fee: Rs. "+(fee-fee*0.05));
        }
        System.out.println();
    }
}
public class HospitalBilling {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        Patient[] patients = new Patient[5];
        for(int i=0;i<5;i++){
            System.out.println("\nEnter details of patient "+(i+1));
            sc.nextLine();
            System.out.println("Patient Name:");
            String name=sc.nextLine();
            System.out.println("Consultation fee:");
            double fee=sc.nextDouble();
            patients[i]= new Patient(name,fee);
        }
        System.out.println("\nPatients Billing Record\n");
        for(int i=0;i<5;i++){
            patients[i].display();
            patients[i].finalFee();
        }
        sc.close();
    }
}
