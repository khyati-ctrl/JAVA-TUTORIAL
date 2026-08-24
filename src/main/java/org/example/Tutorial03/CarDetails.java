package org.example.Tutorial03;

class Car{
    String model;
    double price;
    public Car(){
        this.model="NA";
        this.price=0;
    }
    public Car(String model){
        this.model=model;
        this.price=0;
    }
    public Car(String model,double price){
        this.model=model;
        this.price=price;
    }
    void display(){
        System.out.println("Model: "+model);
        System.out.println("Price: "+price);
        System.out.println();
    }
}
public class CarDetails {
    public static void main(String[] args){
        Car c1= new Car();
        Car c2= new Car("Ford Mustang GT3");
        Car c3= new Car("Sedan i7",21000000);

        System.out.println("Car1 details:");
        c1.display();
        System.out.println("Car2 details:");
        c2.display();
        System.out.println("Car3 details:");
        c3.display();
    }
}
