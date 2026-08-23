package org.example.Tutorial02;

class Marks{
    double m1, m2, m3, total, avg;
    void setTotalAndAverage(){
        total=m1+m2+m3;
        avg=total/3;
        System.out.println("Total = "+total);
        System.out.printf("Average = %.2f",avg);
    }
}
public class StudentMarks {
    public static void main(String[] args){
        Marks s1= new Marks();
        s1.m1=23.5;
        s1.m2=45;
        s1.m3=68.5;
        s1.setTotalAndAverage();
    }
}
