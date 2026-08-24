package org.example.Tutorial03;

class Geometry{
    void area(double side){
        System.out.println("Area of Square = "+(side*side));
    }
    void area(double length, double breadth){
        System.out.println("Area of Rectangle = "+(length*breadth));
    }
    void area(int radius){
        System.out.println("Area of Circle = "+(3.14*radius*radius));
    }
}
public class AreaOfShapes {
    public static void main(String[] args){
        Geometry g= new Geometry();
        g.area(23.4);
        g.area(12.5,34);
        g.area(3);
    }
}
