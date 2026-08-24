package org.example.Tutorial04;
import java.util.Scanner;

class Product{
    int id;
    String name;
    double price;
    int qty;
    void displayBill(){
        double totalPrice=price*qty;
        double discount;
        if (totalPrice>=5000){
            discount=totalPrice*0.1;
        } else{
            discount=totalPrice*0.05;
        }
        System.out.println("Product id: "+id);
        System.out.println("Product name: "+name);
        System.out.println("Total Price: Rs. "+totalPrice);
        System.out.println("Discount: Rs. "+discount);
        System.out.println("Final price: Rs. "+(totalPrice-discount));
        System.out.println();
    }
}
public class ProductBilling {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        Product[] products= new Product[5];
        for(int i=0;i<5;i++){
            products[i]= new Product();
            System.out.println("Enter details of product "+(i+1));
            System.out.println("Product ID:");
            products[i].id=sc.nextInt();
            System.out.println("Product name:");
            products[i].name=sc.next();
            System.out.println("Product price:");
            products[i].price=sc.nextDouble();
            System.out.println("Product quantity:");
            products[i].qty=sc.nextInt();
            System.out.println();
        }
        System.out.println("Product Billing");
        for(int i=0;i<5;i++){
            products[i].displayBill();
        }
        sc.close();
    }
}
