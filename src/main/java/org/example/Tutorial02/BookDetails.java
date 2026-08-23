package org.example.Tutorial02;

class Book{
    String title;
    String author;
    double price;
    void display(){
        System.out.println("Title: "+title);
        System.out.println("Author: "+author);
        System.out.println("Price: "+price);
    }
}
public class BookDetails {
    public static void main(String[] args){
        Book b= new Book();
        b.title="Pride and Prejudice";
        b.author="Jane Austen";
        b.price=599.99;
        b.display();
    }
}
