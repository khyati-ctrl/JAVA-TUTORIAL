package org.example.Tutorial02;

class Student {
    String name;
    int rollNo;
    String dept;
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Roll no: "+rollNo);
        System.out.println("Department: "+dept);
    }
}
public class StudentDetails{
    public static void main(String[] args){
        Student s= new Student();
        s.name="Judith";
        s.rollNo=21;
        s.dept="ECE";
        s.display();
    }
}

