package org.example.Tutorial02;

class Temperature{
    double tempInC;
    void convert(){
        double tempInF=tempInC*9/5+32;
        System.out.printf("Temperature in C: %.2f\n",tempInC);
        System.out.printf("Temperature in F: %.2f\n",tempInF);
    }
}
public class TempConversion {
    public static void main(){
        Temperature t= new Temperature();
        t.tempInC=23.41;
        t.convert();
    }
}
