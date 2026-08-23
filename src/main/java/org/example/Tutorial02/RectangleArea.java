package org.example.Tutorial02;

class Rectangle{
    double length;
    double breadth;
    void area(){
        double area=length*breadth;
        System.out.printf("Area of rectangle = %.2f",area);
    }
}
public class RectangleArea {
    public static void main(String[] args){
        Rectangle r = new Rectangle();
        r.length=23.45;
        r.breadth=41.94;
        r.area();
    }
}
