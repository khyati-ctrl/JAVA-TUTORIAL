package org.example.Tutorial02;

class Students{
    String name;
    int age;
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
}
public class MultipleStudents {
    public static void main(){
        Students s1= new Students();
        s1.name="Serena";
        s1.age=14;

        Students s2= new Students();
        s2.name="Dylan";
        s2.age=15;

        s1.display();
        s2.display();
    }
}
