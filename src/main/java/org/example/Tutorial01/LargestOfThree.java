package org.example.Tutorial01;

public class LargestOfThree {
    public static void main(String[] args){
        int score1=82,score2=67,score3=41;
        if (score1 > score2 && score1 > score3){
            System.out.println("Score of Student 1 is the highest");
        }
        else if (score2 > score1 && score2 > score3){
            System.out.println("Score of Student 2 is the highest");
        }
        else if (score3 > score1 && score3 > score2){
            System.out.println("Score of Student 3 is the highest");
        }
        else if (score1 == score2 && score2 == score3){
            System.out.println("All three tied");
        }
        else if (score1 == score2 && score1 > score3){
            System.out.println("Students 1 and 2 tied");
        }
        else if (score2 == score3 && score2 > score1){
            System.out.println("Students 2 and 3 tied");
        }
        else{
            System.out.println("Students 1 and 3 tied");
        }
    }
}
